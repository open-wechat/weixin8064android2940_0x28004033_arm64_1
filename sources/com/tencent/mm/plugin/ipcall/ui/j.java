package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f134400d;

    public j(o oVar) {
        this.f134400d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPadController$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12061, 0, 0, 0, 1, 0, 0);
        o oVar = this.f134400d;
        String strReplace = oVar.f134475b.getText().toString().replace("+", "");
        Intent intent = new Intent(oVar.f134482i, (Class<?>) IPCallCountryCodeSelectUI.class);
        intent.putExtra("couttry_code", strReplace);
        intent.putExtra("CountryCodeUI_isShowCountryCode", true);
        oVar.f134482i.startActivityForResult(intent, 100);
        oVar.f134482i.overridePendingTransition(R.anim.df, -1);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/DialPadController$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
