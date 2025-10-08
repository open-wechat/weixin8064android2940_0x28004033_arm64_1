package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class fd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69533d;

    public fd(MobileVerifyUI mobileVerifyUI) {
        this.f69533d = mobileVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileVerifyUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MobileVerifyUI mobileVerifyUI = this.f69533d;
        int i16 = mobileVerifyUI.f69232u;
        int i17 = 3;
        if (i16 == 2) {
            l01.a.e("R200_500");
        } else if (i16 == 3) {
            l01.a.e("F200_300");
        }
        Intent intent = new Intent(mobileVerifyUI, (Class<?>) RegByMobileVoiceVerifyUI.class);
        Bundle bundle = new Bundle();
        bundle.putString("bindmcontact_mobile", mobileVerifyUI.f69223i);
        int i18 = mobileVerifyUI.f69232u;
        if (i18 == 2) {
            i17 = 0;
        } else if (i18 == 3) {
            i17 = 2;
        }
        bundle.putInt("voice_verify_type", i17);
        intent.putExtras(bundle);
        MobileVerifyUI mobileVerifyUI2 = this.f69533d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(mobileVerifyUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/MobileVerifyUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileVerifyUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(mobileVerifyUI2, "com/tencent/mm/plugin/account/ui/MobileVerifyUI$7", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileVerifyUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
