package xw4;

import android.content.Intent;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;

/* loaded from: classes3.dex */
public class n0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f428103a;

    /* renamed from: b */
    public final /* synthetic */ long f428104b;

    /* renamed from: c */
    public final /* synthetic */ BizChatSelectConversationUI f428105c;

    public n0(BizChatSelectConversationUI bizChatSelectConversationUI, String str, long j16) {
        this.f428105c = bizChatSelectConversationUI;
        this.f428103a = str;
        this.f428104b = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", this.f428103a);
            intent.putExtra("key_biz_chat_id", this.f428104b);
            intent.putExtra("key_is_biz_chat", true);
            BizChatSelectConversationUI bizChatSelectConversationUI = this.f428105c;
            bizChatSelectConversationUI.setResult(-1, intent);
            bizChatSelectConversationUI.finish();
        }
    }
}
