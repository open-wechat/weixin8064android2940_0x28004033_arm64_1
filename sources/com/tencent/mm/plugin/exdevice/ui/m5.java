package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class m5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankDataSourceUI f94024d;

    public m5(ExdeviceRankDataSourceUI exdeviceRankDataSourceUI) {
        this.f94024d = exdeviceRankDataSourceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankDataSourceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExdeviceRankDataSourceUI exdeviceRankDataSourceUI = this.f94024d;
        exdeviceRankDataSourceUI.startActivityForResult(new Intent(exdeviceRankDataSourceUI.getContext(), (Class<?>) ExdeviceAddDataSourceUI.class), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankDataSourceUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
