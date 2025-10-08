package g31;

import android.content.Context;
import android.view.View;
import bv4.w;
import com.tencent.xweb.WebView;
import fd.v;
import fd.x;
import fd.y;

@cv4.b
/* loaded from: classes6.dex */
public class g extends w implements y {

    /* renamed from: d, reason: collision with root package name */
    public WebView f235344d;

    @Override // fd.y
    public void H0(String str) {
        this.f235344d.evaluateJavascript(str, null);
    }

    @Override // fd.y
    public void destroy() {
        this.f235344d.destroy();
    }

    @Override // fd.y
    public View getView() {
        return this.f235344d;
    }

    @Override // fd.y
    public void gg(x xVar) {
        this.f235344d.setWebViewClient(new f(this, xVar));
    }

    @Override // fd.y
    public void h(float f16) {
        this.f235344d.setTranslationY(f16);
    }

    @Override // fd.y
    public v j4() {
        return new e(this, this.f235344d.getSettings());
    }

    @Override // fd.y
    public void loadUrl(String str) {
        this.f235344d.loadUrl(str);
    }

    @Override // fd.y
    public void oe(Context context) {
        this.f235344d = new WebView(context, null);
    }

    @Override // fd.y
    public void requestLayout() {
        this.f235344d.requestLayout();
    }

    @Override // fd.y
    public void setVisibility(int i16) {
        this.f235344d.setVisibility(i16);
    }
}
