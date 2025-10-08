package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class i3 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f12134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12135b;

    public i3(SelectConversationUI selectConversationUI, Intent intent) {
        this.f12135b = selectConversationUI;
        this.f12134a = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12135b;
        selectConversationUI.hideVKB();
        Intent intent = this.f12134a;
        if (!z16) {
            int i17 = SelectConversationUI.f197614v2;
            selectConversationUI.S7(0, intent);
            if (selectConversationUI.f197620e2) {
                selectConversationUI.finish();
                return;
            }
            return;
        }
        selectConversationUI.f197640s2 = str;
        intent.putExtra("custom_send_text", str);
        intent.putExtra("KSendGroupToDo", selectConversationUI.f197619d2);
        intent.putExtra("KShowTodoIntroduceView", selectConversationUI.f197618c2);
        selectConversationUI.S7(-1, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "onDialogClick: native game card forward click ok.", null);
        selectConversationUI.finish();
    }
}
