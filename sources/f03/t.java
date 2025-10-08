package f03;

import android.graphics.Insets;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class t implements c {

    /* renamed from: d, reason: collision with root package name */
    public final View f224892d;

    /* renamed from: e, reason: collision with root package name */
    public InputConnection f224893e;

    /* renamed from: f, reason: collision with root package name */
    public final b f224894f;

    /* renamed from: g, reason: collision with root package name */
    public int f224895g;

    /* renamed from: h, reason: collision with root package name */
    public final k0 f224896h;

    /* renamed from: i, reason: collision with root package name */
    public final ee1.b f224897i;

    public t(View appBrandPageView, InputConnection inputConnection, b keyboardAction) {
        k0 k0Var;
        kotlin.jvm.internal.o.g(appBrandPageView, "appBrandPageView");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        kotlin.jvm.internal.o.g(keyboardAction, "keyboardAction");
        this.f224892d = appBrandPageView;
        this.f224893e = inputConnection;
        this.f224894f = keyboardAction;
        r rVar = new r(this);
        int i16 = k0.f224842o;
        k0 k0Var2 = (k0) appBrandPageView.getRootView().findViewById(R.id.f39898y6);
        if (k0Var2 != null) {
            k0Var = k0Var2;
        } else {
            tc.f fVarB = tc.f.b(appBrandPageView);
            if (fVarB == null) {
                k0Var = null;
            } else {
                k0 k0Var3 = new k0(appBrandPageView.getContext());
                fVarB.a(k0Var3, false);
                k0Var2 = k0Var3;
                k0Var = k0Var2;
            }
        }
        k0Var.setOnDoneListener(rVar);
        this.f224896h = k0Var;
        this.f224897i = new s(this);
    }

    @Override // f03.c
    public void a(boolean z16) {
    }

    @Override // f03.c
    public void b() {
        this.f224892d.requestFocus();
        int i16 = this.f224895g;
        k0 k0Var = this.f224896h;
        k0Var.setXMode(i16);
        ee1.b bVar = this.f224897i;
        if (bVar != null) {
            k0Var.setInputEventReceiver(bVar);
            k0Var.setVisibility(0);
        }
        ((o) this.f224894f).f224867a.d();
    }

    @Override // f03.c
    public View getView() {
        return this.f224896h;
    }

    @Override // f03.c
    public void hideKeyboard() {
        k0 k0Var = this.f224896h;
        k0Var.setVisibility(8);
        EditText editText = k0Var.f224848i;
        if (editText != null) {
            editText.clearFocus();
            k0Var.f224848i = null;
            k0Var.f224846g = null;
            k0Var.f224845f = false;
        }
        this.f224892d.clearFocus();
        o oVar = (o) this.f224894f;
        oVar.getClass();
        oVar.f224867a.e(Insets.of(0, 0, 0, 0));
        if (k0Var.getParent() != null) {
            ViewParent parent = k0Var.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(k0Var);
        }
    }

    @Override // f03.c
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f224893e = inputConnection;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        return this.f224896h.q();
    }

    @Override // f03.c
    public void setXMode(int i16) {
        this.f224895g = i16;
        this.f224896h.setXMode(i16);
    }
}
