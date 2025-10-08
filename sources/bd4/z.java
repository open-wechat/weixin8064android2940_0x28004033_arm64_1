package bd4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class z implements s53.z {

    /* renamed from: d */
    public final /* synthetic */ a0 f14644d;

    public z(a0 a0Var) {
        this.f14644d = a0Var;
    }

    @Override // s53.z
    public final void T0(s53.e0 e0Var, s53.d0 d0Var) {
        if (e0Var == null || d0Var == null) {
            return;
        }
        a0 a0Var = this.f14644d;
        String strV = ((nx4.c) a0Var.f437739d).v();
        String str = d0Var.f351944a;
        if (str == null || wk5.n0.K(strV) || !kotlin.jvm.internal.o.b(str, strV) || !kotlin.jvm.internal.o.b(d0Var.f351945b, "insert")) {
            return;
        }
        ArrayList msgList = d0Var.f351946c;
        kotlin.jvm.internal.o.f(msgList, "msgList");
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            if (((i8) it.next()).J0() == 1) {
                HashMap map = new HashMap();
                map.put("view_id", "send_msg_half_screen");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 26804);
                ((u1) ((i3) j1.s(i3.class))).Ka().cb(a0Var.f14533e);
                return;
            }
        }
    }
}
