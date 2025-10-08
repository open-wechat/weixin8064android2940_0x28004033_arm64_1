package v35;

import bv4.n0;
import com.tencent.mm.plugin.multitalk.model.d2;
import com.tencent.mm.ui.MultiTalkRoomPopupNav;
import com.tencent.mm.ui.chatting.component.cd;
import hx4.s0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r extends a implements com.tencent.mm.plugin.multitalk.model.x {

    /* renamed from: f */
    public MultiTalkRoomPopupNav f378098f;

    @Override // com.tencent.mm.plugin.multitalk.model.x
    public void b(String str) {
        this.f186947d.Y();
        nx4.c cVar = this.f186947d;
        if (cVar == null || !kotlin.jvm.internal.o.b(str, cVar.v())) {
            return;
        }
        k0();
    }

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369709r;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00cd A[PHI: r6
  0x00cd: PHI (r6v3 com.tencent.mm.ui.bf) = (r6v2 com.tencent.mm.ui.bf), (r6v5 com.tencent.mm.ui.bf), (r6v5 com.tencent.mm.ui.bf) binds: [B:85:0x00ca, B:76:0x0093, B:82:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // v35.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List i(nx4.c r9, nx4.p r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v35.r.i(nx4.c, nx4.p):java.util.List");
    }

    @Override // v35.a
    public void j0() {
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = this.f378098f;
        if (multiTalkRoomPopupNav != null) {
            if (!((d2) ((com.tencent.mm.plugin.multitalk.model.y) n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ya(this.f186947d.v())) {
                multiTalkRoomPopupNav.d();
            }
            multiTalkRoomPopupNav.setVisibility(8);
            ((cd) ((s0) this.f186947d.f315255c.a(s0.class))).v0(-1, false);
        }
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.r(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.plugin.multitalk.model.y yVar = (com.tencent.mm.plugin.multitalk.model.y) n0.c(com.tencent.mm.plugin.multitalk.model.y.class);
        if (yVar != null) {
            d2 d2Var = (d2) yVar;
            synchronized (d2Var) {
                ((ArrayList) d2Var.f141106e).add(this);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.plugin.multitalk.model.y yVar = (com.tencent.mm.plugin.multitalk.model.y) n0.c(com.tencent.mm.plugin.multitalk.model.y.class);
        if (yVar != null) {
            d2 d2Var = (d2) yVar;
            synchronized (d2Var) {
                ((ArrayList) d2Var.f141106e).remove(this);
            }
        }
    }
}
