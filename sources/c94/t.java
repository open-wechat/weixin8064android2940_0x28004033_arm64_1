package c94;

import com.tencent.mm.autogen.events.RepairerActionEvent;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingPlayerParams;
import com.tencent.mm.repairer.config.ting.RepairerEditValueTingPlayListenId;
import com.tencent.mm.repairer.config.ting.RepairerEditValueTingPlayUrl;
import com.tencent.mm.sdk.event.IEvent;
import dl.vq;
import f74.k8;
import gf5.cc0;
import gf5.d10;
import gf5.dc0;
import gf5.fz;
import gf5.kb0;
import rg0.j1;
import vj.i9;
import wk5.n0;

/* loaded from: classes9.dex */
public final class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RepairerActionEvent event = (RepairerActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        vq vqVar = event.f52026g;
        if (kotlin.jvm.internal.o.b(vqVar.f214395b, new RepairerConfigTingPlayerParams().k())) {
            b84.b.f13067a.a();
            return false;
        }
        boolean z16 = true;
        if (kotlin.jvm.internal.o.b(vqVar.f214395b, new RepairerEditValueTingPlayListenId().k())) {
            String str = vqVar.f214396c;
            if (str != null && !n0.K(str)) {
                z16 = false;
            }
            if (z16) {
                return false;
            }
            i9 i9Var = (i9) bv4.n0.c(i9.class);
            kotlin.jvm.internal.o.d(str);
            ((k8) i9Var).vb(str, new x74.e(null, 0, 1300, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
            return false;
        }
        if (!kotlin.jvm.internal.o.b(vqVar.f214395b, new RepairerEditValueTingPlayUrl().k())) {
            return false;
        }
        String str2 = vqVar.f214396c;
        if (str2 == null || n0.K(str2)) {
            return false;
        }
        kotlin.jvm.internal.o.d(str2);
        fz fzVar = new fz();
        fzVar.A(1);
        fzVar.z("\u6d4b\u8bd5\u6807\u9898");
        fzVar.r("\u6d4b\u8bd5\u4f5c\u8005");
        d10 d10Var = new d10();
        d10Var.z(str2);
        fzVar.y(d10Var);
        kb0 kb0Var = new kb0();
        kb0Var.j(fzVar);
        kb0Var.g("URL-" + System.currentTimeMillis());
        cc0 cc0Var = new cc0();
        cc0Var.c(1.0f);
        cc0Var.d(0);
        kb0Var.i(cc0Var);
        dc0 dc0Var = new dc0();
        dc0Var.f239285e = str2;
        dc0Var.f239300w[2] = true;
        kb0Var.f241601f = dc0Var;
        kb0Var.f241608p[4] = true;
        ((k8) ((i9) bv4.n0.c(i9.class))).ob("", kb0Var, new x74.e(null, 0, 1300, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
        return false;
    }
}
