package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class u3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12378b;

    public u3(SelectConversationUI selectConversationUI, rn0.q qVar) {
        this.f12378b = selectConversationUI;
        this.f12377a = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "go to RecordMsgDetailUI", null);
        Intent intent = new Intent();
        SelectConversationUI selectConversationUI = this.f12378b;
        intent.putExtra("message_id", selectConversationUI.G1);
        intent.putExtra("message_talker", selectConversationUI.H1);
        intent.putExtra("Retr_Security_Msg_Id", selectConversationUI.G1);
        intent.putExtra("Retr_Security_Msg_Talker", selectConversationUI.H1);
        intent.putExtra("record_xml", this.f12377a.f347428g0);
        intent.putExtra("record_show_share", false);
        oq4.l.j(selectConversationUI.getContext(), "record", ".ui.RecordMsgDetailUI", intent, null);
    }
}
