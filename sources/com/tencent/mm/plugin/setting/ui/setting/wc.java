package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f152158d;

    public wc(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f152158d = settingsHearingAidFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i90.p0 p0Var = (i90.p0) bv4.n0.c(i90.p0.class);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f152158d;
        kotlinx.coroutines.x0 x0VarB = us4.m.b(settingsHearingAidFinishUI);
        i90.m0 m0Var = settingsHearingAidFinishUI.f151016e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("finalMode");
            throw null;
        }
        ((up3.t) p0Var).Ia(x0VarB, m0Var);
        com.tencent.xweb.z2.E(true, ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa(), ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga(), null);
        Intent intent = new Intent(settingsHearingAidFinishUI, (Class<?>) SettingsHearingAidInitUI.class);
        intent.putExtra("result_code", -1);
        intent.addFlags(603979776);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI2 = this.f152158d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(settingsHearingAidFinishUI2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsHearingAidFinishUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(settingsHearingAidFinishUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsHearingAidFinishUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
