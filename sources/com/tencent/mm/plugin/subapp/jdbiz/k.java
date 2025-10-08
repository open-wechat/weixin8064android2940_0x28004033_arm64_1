package com.tencent.mm.plugin.subapp.jdbiz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import nt0.f8;
import nt0.n8;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f162228d;

    /* renamed from: e */
    public final /* synthetic */ l f162229e;

    public k(l lVar, o oVar) {
        this.f162229e = lVar;
        this.f162228d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f162229e;
        lVar.getClass();
        int iIntValue = ((Integer) n8.b().q().l(15, 0)).intValue();
        boolean z16 = n8.e().f66676n;
        o oVar = this.f162228d;
        if (!z16 || 1 != iIntValue) {
            String strFa = q.fa(oVar.f162251o, 4);
            Bundle bundle = new Bundle();
            bundle.putString(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, oVar.f162238b);
            bundle.putString("jump_url", strFa);
            ((f8) n8.f()).b(37, a3.f181960a.getString(R.string.xr), oVar.f162247k, strFa, "bizjd", bundle);
            lVar.f162230d.alive();
            g0.INSTANCE.c(11178, strFa, q.ga().Ca().f162238b, 4);
            return;
        }
        String strFa2 = q.fa(oVar.f162251o, 5);
        Context context = a3.f181960a;
        String str = oVar.f162248l;
        String str2 = oVar.f162249m;
        String str3 = oVar.f162250n;
        String str4 = oVar.f162238b;
        int i16 = JDRemindDialog.f162217g;
        Intent intent = new Intent(context, (Class<?>) JDRemindDialog.class);
        intent.putExtra("alertcontent", str);
        intent.putExtra("alertconfirm", str2);
        intent.putExtra("alert_cancel", str3);
        intent.putExtra("alertjumpurl", strFa2);
        intent.putExtra("alert_activityid", str4);
        intent.addFlags(805306368);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/subapp/jdbiz/JDRemindDialog", "showAlert", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/subapp/jdbiz/JDRemindDialog", "showAlert", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        g0.INSTANCE.c(11178, strFa2, q.ga().Ca().f162238b, 5);
    }
}
