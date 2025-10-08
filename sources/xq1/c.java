package xq1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rg0.j1;
import yy0.k0;
import yy0.l0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a */
    public static final c f426899a = new c();

    /* renamed from: b */
    public static k0 f426900b;

    /* renamed from: c */
    public static final HashMap f426901c;

    /* renamed from: d */
    public static d f426902d;

    /* renamed from: e */
    public static final Object f426903e;

    static {
        HashMap map = new HashMap();
        f426901c = map;
        f426903e = new Object();
        map.put(428459010, a.f426874a);
    }

    public final void a() {
        synchronized (f426903e) {
            k0 k0Var = f426900b;
            if (k0Var != null) {
                if (k0Var != null) {
                    k0Var.A(f426899a.hashCode());
                }
                f426900b = null;
            }
        }
        if (f426902d != null) {
            f426902d = null;
        }
    }

    public final k0 b() {
        if (!j1.a()) {
            return null;
        }
        if (f426900b == null) {
            f426900b = l0.a(hashCode(), j1.u().h() + "WxCgiReport.db", f426901c, true);
        }
        return f426900b;
    }

    public final void c() {
        if (f426902d == null) {
            synchronized (f426903e) {
                if (f426902d == null) {
                    try {
                        k0 k0VarB = f426899a.b();
                        if (k0VarB != null) {
                            f426902d = new d(k0VarB);
                        }
                    } catch (Exception e16) {
                        m2.j("MicroMsg.CgiDBHelper", "create db or table err! " + e16, null);
                    }
                }
            }
        }
    }
}
