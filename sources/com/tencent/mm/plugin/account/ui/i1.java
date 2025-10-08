package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class i1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f69592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f69594f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f69595g;

    public i1(Context context, String str, String str2, String str3) {
        this.f69592d = context;
        this.f69593e = str;
        this.f69594f = str2;
        this.f69595g = str3;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        int itemId = menuItem.getItemId();
        Context context = this.f69592d;
        if (itemId == 1) {
            l01.a.e("F100_100_QQ");
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(context.getClass().getName());
            sb6.append(",F100_100_QQ,");
            rg0.j1.b();
            sb6.append(rg0.m.f("F100_100_QQ"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            j1.a(context, context.getString(R.string.k4i));
            return;
        }
        if (itemId == 2) {
            l01.a.e("F100_100_Email");
            StringBuilder sb7 = new StringBuilder();
            rg0.j1.b();
            sb7.append(rg0.m.e());
            sb7.append(",");
            sb7.append(context.getClass().getName());
            sb7.append(",F100_100_Email,");
            rg0.j1.b();
            sb7.append(rg0.m.f("F100_100_Email"));
            sb7.append(",1");
            l01.a.c(10645, true, sb7.toString());
            j1.a(context, context.getString(R.string.f48239gi2) + com.tencent.mm.sdk.platformtools.k2.d());
            return;
        }
        if (itemId != 4) {
            if (itemId != 8) {
                return;
            }
            String string = context.getString(R.string.l8n);
            if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN")) {
                str = string + "zh_CN";
            } else {
                str = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fxz) + "/cgi-bin/newreadtemplate?t=help_center/w_index&Channel=Client&lang=";
            }
            j1.a(context, str);
            return;
        }
        l01.a.e("F100_100_phone");
        StringBuilder sb8 = new StringBuilder();
        rg0.j1.b();
        sb8.append(rg0.m.e());
        sb8.append(",");
        sb8.append(context.getClass().getName());
        sb8.append(",F100_100_phone,");
        rg0.j1.b();
        sb8.append(rg0.m.f("F100_100_phone"));
        sb8.append(",1");
        l01.a.c(10645, true, sb8.toString());
        if (tq4.lf.f366630k) {
            co.a.makeText(context, context.getString(R.string.f45971hz), 0).show();
            return;
        }
        Intent intent = new Intent(context, (Class<?>) MobileInputUI.class);
        String strSubstring = this.f69594f;
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf("+");
            if (iIndexOf != -1 && strSubstring.length() > 0) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            intent.putExtra("couttry_code", strSubstring);
        }
        String str2 = this.f69593e;
        if (str2 != null) {
            intent.putExtra("country_name", str2);
        }
        String str3 = this.f69595g;
        if (str3 != null) {
            intent.putExtra("bindmcontact_shortmobile", str3);
        }
        intent.putExtra("mobile_input_purpose", 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/ForgotPwdMenu", "loginBySMS", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/account/ui/ForgotPwdMenu", "loginBySMS", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
