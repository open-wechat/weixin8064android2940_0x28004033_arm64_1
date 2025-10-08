package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate;
import java.util.LinkedList;

@ym.c(exportInterface = hx4.e1.class)
/* loaded from: classes7.dex */
public final class kf extends a implements hx4.e1, com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: e */
    public boolean f187662e;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f187662e = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ia();
        if (!kotlin.jvm.internal.o.b("gh_3dfda90e39d6", this.f186947d.v()) || this.f187662e) {
            return;
        }
        vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
        Activity activityG = this.f186947d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        ((a15.c0) b2Var).aa(activityG, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
        Activity activityG = this.f186947d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        ((a15.c0) b2Var).fa(activityG, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
        Activity activityG = this.f186947d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        ((a15.c0) b2Var).fa(activityG, this);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.ui.chatting.viewitems.g0 g0Var;
        com.tencent.mm.ui.chatting.viewitems.a0 a0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PayTemplateComponent", "onScreenShot", null);
        if (!kotlin.jvm.internal.o.b("gh_3dfda90e39d6", this.f186947d.v()) || this.f187662e) {
            return;
        }
        int iJ = this.f186947d.j();
        int iN = this.f186947d.n();
        LinkedList linkedList = new LinkedList();
        if (iJ <= iN) {
            while (true) {
                View viewD = this.f186947d.o().D(iJ, 0);
                if (viewD != null && viewD.getTag() != null) {
                    Object tag = viewD.getTag();
                    if ((tag == null ? true : tag instanceof com.tencent.mm.ui.chatting.viewitems.g0) && (g0Var = (com.tencent.mm.ui.chatting.viewitems.g0) viewD.getTag()) != null && (a0Var = g0Var.chattingItem) != null && (a0Var instanceof ChattingItemDyeingTemplate)) {
                        ChattingItemDyeingTemplate chattingItemDyeingTemplate = (ChattingItemDyeingTemplate) a0Var;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(chattingItemDyeingTemplate.Q)) {
                            linkedList.add(chattingItemDyeingTemplate.Q);
                        }
                    }
                }
                if (iJ == iN) {
                    break;
                } else {
                    iJ++;
                }
            }
        }
        if (linkedList.size() > 0) {
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_pay_template_page", linkedList, 0);
        }
    }
}
