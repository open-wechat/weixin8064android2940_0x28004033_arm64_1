package kk4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d0 {

    /* renamed from: t */
    public static final HashMap f291023t = new HashMap();

    /* renamed from: a */
    public long f291024a;

    /* renamed from: b */
    public long f291025b;

    /* renamed from: c */
    public long f291026c;

    /* renamed from: d */
    public long f291027d;

    /* renamed from: e */
    public long f291028e;

    /* renamed from: f */
    public long f291029f;

    /* renamed from: g */
    public long f291030g;

    /* renamed from: h */
    public long f291031h;

    /* renamed from: i */
    public long f291032i;

    /* renamed from: j */
    public long f291033j;

    /* renamed from: k */
    public long f291034k;

    /* renamed from: l */
    public long f291035l;

    /* renamed from: m */
    public long f291036m;

    /* renamed from: n */
    public long f291037n;

    /* renamed from: o */
    public long f291038o;

    /* renamed from: p */
    public long f291039p;

    /* renamed from: q */
    public long f291040q;

    /* renamed from: r */
    public long f291041r;

    /* renamed from: s */
    public long f291042s;

    public static d0 a(String str) {
        HashMap map = f291023t;
        if (map.containsKey(str)) {
            map.remove(str);
        }
        d0 d0Var = new d0();
        map.put(str, d0Var);
        return d0Var;
    }

    public static d0 b(String str) {
        HashMap map = f291023t;
        if (map.containsKey(str)) {
            return (d0) map.get(str);
        }
        d0 d0Var = new d0();
        map.put(str, d0Var);
        return d0Var;
    }

    public static d0 c(String str) {
        return (d0) f291023t.get(str);
    }

    public static boolean d() {
        return t3.a() || a3.v();
    }

    public static void e(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(10, str, j16);
        } else if (c(str) != null) {
            c(str).f291033j = j16;
        }
    }

    public static void f(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(11, str, j16);
            return;
        }
        d0 d0VarC = c(str);
        if (d0VarC != null) {
            d0VarC.f291034k = j16;
            d0VarC.f291039p = j16;
        }
    }

    public static void g(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(6, str, j16);
        } else if (c(str) != null) {
            c(str).f291030g = j16;
        }
    }

    public static void h(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(5, str, j16);
        } else if (c(str) != null) {
            c(str).f291029f = j16;
        }
    }

    public static void i(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(1, str, j16);
        } else if (c(str) != null) {
            c(str).f291025b = j16;
        }
    }

    public static void j(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(9, str, j16);
        } else if (c(str) != null) {
            c(str).f291024a = j16;
            try {
                td0.a.a().b(6, URLEncoder.encode(str), "", 0L);
            } catch (Exception unused) {
            }
        }
    }

    public static void k(int i16, String str, long j16) {
        com.tencent.mm.ipcinvoker.wx_extension.j0 j0Var = (com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class);
        Bundle bundle = new Bundle();
        bundle.putInt("type", i16);
        bundle.putString("url", str);
        bundle.putLong("time", j16);
        ((z30.k) j0Var).getClass();
        ToolsProcessIPCService.a(bundle, c0.class, null);
    }

    public static void l(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(8, str, j16);
        } else if (c(str) != null) {
            c(str).f291032i = j16;
        }
    }

    public static void m(String str, long j16) {
        if (x8.K0(str)) {
            return;
        }
        if (!d()) {
            k(7, str, j16);
        } else if (c(str) != null) {
            c(str).f291031h = j16;
        }
    }
}
