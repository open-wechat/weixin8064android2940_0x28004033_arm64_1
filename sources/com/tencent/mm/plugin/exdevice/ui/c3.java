package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class c3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceLikeUI f93872d;

    public c3(ExdeviceLikeUI exdeviceLikeUI) {
        this.f93872d = exdeviceLikeUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ExdeviceLikeUI exdeviceLikeUI = this.f93872d;
        vv1.e eVar = (vv1.e) exdeviceLikeUI.f93744i.getItem(i16);
        Intent intent = new Intent(exdeviceLikeUI, (Class<?>) ExdeviceRankInfoUI.class);
        intent.putExtra("app_username", eVar.field_appusername);
        intent.putExtra("rank_id", eVar.field_rankID);
        intent.putExtra("device_type", 1);
        ExdeviceLikeUI exdeviceLikeUI2 = this.f93872d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(exdeviceLikeUI2, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$3", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        exdeviceLikeUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(exdeviceLikeUI2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$3", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        exdeviceLikeUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
