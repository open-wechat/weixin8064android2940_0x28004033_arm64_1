package b45;

import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import dl.un;

/* loaded from: classes7.dex */
public class t3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12349a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12350b;

    public t3(SelectConversationUI selectConversationUI, rn0.q qVar) {
        this.f12350b = selectConversationUI;
        this.f12349a = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
        un unVar = openNoteFromSessionEvent.f51947g;
        SelectConversationUI selectConversationUI = this.f12350b;
        unVar.f214266c = selectConversationUI.getContext();
        un unVar2 = openNoteFromSessionEvent.f51947g;
        unVar2.f214264a = selectConversationUI.G1;
        unVar2.f214269f = selectConversationUI.H1;
        unVar2.f214265b = this.f12349a.f347428g0;
        unVar2.f214267d = false;
        unVar2.f214270g = 7;
        openNoteFromSessionEvent.e();
    }
}
