package wd2;

import android.webkit.ValueCallback;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x3 f390903a;

    public i0(x3 x3Var) {
        this.f390903a = x3Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        x3 x3Var = this.f390903a;
        com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "#goMiniApp callback=" + str, null);
        if (str == null || str.length() == 0) {
            return;
        }
        x3Var.f391178w1 = null;
        lf0.e eVarF = new lf0.g(str).f(oa.b.COUPON);
        if (eVarF != null) {
            lf0.g gVarK = eVarF.k(0);
            String strOptString = gVarK.optString("stockId");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            if (strOptString.length() > 0) {
                r rVar = new r(x3Var);
                String strOptString2 = gVarK.optString("stockId");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                rVar.f391050a = strOptString2;
                String strOptString3 = gVarK.optString("stockName");
                kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                rVar.f391051b = strOptString3;
                x3Var.f391178w1 = rVar;
            }
        }
        r rVar2 = x3Var.f391178w1;
        oh5.g gVar = x3Var.L;
        if (rVar2 == null) {
            ((TextView) ((oh5.n) gVar).getValue()).setText(x3Var.getActivity().getResources().getString(R.string.e0b));
            return;
        }
        TextView textView = (TextView) ((oh5.n) gVar).getValue();
        r rVar3 = x3Var.f391178w1;
        textView.setText(rVar3 != null ? rVar3.f391051b : null);
    }
}
