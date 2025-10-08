package b45;

import android.content.Intent;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import dl.iq;

/* loaded from: classes7.dex */
public class z3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12490a;

    public z3(SelectConversationUI selectConversationUI) {
        this.f12490a = selectConversationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "go to RecordMsgDetailUI", null);
        SelectConversationUI selectConversationUI = this.f12490a;
        RecordOperationEvent recordOperationEventF = com.tencent.mm.ui.chatting.t3.f(selectConversationUI.getContext());
        iq iqVar = recordOperationEventF.f52013h;
        vq4.c cVar = iqVar.f213183f;
        String strH = oh3.g2.h(cVar.f385528d, cVar.f385529e, iqVar.f213182e.f51437g.f212557a, recordOperationEventF.f52012g.f213074o, selectConversationUI.G1, selectConversationUI.H1);
        boolean z16 = x8.f182599a;
        rn0.q qVarU = rn0.q.u(strH);
        if (qVarU == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("message_id", selectConversationUI.G1);
        intent.putExtra("message_talker", selectConversationUI.M1.V0());
        intent.putExtra("record_xml", qVarU.f347428g0);
        intent.putExtra("record_show_share", false);
        oq4.l.j(selectConversationUI.getContext(), "record", ".ui.RecordMsgDetailUI", intent, null);
    }
}
