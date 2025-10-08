package le;

import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.x3;

/* loaded from: classes12.dex */
public final class w implements e {

    /* renamed from: d, reason: collision with root package name */
    public final View f297936d;

    /* renamed from: e, reason: collision with root package name */
    public final c f297937e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f297938f;

    /* renamed from: g, reason: collision with root package name */
    public final x3 f297939g;

    /* renamed from: h, reason: collision with root package name */
    public ee1.b f297940h;

    public w(View appBrandPageView, InputConnection inputConnection, c keyboardAction) {
        kotlin.jvm.internal.o.g(appBrandPageView, "appBrandPageView");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        this.f297936d = appBrandPageView;
        this.f297937e = keyboardAction;
        t tVar = new t(this);
        x3 x3VarV = x3.v(appBrandPageView, null);
        x3VarV.setOnDoneListener(tVar);
        this.f297939g = x3VarV;
        this.f297940h = new u(inputConnection);
    }

    @Override // le.e
    public void a(boolean z16) {
    }

    @Override // le.e
    public void b() {
        this.f297936d.requestFocus();
        this.f297939g.w(this.f297940h);
        ((i) this.f297937e).f297897a.d();
    }

    @Override // le.e
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
    }

    @Override // le.e
    public void d(int i16) {
    }

    @Override // le.e
    public int e() {
        return this.f297939g.getMinimumHeight();
    }

    @Override // le.e
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return true;
    }

    @Override // le.e
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f297938f = l16;
    }

    @Override // le.e
    public View getView() {
        return this.f297939g;
    }

    @Override // le.e
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // le.e
    public void hideKeyboard() {
        this.f297939g.u();
        this.f297936d.clearFocus();
        ((i) this.f297937e).f297897a.e(0);
    }

    @Override // le.e
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f297940h = new v(inputConnection);
        b();
    }

    @Override // le.e
    public void j(boolean z16) {
    }

    @Override // le.e
    public void k(o3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }

    @Override // le.e
    public void m(o3 o3Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return this.f297939g.q();
    }

    @Override // le.e
    public void setXMode(int i16) {
    }
}
