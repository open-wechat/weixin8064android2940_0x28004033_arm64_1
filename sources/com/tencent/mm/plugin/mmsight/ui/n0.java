package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMSightRecordViewTestUI f140574d;

    public n0(MMSightRecordViewTestUI mMSightRecordViewTestUI) {
        this.f140574d = mMSightRecordViewTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/MMSightRecordViewTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f140574d.f140411e.j(new m0(this), true);
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/MMSightRecordViewTestUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
