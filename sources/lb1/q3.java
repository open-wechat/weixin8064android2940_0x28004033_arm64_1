package lb1;

import android.content.res.Resources;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class q3 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ z3 f297252d;

    public q3(z3 z3Var) {
        this.f297252d = z3Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View arg0) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(arg0);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialogNew$resetSendCodeTextToResend$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(arg0, "arg0");
        z3 z3Var = this.f297252d;
        if (z3Var.f297338h.f82308m) {
            z3Var.q();
        } else {
            String string = z3Var.f297334d.getString(R.string.m8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            z3Var.p(string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialogNew$resetSendCodeTextToResend$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
