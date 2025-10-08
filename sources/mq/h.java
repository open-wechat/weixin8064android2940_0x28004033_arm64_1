package mq;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class h implements k0 {

    /* renamed from: a */
    public final /* synthetic */ EmojiPanelInputComponent f306171a;

    public h(EmojiPanelInputComponent emojiPanelInputComponent) {
        this.f306171a = emojiPanelInputComponent;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        try {
            this.f306171a.f61835h.m(str);
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiPanelInputComponent", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        InputConnection inputConnection = this.f306171a.f61835h.getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
            inputConnection.sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
