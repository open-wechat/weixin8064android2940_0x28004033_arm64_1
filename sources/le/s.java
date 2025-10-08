package le;

import android.view.View;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.l5;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.t3;

/* loaded from: classes12.dex */
public final class s implements e {

    /* renamed from: d, reason: collision with root package name */
    public final View f297931d;

    /* renamed from: e, reason: collision with root package name */
    public final t3 f297932e;

    public s(b appBrandXWebKeyboard, c keyboardAction) {
        kotlin.jvm.internal.o.g(appBrandXWebKeyboard, "appBrandXWebKeyboard");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        View viewA = appBrandXWebKeyboard.a();
        kotlin.jvm.internal.o.d(viewA);
        this.f297931d = viewA;
        t3 t3VarG = t3.G(viewA, appBrandXWebKeyboard.b(), null);
        kotlin.jvm.internal.o.f(t3VarG, "settleKeyboard(...)");
        this.f297932e = t3VarG;
    }

    @Override // le.e
    public void a(boolean z16) {
        this.f297932e.a(z16);
    }

    @Override // le.e
    public void b() {
        View view = this.f297931d;
        view.requestFocus();
        InputMethodManager inputMethodManagerB = l5.b(view);
        if (inputMethodManagerB.showSoftInput(view, 1)) {
            return;
        }
        inputMethodManagerB.showSoftInput(view, 2);
    }

    @Override // le.e
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
    }

    @Override // le.e
    public void d(int i16) {
        this.f297932e.d(i16);
    }

    @Override // le.e
    public int e() {
        return this.f297932e.getMinimumHeight();
    }

    @Override // le.e
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return this.f297932e.f(text);
    }

    @Override // le.e
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f297932e.setOnDoneListener(new r(l16));
    }

    @Override // le.e
    public View getView() {
        return this.f297932e;
    }

    @Override // le.e
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f297932e.f86419w = text;
    }

    @Override // le.e
    public void hideKeyboard() {
        View view = this.f297931d;
        l5.b(view).hideSoftInputFromWindow(view.getWindowToken(), 0);
        view.clearFocus();
    }

    @Override // le.e
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
    }

    @Override // le.e
    public void j(boolean z16) {
        t3 t3Var = this.f297932e;
        t3Var.setComponentView(z16);
        t3Var.M();
    }

    @Override // le.e
    public void k(o3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f297932e.k(listener);
    }

    @Override // le.e
    public void m(o3 o3Var) {
        this.f297932e.m(o3Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return this.f297932e.q();
    }

    @Override // le.e
    public void setXMode(int i16) {
    }
}
