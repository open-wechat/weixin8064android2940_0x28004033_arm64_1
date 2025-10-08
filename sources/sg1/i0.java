package sg1;

import android.os.Looper;
import com.tencent.mm.autogen.events.AccountExpiredEvent;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.g70;
import gf5.h70;
import gl.d4;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class i0 {

    /* renamed from: b */
    public static volatile int f355835b;

    /* renamed from: c */
    public static int f355836c;

    /* renamed from: d */
    public static boolean f355837d;

    /* renamed from: e */
    public static gf5.z f355838e;

    /* renamed from: f */
    public static gf5.x f355839f;

    /* renamed from: g */
    public static gf5.y f355840g;

    /* renamed from: h */
    public static g70 f355841h;

    /* renamed from: j */
    public static AccountExpiredEvent f355843j;

    /* renamed from: l */
    public static String f355845l;

    /* renamed from: m */
    public static String f355846m;

    /* renamed from: n */
    public static boolean f355847n;

    /* renamed from: a */
    public static final i0 f355834a = new i0();

    /* renamed from: i */
    public static final Set f355842i = Collections.synchronizedSet(new HashSet());

    /* renamed from: k */
    public static String f355844k = "";

    public final void a() {
        m2.j("MM.Mig.MigrationGlobalHolder", "[checkIfNeedUnInitialize] activityCount=" + f355836c + ", status=" + d(), null);
        boolean z16 = true;
        if (f355836c == 0 && (d() == h70.NOTIFY_CODE_NONE || d() == h70.NOTIFY_CODE_UI_READY)) {
            synchronized (this) {
                AccountExpiredEvent accountExpiredEvent = f355843j;
                if (accountExpiredEvent == null || f355836c != 0) {
                    i0 i0Var = f355834a;
                    if (f355836c != 0 || (i0Var.d() != h70.NOTIFY_CODE_NONE && i0Var.d() != h70.NOTIFY_CODE_UI_READY)) {
                        z16 = false;
                    }
                    if (z16) {
                        int i16 = f355835b;
                        m2.j("MM.Mig.MigrationGlobalHolder", "!!! Ready to do unInitialize. targetId=" + i16, null);
                        ((rd5.t0) rd5.t0.f344539d).j(new e0(i16), 15000L);
                    } else {
                        m2.j("MM.Mig.MigrationGlobalHolder", "[checkIfNeedUnInitialize] activityCount=" + f355836c + ", status=" + i0Var.d(), null);
                    }
                } else {
                    ((rd5.t0) rd5.t0.f344539d).g(new d0(accountExpiredEvent));
                }
            }
        }
    }

    public final String b() {
        String str = f355845l;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("migrationPath");
        throw null;
    }

    public final gf5.v c() {
        gf5.y yVar = f355840g;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("sceneModel");
            throw null;
        }
        gf5.v vVar = yVar.f246250g[1] ? yVar.f246247d : gf5.v.AFFMIG_PHONE;
        kotlin.jvm.internal.o.f(vVar, "getPeerType(...)");
        return vVar;
    }

    public final h70 d() {
        gf5.z zVar = f355838e;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("statusModel");
            throw null;
        }
        h70 h70VarB = zVar.b();
        kotlin.jvm.internal.o.f(h70VarB, "getStatus(...)");
        return h70VarB;
    }

    public final String e() {
        String str = f355846m;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o(d4.COL_USERNAME);
        throw null;
    }

    public final boolean f() {
        boolean z16;
        synchronized (this) {
            z16 = f355835b > 0;
        }
        return z16;
    }

    public final boolean g(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return f355847n && kotlin.jvm.internal.o.b(username, e());
    }

    public final void h() {
        Looper.getMainLooper().isCurrentThread();
        Set listenerSet = f355842i;
        kotlin.jvm.internal.o.f(listenerSet, "listenerSet");
        synchronized (listenerSet) {
            kotlin.jvm.internal.o.f(listenerSet, "listenerSet");
            Iterator it = listenerSet.iterator();
            while (it.hasNext()) {
                ((m) it.next()).v2();
            }
        }
    }

    public final void i(m listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j("MM.Mig.MigrationGlobalHolder", "[registerListeners] listener=" + listener, null);
        f355842i.add(listener);
    }

    public final synchronized void j(int i16) {
        if (f355835b != 0 && i16 >= f355835b) {
            m2.j("MM.Mig.MigrationGlobalHolder", "[unInitialize] username=" + e() + ", instanceId=" + f355835b + ", targetId=" + i16, null);
            f355835b = 0;
            f355846m = "";
            f355845l = "";
            f355847n = false;
            f355844k = "";
            s1.f355940g.a();
            c0.f355808a.b();
            if (f355837d) {
                m2.j("MM.Mig.MigrationGlobalHolder", "[unInitialize] uninitialize backup storage", null);
                f355837d = false;
            }
            com.tencent.wechat.aff.migration.f.f202951b.f();
            return;
        }
        m2.j("MM.Mig.MigrationGlobalHolder", "[unInitialize] instanceId=" + f355835b + ", targetId=" + i16, null);
    }

    public final boolean k(m listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j("MM.Mig.MigrationGlobalHolder", "[unregisterListener] listener=" + listener, null);
        return f355842i.remove(listener);
    }
}
