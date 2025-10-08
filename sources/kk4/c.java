package kk4;

import android.content.Intent;
import com.tencent.mm.plugin.webview.ui.tools.game.GameChattingRoomWebViewUI;

/* loaded from: classes6.dex */
public class c implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameChattingRoomWebViewUI f291021a;

    public c(GameChattingRoomWebViewUI gameChattingRoomWebViewUI) {
        this.f291021a = gameChattingRoomWebViewUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        GameChattingRoomWebViewUI gameChattingRoomWebViewUI = this.f291021a;
        gameChattingRoomWebViewUI.setResult(gameChattingRoomWebViewUI.f174716r3, new Intent());
        gameChattingRoomWebViewUI.finish();
    }
}
