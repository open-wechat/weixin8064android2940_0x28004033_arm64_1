package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BannerActView f139551d;

    public a(BannerActView bannerActView) {
        this.f139551d = bannerActView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/BannerActView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BannerActView bannerActView = this.f139551d;
        bannerActView.setVisibility(8);
        List list = bannerActView.f139457d;
        if (list == null || list.size() < 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MallLogic", "func[setBannerRedDotClick] actList null or empty", null);
        } else {
            int i16 = ((sf4.a) list.get(0)).f355717a;
            rg0.j1.i();
            rg0.j1.u().d().w(270342, Integer.valueOf(i16));
            rg0.j1.i();
            rg0.j1.u().d().i(true);
        }
        List list2 = bannerActView.f139457d;
        if (list2 != null && list2.size() > 0) {
            com.tencent.mm.wallet_core.ui.r1.Y(bannerActView.getContext(), ((sf4.a) bannerActView.f139457d.get(0)).f355719c, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/BannerActView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
