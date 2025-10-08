package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import wq4.vr;

/* loaded from: classes4.dex */
public class y3 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ Intent f90079d;

    /* renamed from: e */
    public final /* synthetic */ CardShopUI f90080e;

    public y3(CardShopUI cardShopUI, Intent intent) {
        this.f90080e = cardShopUI;
        this.f90079d = intent;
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
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardShopUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (i16 == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardShopUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 > 0) {
            i16--;
        }
        CardShopUI cardShopUI = this.f90080e;
        vr vrVar = (vr) cardShopUI.f89527g.get(i16);
        if (!TextUtils.isEmpty(vrVar.f412756r) && !TextUtils.isEmpty(vrVar.f412757s)) {
            um1.d.d(cardShopUI.f89530m, vrVar.f412756r, vrVar.f412757s, 1052, this.f90079d.getIntExtra("key_from_appbrand_type", 0));
        } else if (!TextUtils.isEmpty(vrVar.f412755q)) {
            um1.d.j(cardShopUI, vrVar.f412755q, 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 4, cardShopUI.f89528h.g(), cardShopUI.f89528h.f(), "", vrVar.f412745d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardShopUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
