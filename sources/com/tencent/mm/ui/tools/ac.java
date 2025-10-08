package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ac implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoneSelectOtherCountryPreference f197035d;

    public ac(ZoneSelectOtherCountryPreference zoneSelectOtherCountryPreference) {
        this.f197035d = zoneSelectOtherCountryPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ZoneSelectOtherCountryPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bc bcVar = this.f197035d.L;
        if (bcVar != null) {
            z5 z5Var = (z5) bcVar;
            z5Var.getClass();
            MultiStageCitySelectUI multiStageCitySelectUI = z5Var.f197560a;
            Intent intent = new Intent(multiStageCitySelectUI, (Class<?>) MultiStageCitySelectUI.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("GetAddress", multiStageCitySelectUI.f196881r);
            bundle.putBoolean("ShowSelectedLocation", multiStageCitySelectUI.f196883t);
            bundle.putBoolean("IsSelectNonChinaCountry", true);
            bundle.putBoolean("IsAutoPosition", false);
            bundle.putBoolean("IsNeedShowSearchBar", true);
            intent.putExtras(bundle);
            if (!multiStageCitySelectUI.D.isEmpty()) {
                intent.putStringArrayListExtra("BlockedCountries", multiStageCitySelectUI.D);
            }
            multiStageCitySelectUI.startActivityForResult(intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/ZoneSelectOtherCountryPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
