package kk4;

import android.content.Intent;
import com.tencent.mm.plugin.webview.ui.tools.game.GameChattingRoomWebViewUI;

/* loaded from: classes6.dex */
public class d implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameChattingRoomWebViewUI f291022a;

    public d(GameChattingRoomWebViewUI gameChattingRoomWebViewUI) {
        this.f291022a = gameChattingRoomWebViewUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        Intent intent = new Intent();
        GameChattingRoomWebViewUI gameChattingRoomWebViewUI = this.f291022a;
        intent.putExtra("rawUrl", gameChattingRoomWebViewUI.f174715q3);
        gameChattingRoomWebViewUI.setResult(gameChattingRoomWebViewUI.f174717s3, intent);
        gameChattingRoomWebViewUI.finish();
    }
}
