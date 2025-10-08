package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169373d;

    public i2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169373d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169373d;
        WcPayRealnameVerifyIdInputUI.L6(wcPayRealnameVerifyIdInputUI);
        wcPayRealnameVerifyIdInputUI.hideTenpayKB();
        if (wcPayRealnameVerifyIdInputUI.A) {
            wcPayRealnameVerifyIdInputUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "go to detail address ui", null);
            Intent intent = new Intent(wcPayRealnameVerifyIdInputUI.getContext(), (Class<?>) WcPayRealnameInputAddressUI.class);
            intent.putExtra("key_countrycode", (String) wcPayRealnameVerifyIdInputUI.B.f169445i.getValue());
            intent.putExtra("key_provincecode", (String) wcPayRealnameVerifyIdInputUI.B.f169446m.getValue());
            intent.putExtra("key_citycode", (String) wcPayRealnameVerifyIdInputUI.B.f169447n.getValue());
            intent.putExtra("key_zone", (String) wcPayRealnameVerifyIdInputUI.B.f169448o.getValue());
            intent.putExtra("key_address", (String) wcPayRealnameVerifyIdInputUI.B.f169449p.getValue());
            intent.putExtra("key_exclude_country", wcPayRealnameVerifyIdInputUI.F);
            wcPayRealnameVerifyIdInputUI.startActivityForResult(intent, 4);
        } else {
            wcPayRealnameVerifyIdInputUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "go to select address ui", null);
            Intent intent2 = new Intent();
            intent2.putExtra("GetAddress", true);
            intent2.putExtra("ShowSelectedLocation", false);
            intent2.putExtra("IsRealNameVerifyScene", true);
            intent2.putExtra("IsNeedShowSearchBar", true);
            oq4.l.v(wcPayRealnameVerifyIdInputUI.getContext(), ".ui.tools.MultiStageCitySelectUI", intent2, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
