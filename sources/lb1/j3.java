package lb1;

import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class j3 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ k3 f297195d;

    public j3(k3 k3Var) {
        this.f297195d = k3Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View arg0) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(arg0);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialog$updateSendText$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(arg0, "arg0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "click the resend spanBuilder, do resend sms", null);
        k3 k3Var = this.f297195d;
        if (k3Var.f297204d.f82308m) {
            k3Var.e(false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "allow_send_sms is false, show send_verify_code_frequent error", null);
            String string = k3Var.f297201a.getString(R.string.m8);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k3Var.f(string);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberVerifyCodeDialog$updateSendText$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
