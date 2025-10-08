package e71;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import f71.h;
import h71.d;
import j71.g;
import j71.i;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: r */
    public static volatile a f219491r;

    /* renamed from: a */
    public final Context f219492a;

    /* renamed from: h */
    public String f219499h;

    /* renamed from: i */
    public String f219500i;

    /* renamed from: m */
    public i f219504m;

    /* renamed from: n */
    public i71.a f219505n;

    /* renamed from: o */
    public h71.i f219506o;

    /* renamed from: p */
    public h f219507p;

    /* renamed from: q */
    public d f219508q;

    /* renamed from: b */
    public boolean f219493b = false;

    /* renamed from: c */
    public boolean f219494c = true;

    /* renamed from: d */
    public boolean f219495d = true;

    /* renamed from: e */
    public boolean f219496e = true;

    /* renamed from: f */
    public boolean f219497f = true;

    /* renamed from: g */
    public boolean f219498g = false;

    /* renamed from: j */
    public long f219501j = 536870912;

    /* renamed from: k */
    public long f219502k = 1048576;

    /* renamed from: l */
    public int f219503l = 5;

    public a(Context context) {
        this.f219492a = context;
    }

    public static a a() {
        if (f219491r != null) {
            return f219491r;
        }
        throw new RuntimeException("PlayerConfig not initialized!");
    }

    public String b() {
        r6 r6VarJ;
        if (!TextUtils.isEmpty(this.f219500i)) {
            return this.f219500i;
        }
        try {
            r6VarJ = r6.j(this.f219492a.getExternalCacheDir());
        } catch (Exception e16) {
            g.p(5, "PlayerConfig", "getCacheDir fail", e16);
            r6VarJ = null;
        }
        if (r6VarJ == null) {
            g.p(5, "PlayerConfig", "getCacheDir fail, extCacheDir not exist", null);
            return null;
        }
        String str = r6VarJ + "/wxvideocache";
        c(str);
        return str;
    }

    public final String c(String str) {
        if (!TextUtils.isEmpty(str)) {
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.x()) {
                g.p(4, "PlayerConfig", "fileDir:" + str + " is file, delete result:" + r6Var.l(), null);
            }
            if (!r6Var.m()) {
                g.p(4, "PlayerConfig", "fileDir:" + str + " not exist, make dir result:" + r6Var.H(), null);
            }
        }
        return str;
    }

    public String d() {
        r6 r6VarJ;
        if (!TextUtils.isEmpty(this.f219499h)) {
            return this.f219499h;
        }
        try {
            r6VarJ = r6.j(this.f219492a.getFilesDir());
        } catch (Exception e16) {
            g.p(5, "PlayerConfig", "getTempDir fail", e16);
            r6VarJ = null;
        }
        if (r6VarJ == null) {
            return null;
        }
        String str = r6VarJ + "/wxvideotmp";
        c(str);
        return str;
    }

    public i71.a e() {
        return this.f219505n;
    }

    public boolean f() {
        return this.f219496e;
    }

    public boolean g() {
        return this.f219494c;
    }
}
