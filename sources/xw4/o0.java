package xw4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;

/* loaded from: classes3.dex */
public class o0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f428110a;

    /* renamed from: b */
    public final /* synthetic */ long f428111b;

    /* renamed from: c */
    public final /* synthetic */ BizChatSelectConversationUI f428112c;

    public o0(BizChatSelectConversationUI bizChatSelectConversationUI, String str, long j16) {
        this.f428112c = bizChatSelectConversationUI;
        this.f428110a = str;
        this.f428111b = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            Intent intent = new Intent();
            intent.putExtra("enterprise_biz_name", this.f428110a);
            intent.putExtra("key_biz_chat_id", this.f428111b);
            intent.putExtra("key_is_biz_chat", true);
            if (!x8.K0(str)) {
                intent.putExtra("enterprise_share_append_text", str);
            }
            BizChatSelectConversationUI bizChatSelectConversationUI = this.f428112c;
            bizChatSelectConversationUI.setResult(-1, intent);
            bizChatSelectConversationUI.finish();
        }
    }
}
