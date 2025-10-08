package vi4;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.webview.WebViewTransHelper;

/* loaded from: classes6.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewTransHelper f382848d;

    public h1(WebViewTransHelper webViewTransHelper) {
        this.f382848d = webViewTransHelper;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        WebViewTransHelper webViewTransHelper = this.f382848d;
        webViewTransHelper.getClass();
        i90.x0 x0Var = (i90.x0) bv4.n0.c(i90.x0.class);
        Context context = webViewTransHelper.f171711d.getContext();
        kotlin.jvm.internal.o.d(context);
        ((h90.h1) x0Var).Ka(context, null);
    }
}
