package xw4;

import android.content.Intent;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;

/* loaded from: classes3.dex */
public class m0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f428098a;

    /* renamed from: b */
    public final /* synthetic */ long f428099b;

    /* renamed from: c */
    public final /* synthetic */ BizChatSelectConversationUI f428100c;

    public m0(BizChatSelectConversationUI bizChatSelectConversationUI, String str, long j16) {
        this.f428100c = bizChatSelectConversationUI;
        this.f428098a = str;
        this.f428099b = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", this.f428098a);
            intent.putExtra("key_biz_chat_id", this.f428099b);
            intent.putExtra("key_is_biz_chat", true);
            BizChatSelectConversationUI bizChatSelectConversationUI = this.f428100c;
            bizChatSelectConversationUI.setResult(-1, intent);
            bizChatSelectConversationUI.finish();
        }
    }
}
