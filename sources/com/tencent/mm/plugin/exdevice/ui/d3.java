package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceLikeUI f93880d;

    public d3(ExdeviceLikeUI exdeviceLikeUI) {
        this.f93880d = exdeviceLikeUI;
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
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ExdeviceLikeUI exdeviceLikeUI = this.f93880d;
        vv1.e eVar = (vv1.e) exdeviceLikeUI.f93740e.get(i16);
        Intent intent = new Intent();
        intent.putExtra("rank_id", eVar.field_rankID);
        intent.putExtra("device_type", 1);
        intent.putExtra("locate_to_username", eVar.field_username);
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        intent.putExtra("app_username", nt0.x1.c("gh_43f2581f6fd6"));
        oq4.l.j(exdeviceLikeUI, "exdevice", ".ui.ExdeviceRankInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceLikeUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
