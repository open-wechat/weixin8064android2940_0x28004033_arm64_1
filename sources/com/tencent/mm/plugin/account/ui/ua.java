package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ua implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69865d;

    public ua(MobileInputUI mobileInputUI) {
        this.f69865d = mobileInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!com.tencent.mm.sdk.platformtools.aa.b()) {
            Intent intent = new Intent();
            MobileInputUI mobileInputUI = this.f69865d;
            intent.putExtra("country_name", mobileInputUI.D);
            intent.putExtra("couttry_code", mobileInputUI.E);
            intent.putExtra("iso_code", mobileInputUI.F);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.l(intent, mobileInputUI, 100);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
