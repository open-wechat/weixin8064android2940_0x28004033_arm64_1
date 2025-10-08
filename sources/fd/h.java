package fd;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;

/* loaded from: classes6.dex */
public class h implements y {

    /* renamed from: d, reason: collision with root package name */
    public WebView f227835d;

    @Override // fd.y
    public void H0(String str) {
        this.f227835d.evaluateJavascript(str, null);
    }

    @Override // fd.y
    public void destroy() {
        this.f227835d.destroy();
    }

    @Override // fd.y
    public View getView() {
        return this.f227835d;
    }

    @Override // fd.y
    public void gg(x xVar) {
        this.f227835d.setWebViewClient(new g(this, xVar));
    }

    @Override // fd.y
    public void h(float f16) {
        this.f227835d.setTranslationY(f16);
    }

    @Override // fd.y
    public v j4() {
        return new f(this, this.f227835d.getSettings());
    }

    @Override // fd.y
    public void loadUrl(String str) {
        this.f227835d.loadUrl(str);
    }

    @Override // fd.y
    public void oe(Context context) {
        this.f227835d = new WebView(context);
    }

    @Override // fd.y
    public void requestLayout() {
        this.f227835d.requestLayout();
    }

    @Override // fd.y
    public void setVisibility(int i16) {
        this.f227835d.setVisibility(i16);
    }
}
