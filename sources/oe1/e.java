package oe1;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.networking.c0;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.widget.sms.EditVerifyCodeViewNew;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.d4;
import e65.q;
import kotlin.jvm.internal.o;
import lb1.j;
import lb1.j2;
import lb1.o3;
import lb1.w3;
import lb1.y3;
import lb1.z3;
import wq4.b00;
import wq4.c00;

/* loaded from: classes8.dex */
public class e implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditVerifyCodeViewNew f318879d;

    public e(EditVerifyCodeViewNew editVerifyCodeViewNew) {
        this.f318879d = editVerifyCodeViewNew;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextView[] textViewArr;
        i iVar;
        if (editable == null) {
            return;
        }
        editable.toString();
        String string = editable.toString();
        int i16 = EditVerifyCodeViewNew.f86839h;
        EditVerifyCodeViewNew editVerifyCodeViewNew = this.f318879d;
        editVerifyCodeViewNew.getClass();
        int length = string.length();
        int i17 = 0;
        while (true) {
            textViewArr = editVerifyCodeViewNew.f86841e;
            if (i17 >= length) {
                break;
            }
            char cCharAt = string.charAt(i17);
            textViewArr[i17].setText(String.valueOf(cCharAt));
            textViewArr[i17].setSelected(false);
            m2.j("MicroMsg.EditVerifyCodeViewNew", "i:%d text:%s", Integer.valueOf(i17), String.valueOf(cCharAt));
            i17++;
        }
        boolean z16 = true;
        int i18 = length;
        while (true) {
            if (i18 >= 6) {
                break;
            }
            m2.j("MicroMsg.EditVerifyCodeViewNew", "i:%d text:%s", Integer.valueOf(i18), "");
            textViewArr[i18].setText("");
            if (z16) {
                textViewArr[i18].setSelected(true);
                z16 = false;
            } else {
                textViewArr[i18].setSelected(false);
            }
            i18++;
        }
        if (length != 6 || (iVar = editVerifyCodeViewNew.f86843g) == null) {
            return;
        }
        z3 z3Var = ((o3) iVar).f297239a;
        EditVerifyCodeViewNew editVerifyCodeViewNew2 = z3Var.f297345r;
        String text = editVerifyCodeViewNew2 != null ? editVerifyCodeViewNew2.getText() : null;
        String str = text != null ? text : "";
        m2.j("Luggage.FULL.PhoneNumberVerifyCodeDialogNew", "doVerifyCode: code:".concat(str), null);
        j2 j2Var = z3Var.f297337g;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297192x);
            o.d(lValueOf);
            j2Var.f297192x = lValueOf.longValue() + 1;
        }
        Context context = z3Var.f297334d;
        d4 d4VarD = d4.d(context, context.getString(R.string.a3w), true, null);
        PhoneItem phoneItem = z3Var.f297338h;
        boolean z17 = phoneItem.f82309n;
        String mobile = phoneItem.f82302d;
        String appId = z3Var.f297336f;
        if (z17) {
            o.g(appId, "appId");
            o.g(mobile, "mobile");
            w3 w3Var = new w3(z3Var, d4VarD);
            b00 b00Var = new b00();
            b00Var.f395199d = appId;
            b00Var.f395200e = mobile;
            b00Var.f395201f = str;
            ((q) ((c0) uc.f.a(c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/checkverifycode", appId, b00Var, c00.class).u(new lb1.i(w3Var))).p(new j(w3Var));
            return;
        }
        o.g(appId, "appId");
        o.g(mobile, "mobile");
        y3 y3Var = new y3(d4VarD, z3Var);
        b00 b00Var2 = new b00();
        b00Var2.f395199d = appId;
        b00Var2.f395200e = mobile;
        b00Var2.f395201f = str;
        ((q) ((c0) uc.f.a(c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/checkverifycode", appId, b00Var2, c00.class).u(new lb1.g(y3Var))).p(new lb1.h(y3Var));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
