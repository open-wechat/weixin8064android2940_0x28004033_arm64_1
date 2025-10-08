package c81;

import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class h1 implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public int f20707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f20708e;

    public h1(r1 r1Var) {
        this.f20708e = r1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        r1 r1Var = this.f20708e;
        s1 controller = r1Var.getController();
        int i16 = this.f20707d;
        gj4.m mVarG0 = ((v0) controller).g0();
        int i17 = 0;
        if (!z16) {
            i16 = 0;
        }
        mVarG0.J(i16, 0);
        if (r1Var.f20764i && z16) {
            if (1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_html_webview_adjust_resize_for_keyboard, 1)) {
                i17 = this.f20707d;
            }
        }
        MMWebView mMWebView = r1Var.f20771s;
        mMWebView.setPadding(mMWebView.getPaddingLeft(), r1Var.f20771s.getPaddingTop(), r1Var.f20771s.getPaddingRight(), i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        this.f20707d = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f20707d;
    }
}
