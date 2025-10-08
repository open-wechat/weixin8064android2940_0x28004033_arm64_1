package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class f4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f12089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12090b;

    public f4(SelectConversationUI selectConversationUI, Intent intent) {
        this.f12090b = selectConversationUI;
        this.f12089a = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12090b;
        selectConversationUI.hideVKB();
        if (!z16) {
            int i17 = selectConversationUI.F1;
            if ((10 == i17 || 13 == i17) && selectConversationUI.B1) {
                com.tencent.mm.modelstat.b.b(selectConversationUI.M1, 10);
                return;
            }
            return;
        }
        selectConversationUI.f197640s2 = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "MicroMsg.SelectConversationUI", "onDialogClick: multiselect forward click ok ");
        selectConversationUI.O7();
        Intent intent = this.f12089a;
        intent.putExtra("custom_send_text", str);
        selectConversationUI.S7(-1, intent);
        selectConversationUI.finish();
        int i18 = selectConversationUI.F1;
        if ((10 == i18 || 13 == i18) && selectConversationUI.B1) {
            com.tencent.mm.modelstat.b.b(selectConversationUI.M1, 9);
        }
    }
}
