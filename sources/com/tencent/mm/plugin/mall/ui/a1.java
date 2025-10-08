package com.tencent.mm.plugin.mall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d43.d f139553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139554e;

    public a1(MallIndexUI mallIndexUI, d43.d dVar) {
        this.f139554e = mallIndexUI;
        this.f139553d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallIndexUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f139554e.getContext(), this.f139553d.f208106a, true);
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallIndexUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
