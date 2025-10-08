package f03;

import android.view.View;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class e0 implements c {

    /* renamed from: d, reason: collision with root package name */
    public final View f224814d;

    /* renamed from: e, reason: collision with root package name */
    public InputConnection f224815e;

    /* renamed from: f, reason: collision with root package name */
    public final b f224816f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f224817g;

    /* renamed from: h, reason: collision with root package name */
    public final ee1.b f224818h;

    public e0(View appBrandPageView, InputConnection inputConnection, b keyboardAction) {
        x0 x0Var;
        kotlin.jvm.internal.o.g(appBrandPageView, "appBrandPageView");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        this.f224814d = appBrandPageView;
        this.f224815e = inputConnection;
        this.f224816f = keyboardAction;
        int i16 = x0.f224909t;
        x0 x0Var2 = (x0) appBrandPageView.getRootView().findViewById(R.id.pyp);
        if (x0Var2 != null) {
            x0Var = x0Var2;
        } else {
            tc.f fVarB = tc.f.b(appBrandPageView);
            if (fVarB == null) {
                x0Var = null;
            } else {
                x0 x0Var3 = new x0(appBrandPageView.getContext());
                fVarB.a(x0Var3, false);
                x0Var2 = x0Var3;
                x0Var = x0Var2;
            }
        }
        this.f224817g = x0Var;
        this.f224818h = new c0(this);
    }

    @Override // f03.c
    public void a(boolean z16) {
    }

    @Override // f03.c
    public void b() {
        this.f224814d.requestFocus();
        l.f224851a.c(this.f224817g, new d0(this));
    }

    @Override // f03.c
    public View getView() {
        return this.f224817g;
    }

    @Override // f03.c
    public void hideKeyboard() {
        l.f224851a.b(this.f224817g, new b0(this));
    }

    @Override // f03.c
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f224815e = inputConnection;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        x0 x0Var = this.f224817g;
        kotlin.jvm.internal.o.d(x0Var);
        return x0Var.q();
    }

    @Override // f03.c
    public void setXMode(int i16) {
    }
}
