package pk4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.i7;

/* loaded from: classes6.dex */
public final class q implements i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328055e;

    public q(d0 d0Var, WebViewUI webViewUI) {
        this.f328054d = d0Var;
        this.f328055e = webViewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        if (str != null) {
            this.f328054d.h(this.f328055e, str);
        }
    }
}
