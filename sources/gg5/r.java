package gg5;

import android.content.SharedPreferences;
import com.tencent.xweb.WebView;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public class r {

    /* renamed from: j, reason: collision with root package name */
    public static final List f247056j = new LinkedList();

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f247057a;

    /* renamed from: b, reason: collision with root package name */
    public final String f247058b;

    /* renamed from: c, reason: collision with root package name */
    public final String f247059c;

    /* renamed from: d, reason: collision with root package name */
    public final String f247060d;

    /* renamed from: e, reason: collision with root package name */
    public final long f247061e;

    /* renamed from: f, reason: collision with root package name */
    public final long f247062f;

    /* renamed from: g, reason: collision with root package name */
    public final long f247063g;

    /* renamed from: h, reason: collision with root package name */
    public final String f247064h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f247065i = false;

    public r(String str, com.tencent.xweb.f1 f1Var) {
        SharedPreferences sharedPreferencesA;
        synchronized (r.class) {
            if (f1Var != com.tencent.xweb.f1.WV_KIND_PINUS) {
                sharedPreferencesA = null;
            } else {
                sharedPreferencesA = x3.a("INIT_SP_TAG_" + f1Var.toString() + "_" + str, true);
            }
        }
        this.f247057a = sharedPreferencesA;
        if (sharedPreferencesA == null) {
            w3.g("CrashWatchDog", "scene:" + str + ", kind:" + f1Var + ", invalid shared preference");
            return;
        }
        String str2 = "INIT_START_TIME" + str;
        this.f247058b = str2;
        String str3 = "INIT_END_TIME" + str;
        this.f247059c = str3;
        String str4 = "INIT_TRY_COUNT" + str;
        this.f247060d = str4;
        this.f247064h = str;
        long j16 = this.f247057a.getLong(str2, 0L);
        this.f247061e = j16;
        long j17 = this.f247057a.getLong(str3, 0L);
        this.f247062f = j17;
        long j18 = this.f247057a.getLong(str4, 0L);
        this.f247063g = j18;
        w3.f("CrashWatchDog", "scene:" + str + ", startTime:" + b(j16) + ", endTime:" + b(j17) + ", count:" + j18);
    }

    public static synchronized void a(String str) {
        List list = f247056j;
        if (((LinkedList) list).size() > 5) {
            ((LinkedList) list).remove(0);
        }
        ((LinkedList) list).add(str);
    }

    public static synchronized r c(String str, com.tencent.xweb.f1 f1Var) {
        return d(str, f1Var, WebView.getModuleName());
    }

    public static synchronized r d(String str, com.tencent.xweb.f1 f1Var, String str2) {
        r rVar;
        String str3 = str + "_" + str2;
        synchronized (r.class) {
            rVar = new r(str3, f1Var);
        }
        return rVar;
        return rVar;
    }

    public final String b(long j16) {
        return j16 <= 0 ? "0" : new Date(j16).toLocaleString();
    }

    public final synchronized boolean e() {
        if (this.f247057a == null) {
            w3.g("CrashWatchDog", "hasRecentCrashInternal, invalid shared preference");
            return false;
        }
        if (!h(new Date().getTime())) {
            w3.f("CrashWatchDog", "hasRecentCrashInternal, startButNoEnd returns false");
            return false;
        }
        if (this.f247063g <= com.tencent.xweb.b.m().i("crash_watch_count", WebView.getModuleName(), 4)) {
            w3.f("CrashWatchDog", "hasRecentCrashInternal, return false, count:" + this.f247063g);
            return false;
        }
        w3.a("CrashWatchDog", "scene:" + this.f247064h + ", crashedTime:" + b(this.f247061e) + ", count:" + this.f247063g);
        return true;
    }

    public synchronized void f() {
        if (this.f247057a == null) {
            w3.g("CrashWatchDog", "logFinished, invalid shared preference");
            return;
        }
        long time = new Date().getTime();
        w3.f("CrashWatchDog", "logFinished, endTime:" + b(time));
        SharedPreferences.Editor editorEdit = this.f247057a.edit();
        editorEdit.putLong(this.f247059c, time);
        editorEdit.putLong(this.f247060d, 0L);
        editorEdit.commit();
        this.f247057a = null;
    }

    public synchronized void g() {
        SharedPreferences sharedPreferences = this.f247057a;
        if (sharedPreferences == null) {
            w3.g("CrashWatchDog", "logStart, invalid shared preference");
            return;
        }
        if (this.f247065i) {
            w3.g("CrashWatchDog", "logStart, already start");
            return;
        }
        this.f247065i = true;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        long j16 = this.f247063g + 1;
        editorEdit.putLong(this.f247060d, j16);
        long time = new Date().getTime();
        if (h(time)) {
            w3.f("CrashWatchDog", "logStart, startButNoEnd returns true, currentTime:" + b(time) + ", count:" + j16);
            editorEdit.commit();
            return;
        }
        w3.f("CrashWatchDog", "logStart, startTime:" + b(time) + ", count:" + j16);
        editorEdit.putLong(this.f247058b, time);
        editorEdit.commit();
    }

    public final synchronized boolean h(long j16) {
        w3.f("CrashWatchDog", "startButNoEnd, startTime:" + b(this.f247061e) + ", endTime:" + b(this.f247062f) + ", currentTime:" + b(j16));
        long j17 = this.f247061e;
        if (0 == j17) {
            return false;
        }
        if (this.f247062f - j17 < 0 && Math.abs(j16 - j17) <= com.tencent.xweb.b.m().i("crash_watch_time", WebView.getModuleName(), 180) * 60 * 1000) {
            return this.f247062f < this.f247061e;
        }
        return false;
    }
}
