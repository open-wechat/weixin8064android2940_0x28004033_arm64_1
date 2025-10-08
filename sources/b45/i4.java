package b45;

import android.content.Context;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.wework.api.IWWAPI;

/* loaded from: classes7.dex */
public class i4 implements com.tencent.mm.ui.contact.item.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12136a;

    public i4(SelectConversationUI selectConversationUI) {
        this.f12136a = selectConversationUI;
    }

    @Override // com.tencent.mm.ui.contact.item.e1
    public void a() {
        SelectConversationUI selectConversationUI = this.f12136a;
        if (selectConversationUI.f197650y1) {
            selectConversationUI.v7();
        } else {
            selectConversationUI.u7();
        }
    }

    @Override // com.tencent.mm.ui.contact.item.e1
    public void b() {
        SelectConversationUI selectConversationUI = this.f12136a;
        if (selectConversationUI.f197625j2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectConversationUI", "onClickForwardToWeWork:isForbidSendToWeWork ", null);
            return;
        }
        boolean z16 = selectConversationUI.f197636q2;
        if (z16 && selectConversationUI.f197638r2) {
            selectConversationUI.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) selectConversationUI, 1, false);
            i1Var.f198461i = new c4(selectConversationUI);
            i1Var.f198469q = new d4(selectConversationUI);
            i1Var.u();
            return;
        }
        if (z16) {
            SelectConversationUI.n7(selectConversationUI, IWWAPI.WWAppType.WwAppTypeWxwork);
        } else if (selectConversationUI.f197638r2) {
            SelectConversationUI.n7(selectConversationUI, IWWAPI.WWAppType.WwAppTypeLocal);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectConversationUI", "onClickForwardToWeWork: don't support", null);
        }
    }
}
