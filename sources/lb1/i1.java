package lb1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.d4;
import java.util.ArrayList;
import wq4.b00;
import wq4.c00;

/* loaded from: classes8.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f297146d;

    public i1(j1 j1Var) {
        this.f297146d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberAddView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f297146d;
        d0 d0Var = j1Var.f297162b;
        if (d0Var != null) {
            MMSwitchBtn mMSwitchBtn = j1Var.f297166f;
            Boolean boolValueOf = mMSwitchBtn != null ? Boolean.valueOf(mMSwitchBtn.f197967x) : null;
            kotlin.jvm.internal.o.d(boolValueOf);
            boolean zBooleanValue = boolValueOf.booleanValue();
            MMFormVerifyCodeInputView mMFormVerifyCodeInputView = j1Var.f297164d;
            String strValueOf = String.valueOf(mMFormVerifyCodeInputView != null ? mMFormVerifyCodeInputView.getText() : null);
            MMFormInputView mMFormInputView = j1Var.f297165e;
            String strValueOf2 = String.valueOf(mMFormInputView != null ? mMFormInputView.getText() : null);
            b1 b1Var = (b1) d0Var;
            l2 l2Var = l2.f297218a;
            String str = b1Var.f297090b;
            j2 j2VarA = l2Var.a(str);
            if (j2VarA != null) {
                j2 j2VarA2 = l2Var.a(str);
                Long lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297183o) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA.f297183o = lValueOf.longValue() + 1;
            }
            if (zBooleanValue) {
                j2 j2VarA3 = l2Var.a(str);
                if (j2VarA3 != null) {
                    j2 j2VarA4 = l2Var.a(str);
                    Long lValueOf2 = j2VarA4 != null ? Long.valueOf(j2VarA4.f297186r) : null;
                    kotlin.jvm.internal.o.d(lValueOf2);
                    j2VarA3.f297186r = lValueOf2.longValue() + 1;
                }
            } else {
                j2 j2VarA5 = l2Var.a(str);
                if (j2VarA5 != null) {
                    j2 j2VarA6 = l2Var.a(str);
                    Long lValueOf3 = j2VarA6 != null ? Long.valueOf(j2VarA6.f297187s) : null;
                    kotlin.jvm.internal.o.d(lValueOf3);
                    j2VarA5.f297187s = lValueOf3.longValue() + 1;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", "verifyCode mAppId:" + str + ", mobile:" + strValueOf + " code:" + strValueOf2, null);
            Context context = b1Var.f297089a;
            a1 a1Var = new a1(b1Var, zBooleanValue, strValueOf, d4.d(context, context.getString(R.string.a3w), true, null));
            b00 b00Var = new b00();
            b00Var.f395199d = str;
            b00Var.f395200e = strValueOf;
            b00Var.f395201f = strValueOf2;
            ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/checkverifycode", str, b00Var, c00.class).u(new g(a1Var))).p(new h(a1Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberAddView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
