package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f134411d;

    public k(o oVar) {
        this.f134411d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPadController$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f134411d;
        TextView textView = oVar.f134475b;
        oVar.f134485l = textView.getText().toString();
        oVar.f134486m = oVar.f134476c.getText().toString();
        if (x8.K0(oVar.f134485l) || x8.K0(oVar.f134486m)) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("IPCall_LastInputPref", 0).getString("IPCall_LastInputPhoneNumber", "");
            if (!x8.K0(string)) {
                String strA = oVar.a(textView.getText().toString().replace("+", ""), cz2.f.i(string));
                oVar.f134486m = strA;
                oVar.e(strA, -1);
                oVar.b();
            }
        } else {
            oVar.f134485l = textView.getText().toString().replace("+", "");
            String str = oVar.f134485l + oVar.f134486m;
            MMActivity mMActivity = oVar.f134482i;
            String strE = cz2.c.e(mMActivity, str);
            oVar.f134487n = strE;
            oVar.f134488o = !x8.K0(strE) ? qo4.b.c(strE, mMActivity) : null;
            String strI = cz2.f.i(oVar.f134486m);
            SharedPreferences.Editor editorEdit = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("IPCall_LastInputPref", 0).edit();
            editorEdit.putString("IPCall_LastInputPhoneNumber", strI);
            editorEdit.apply();
            String string2 = textView.getText().toString();
            String str2 = oVar.f134484k;
            if (!x8.K0(string2)) {
                if (x8.K0(str2)) {
                    str2 = "";
                }
                SharedPreferences.Editor editorEdit2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("IPCall_LastInputPref", 0).edit();
                editorEdit2.putString("IPCall_LastInputCountryCode", string2.replace("+", ""));
                editorEdit2.putString("IPCall_LastInputCountryName", str2);
                editorEdit2.apply();
            }
            n nVar = oVar.f134474a;
            if (nVar != null) {
                String str3 = oVar.f134485l;
                String strI2 = cz2.f.i(oVar.f134486m);
                String str4 = oVar.f134487n;
                String str5 = oVar.f134488o;
                IPCallDialUI iPCallDialUI = (IPCallDialUI) nVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallDialUI", "onDial, countryCode: %s, phoneNumber: %s, contactId: %s, nickname: %s", str3, strI2, str4, str5);
                if (cz2.f.c(iPCallDialUI)) {
                    if (com.tencent.mm.plugin.ipcall.model.j.a().e(x8.O(str3, -1))) {
                        tw4.e1.r(iPCallDialUI, iPCallDialUI.getString(R.string.apz), iPCallDialUI.getString(R.string.aq0));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(12058, str3);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12059, 0, 0, 0, 0, 1);
                        Intent intent = new Intent(iPCallDialUI, (Class<?>) IPCallTalkUI.class);
                        intent.putExtra("IPCallTalkUI_contactId", str4);
                        intent.putExtra("IPCallTalkUI_countryCode", str3);
                        intent.putExtra("IPCallTalkUI_nickname", str5);
                        intent.putExtra("IPCallTalkUI_phoneNumber", strI2);
                        intent.putExtra("IPCallTalkUI_dialScene", iPCallDialUI.f134133v);
                        intent.putExtra("IPCallTalkUI_countryType", iPCallDialUI.f134134w);
                        iPCallDialUI.startActivityForResult(intent, 1001);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/DialPadController$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
