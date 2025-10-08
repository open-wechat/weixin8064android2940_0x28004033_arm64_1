package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d43.d f139742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139743e;

    public z0(MallIndexUI mallIndexUI, d43.d dVar) {
        this.f139743e = mallIndexUI;
        this.f139742d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mall/ui/MallIndexUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        new Intent();
        com.tencent.mm.wallet_core.ui.r1.b0(this.f139743e, this.f139742d.f208106a);
        ie0.a.h(this, "com/tencent/mm/plugin/mall/ui/MallIndexUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
