package bg5;

import android.content.Context;
import com.tencent.xweb.pinus.sdk.WebView;

/* loaded from: classes6.dex */
public class h0 extends WebView {

    /* renamed from: d */
    public final /* synthetic */ i0 f15761d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, Context context) {
        super(context);
        this.f15761d = i0Var;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        com.tencent.xweb.WebView webView = this.f15761d.f15762d;
        if (webView != null) {
            webView.M0(i16, i17, i18, i19);
        }
    }
}
