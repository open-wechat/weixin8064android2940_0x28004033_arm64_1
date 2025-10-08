package com.tencent.mm.plugin.location.ui.impl;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import vz1.v3;

/* loaded from: classes9.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a f136080d;

    public b(a aVar) {
        this.f136080d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/BaseMapUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        a aVar = this.f136080d;
        intent.putExtra("key_fav_item_id", aVar.n().getLongExtra("kFavInfoLocalId", -1L));
        intent.putExtra("key_fav_result_list", aVar.n().getStringArrayListExtra("kTags"));
        v3 v3Var = (v3) bv4.n0.c(v3.class);
        Intent intentN = aVar.n();
        String str = aVar.f136073v;
        long j16 = aVar.f136072u;
        int i16 = v3.f387455f1;
        ((s02.i) v3Var).da(intentN, str, j16, 7);
        vz1.o1.D0(aVar.f136058d, ".ui.FavTagEditUI", intent, 4100, null);
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/BaseMapUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
