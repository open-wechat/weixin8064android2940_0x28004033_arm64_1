package th1;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import hl.r2;

/* loaded from: classes7.dex */
public final class w1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public r2 f364554d;

    /* renamed from: e, reason: collision with root package name */
    public ft4.f f364555e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final void I3(w1 w1Var, b2 b2Var) {
        w1Var.getClass();
        if (!b2Var.f364427n.isEmpty()) {
            String string = w1Var.getString(R.string.ig8);
            r2 r2Var = w1Var.f364554d;
            if (r2Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var.c().setText(string + '(' + b2Var.f364427n.size() + ')');
            r2 r2Var2 = w1Var.f364554d;
            if (r2Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var2.c().setEnabled(true);
        } else {
            r2 r2Var3 = w1Var.f364554d;
            if (r2Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var3.c().setText(R.string.ig8);
            r2 r2Var4 = w1Var.f364554d;
            if (r2Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var4.c().setEnabled(false);
        }
        if (b2Var.f364428o <= 0) {
            r2 r2Var5 = w1Var.f364554d;
            if (r2Var5 != null) {
                r2Var5.a().setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        r2 r2Var6 = w1Var.f364554d;
        if (r2Var6 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var6.a().setVisibility(0);
        r2 r2Var7 = w1Var.f364554d;
        if (r2Var7 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        TextView textViewA = r2Var7.a();
        r2 r2Var8 = w1Var.f364554d;
        if (r2Var8 != null) {
            textViewA.setText(r2Var8.a().getContext().getString(R.string.mwm, x8.S1(b2Var.f364428o)));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View rootView = getRootView();
        r2 r2Var = new r2(rootView);
        this.f364554d = r2Var;
        if (r2Var.f262912k == null) {
            r2Var.f262912k = (RelativeLayout) rootView.findViewById(R.id.f40151sh3);
        }
        r2Var.f262912k.setVisibility(0);
        r2 r2Var2 = this.f364554d;
        if (r2Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var2.b().setVisibility(8);
        r2 r2Var3 = this.f364554d;
        if (r2Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var3.c().setOnClickListener(new u1(this));
        ft4.f fVarD3 = this.f364555e;
        if (fVarD3 == null) {
            fVarD3 = D3();
            this.f364555e = fVarD3;
        }
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new v1(this));
        }
    }
}
