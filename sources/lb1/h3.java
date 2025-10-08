package lb1;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.ui.widget.dialog.d4;
import wq4.b00;
import wq4.c00;

/* loaded from: classes8.dex */
public final class h3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f297144d;

    public h3(k3 k3Var) {
        this.f297144d = k3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Editable text;
        Editable text2;
        Editable text3;
        Object[] objArr = new Object[1];
        k3 k3Var = this.f297144d;
        EditText editText = k3Var.f297207g;
        boolean z16 = false;
        objArr[0] = editText != null ? editText.getText() : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "to verify sms %s", objArr);
        EditText editText2 = k3Var.f297207g;
        if (editText2 != null && (text3 = editText2.getText()) != null && text3.length() == 6) {
            z16 = true;
        }
        Context context = k3Var.f297201a;
        if (!z16) {
            Integer numValueOf = (editText2 == null || (text2 = editText2.getText()) == null) ? null : Integer.valueOf(text2.length());
            kotlin.jvm.internal.o.d(numValueOf);
            if (numValueOf.intValue() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "code is empty", null);
                com.tencent.mm.plugin.appbrand.utils.m1.a(context, context.getString(R.string.ma), context.getString(R.string.m4), f3.f297136d);
                return;
            }
            Integer numValueOf2 = (editText2 == null || (text = editText2.getText()) == null) ? null : Integer.valueOf(text.length());
            kotlin.jvm.internal.o.d(numValueOf2);
            if (numValueOf2.intValue() < 6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "code is length is < 6", null);
                com.tencent.mm.plugin.appbrand.utils.m1.a(context, context.getString(R.string.mb), context.getString(R.string.m4), g3.f297140d);
                return;
            }
            return;
        }
        dialogInterface.dismiss();
        k3Var.g();
        View view = k3Var.f297206f;
        if (view != null) {
            view.post(new b3(k3Var));
        }
        String strValueOf = String.valueOf(editText2 != null ? editText2.getText() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "doVerifyCode", null);
        j2 j2Var = k3Var.f297203c;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297192x);
            kotlin.jvm.internal.o.d(lValueOf);
            j2Var.f297192x = lValueOf.longValue() + 1;
        }
        d4 d4VarD = d4.d(context, context.getString(R.string.a3w), true, null);
        PhoneItem phoneItem = k3Var.f297204d;
        boolean z17 = phoneItem.f82309n;
        String mobile = phoneItem.f82302d;
        String appId = k3Var.f297202b;
        if (z17) {
            kotlin.jvm.internal.o.g(appId, "appId");
            kotlin.jvm.internal.o.g(mobile, "mobile");
            w2 w2Var = new w2(d4VarD, k3Var);
            b00 b00Var = new b00();
            b00Var.f395199d = appId;
            b00Var.f395200e = mobile;
            b00Var.f395201f = strValueOf;
            ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/checkverifycode", appId, b00Var, c00.class).u(new i(w2Var))).p(new j(w2Var));
            return;
        }
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mobile, "mobile");
        z2 z2Var = new z2(d4VarD, k3Var);
        b00 b00Var2 = new b00();
        b00Var2.f395199d = appId;
        b00Var2.f395200e = mobile;
        b00Var2.f395201f = strValueOf;
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/checkverifycode", appId, b00Var2, c00.class).u(new g(z2Var))).p(new h(z2Var));
    }
}
