package f03;

import android.view.View;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class z implements c {

    /* renamed from: d, reason: collision with root package name */
    public final View f224924d;

    /* renamed from: e, reason: collision with root package name */
    public InputConnection f224925e;

    /* renamed from: f, reason: collision with root package name */
    public final b f224926f;

    /* renamed from: g, reason: collision with root package name */
    public final p0 f224927g;

    /* renamed from: h, reason: collision with root package name */
    public final ee1.b f224928h;

    public z(View appBrandPageView, InputConnection inputConnection, b keyboardAction) {
        p0 p0Var;
        kotlin.jvm.internal.o.g(appBrandPageView, "appBrandPageView");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        this.f224924d = appBrandPageView;
        this.f224925e = inputConnection;
        this.f224926f = keyboardAction;
        w wVar = new w(this);
        int i16 = p0.f224869o;
        p0 p0Var2 = (p0) appBrandPageView.getRootView().findViewById(R.id.f41975i43);
        if (p0Var2 != null) {
            p0Var = p0Var2;
        } else {
            tc.f fVarB = tc.f.b(appBrandPageView);
            if (fVarB == null) {
                p0Var = null;
            } else {
                p0 p0Var3 = new p0(appBrandPageView.getContext());
                fVarB.a(p0Var3, false);
                p0Var2 = p0Var3;
                p0Var = p0Var2;
            }
        }
        p0Var.setOnDoneListener(wVar);
        this.f224927g = p0Var;
        this.f224928h = new x(this);
    }

    @Override // f03.c
    public void a(boolean z16) {
    }

    @Override // f03.c
    public void b() {
        this.f224924d.requestFocus();
        l.f224851a.c(this.f224927g, new y(this));
    }

    @Override // f03.c
    public View getView() {
        return this.f224927g;
    }

    @Override // f03.c
    public void hideKeyboard() {
        l.f224851a.b(this.f224927g, new v(this));
    }

    @Override // f03.c
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f224925e = inputConnection;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return this.f224927g.q();
    }

    @Override // f03.c
    public void setXMode(int i16) {
        this.f224927g.setXMode(i16);
    }
}
