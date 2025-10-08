package n10;

import android.app.Activity;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import e55.c1;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f308142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(i0 i0Var) {
        super(0);
        this.f308142d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = this.f308142d;
        Activity context = i0Var.getContext();
        MMEditText mMEditTextE = i0Var.L3().e();
        kotlin.jvm.internal.o.f(mMEditTextE, "getEtCustomText(...)");
        hl.b bVarL3 = i0Var.L3();
        if (bVarL3.f262483f == null) {
            bVarL3.f262483f = (LinearLayout) bVarL3.f262478a.findViewById(R.id.d6f);
        }
        LinearLayout linearLayout = bVarL3.f262483f;
        kotlin.jvm.internal.o.f(linearLayout, "getEditLayout(...)");
        return new c1(context, mMEditTextE, linearLayout, i0Var.L3().f(), i0Var.K3());
    }
}
