package x34;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes9.dex */
public final class m0 {

    /* renamed from: a */
    public static final String f419879a;

    /* renamed from: b */
    public static final String f419880b;

    static {
        m0 m0Var = new m0();
        String str = m0Var.a() + "coverimg/";
        f419879a = str;
        String str2 = q7.b("taskbar") + "/coverimg/";
        f419880b = str2;
        if (!w6.k(m0Var.a())) {
            w6.v(m0Var.a());
        }
        if (!w6.k(str)) {
            w6.v(str);
        }
        if (w6.k(str2)) {
            return;
        }
        w6.v(str2);
    }

    public final String a() {
        return j1.u().e() + "taskbar/";
    }
}
