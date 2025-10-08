package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class r2 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12294a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12295b;

    public r2(SelectConversationUI selectConversationUI, String str) {
        this.f12295b = selectConversationUI;
        this.f12294a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12295b;
        selectConversationUI.hideVKB();
        if (z16) {
            selectConversationUI.f197640s2 = str;
            Intent intent = new Intent();
            String str2 = this.f12294a;
            if (com.tencent.mm.storage.d3.E4(str2)) {
                String str3 = selectConversationUI.f197643u1;
                nh5.a.g("cardNameToSend is null", str3 != null);
                intent.putExtra("be_send_card_name", str3);
                intent.putExtra("received_card_name", str2);
                intent.putExtra("Is_Chatroom", true);
            } else {
                String str4 = selectConversationUI.f197643u1;
                LinkedList linkedList = new LinkedList();
                linkedList.add(str2);
                selectConversationUI.R7(intent, str4, linkedList);
            }
            intent.putExtra("custom_send_text", str);
            selectConversationUI.P7(str2);
            selectConversationUI.S7(-1, intent);
            selectConversationUI.finish();
        }
    }
}
