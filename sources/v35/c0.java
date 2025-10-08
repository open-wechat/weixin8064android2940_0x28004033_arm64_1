package v35;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.w4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.aa;
import gl.cb;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import rg0.j1;
import t35.e0;
import x35.f0;

/* loaded from: classes7.dex */
public final class c0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f378077f = "TopMsg.TopMsgTipsBarProcessor";

    /* renamed from: g, reason: collision with root package name */
    public final kt4.a f378078g = new b0(this);

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369703i;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        f0 f0Var = (f0) ((w4) n0.c(w4.class));
        String str = talkerInfo.f315289a;
        List<aa> listSa = f0Var.sa(str);
        if (((LinkedList) listSa).size() <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (aa aaVar : listSa) {
            if (!aaVar.E0()) {
                linkedList.add(new u35.n(aaVar, ((u1) ((i3) j1.s(i3.class))).Ka().H2(str, aaVar.F0().f409741f)));
            }
        }
        return linkedList;
    }

    @Override // v35.a
    public void j0() {
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new e0(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        cb.f248785t.observe(this.f186947d.f315264l, this.f378078g);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        cb.f248785t.removeObserver(this.f378078g);
    }
}
