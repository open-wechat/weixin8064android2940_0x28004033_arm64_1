package rv2;

import android.content.Intent;
import com.tencent.mm.plugin.game.media.GameVideoEditorProxyUI;

/* loaded from: classes10.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f349809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GameVideoEditorProxyUI f349810f;

    public e4(GameVideoEditorProxyUI gameVideoEditorProxyUI, String str, String str2) {
        this.f349810f = gameVideoEditorProxyUI;
        this.f349808d = str;
        this.f349809e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = GameVideoEditorProxyUI.f131654x;
        GameVideoEditorProxyUI gameVideoEditorProxyUI = this.f349810f;
        String strF6 = gameVideoEditorProxyUI.F6(this.f349808d, this.f349809e);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strF6);
        oq4.l.n(gameVideoEditorProxyUI.f131655f, "webview", ".ui.tools.WebViewUI", intent, 131);
    }
}
