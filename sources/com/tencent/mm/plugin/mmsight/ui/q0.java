package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMSightRecordViewTestUI f140607d;

    public q0(MMSightRecordViewTestUI mMSightRecordViewTestUI) {
        this.f140607d = mMSightRecordViewTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/MMSightRecordViewTestUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f140607d.f140411e.g(true, false);
        x3.i(new p0(this), 5000L);
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/MMSightRecordViewTestUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
