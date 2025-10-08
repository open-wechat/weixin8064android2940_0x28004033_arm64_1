package le;

import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.n2;
import com.tencent.mm.plugin.appbrand.widget.input.o3;

/* loaded from: classes12.dex */
public final class q implements e {

    /* renamed from: d, reason: collision with root package name */
    public final View f297924d;

    /* renamed from: e, reason: collision with root package name */
    public final c f297925e;

    /* renamed from: f, reason: collision with root package name */
    public int f297926f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f297927g;

    /* renamed from: h, reason: collision with root package name */
    public final n2 f297928h;

    /* renamed from: i, reason: collision with root package name */
    public ee1.b f297929i;

    public q(View appBrandPageView, InputConnection inputConnection, c keyboardAction) {
        kotlin.jvm.internal.o.g(appBrandPageView, "appBrandPageView");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        this.f297924d = appBrandPageView;
        this.f297925e = keyboardAction;
        n nVar = new n(this);
        n2 n2VarV = n2.v(appBrandPageView, null);
        n2VarV.setOnDoneListener(nVar);
        this.f297928h = n2VarV;
        this.f297929i = new o(inputConnection);
    }

    @Override // le.e
    public void a(boolean z16) {
    }

    @Override // le.e
    public void b() {
        this.f297924d.requestFocus();
        int i16 = this.f297926f;
        n2 n2Var = this.f297928h;
        n2Var.setXMode(i16);
        ee1.b bVar = this.f297929i;
        if (bVar != null) {
            n2Var.setInputEventReceiver(bVar);
            n2Var.setVisibility(0);
        }
        ((i) this.f297925e).f297897a.d();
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
        return this.f297928h.getMinimumHeight();
    }

    @Override // le.e
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return true;
    }

    @Override // le.e
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f297927g = l16;
    }

    @Override // le.e
    public View getView() {
        return this.f297928h;
    }

    @Override // le.e
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // le.e
    public void hideKeyboard() {
        n2 n2Var = this.f297928h;
        n2Var.setVisibility(8);
        EditText editText = n2Var.f86294h;
        if (editText != null) {
            editText.clearFocus();
            n2Var.f86294h = null;
            n2Var.f86292f = null;
            n2Var.f86291e = false;
        }
        this.f297924d.clearFocus();
        ((i) this.f297925e).f297897a.e(0);
    }

    @Override // le.e
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f297929i = new p(inputConnection);
        b();
    }

    @Override // le.e
    public void j(boolean z16) {
        n2 n2Var = this.f297928h;
        n2Var.setComponentView(z16);
        n2Var.w();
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
        return this.f297928h.q();
    }

    @Override // le.e
    public void setXMode(int i16) {
        this.f297926f = i16;
        this.f297928h.setXMode(i16);
    }
}
