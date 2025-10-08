package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143521d;

    public s(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143521d = nearLifeCreatePoiUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143521d;
        intent.setClass(nearLifeCreatePoiUI.getContext(), SelectPoiCategoryUI.class);
        nearLifeCreatePoiUI.startActivityForResult(intent, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
