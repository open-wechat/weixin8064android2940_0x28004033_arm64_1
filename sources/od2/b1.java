package od2;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import qb2.ee;

/* loaded from: classes3.dex */
public final class b1 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f317998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f317999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f318000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditText f318001g;

    public b1(int i16, g1 g1Var, u0 u0Var, EditText editText) {
        this.f317998d = i16;
        this.f317999e = g1Var;
        this.f318000f = u0Var;
        this.f318001g = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        boolean zHasFocus = view.hasFocus();
        EditText editText = this.f318001g;
        int i16 = this.f317998d;
        u0 u0Var = this.f318000f;
        g1 g1Var = this.f317999e;
        if (!zHasFocus) {
            ee eeVar = (ee) g1Var.f318174i.get(i16);
            String string = wk5.n0.q0(editText.getText().toString()).toString();
            eeVar.getClass();
            kotlin.jvm.internal.o.g(string, "<set-?>");
            eeVar.f334311a = string;
            u0Var.f318595f.setVisibility(8);
            return;
        }
        if (i16 != g1Var.f318180r) {
            Context context = u0Var.f318597h.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (!g1Var.v(context) && g1Var.f318180r >= 0 && g1Var.f318183u) {
                g1Var.f318183u = false;
                view.post(new y0(editText, g1Var));
                return;
            }
        }
        u0Var.f318595f.setVisibility(0);
        u0Var.itemView.post(new a1(i16, g1Var, u0Var));
    }
}
