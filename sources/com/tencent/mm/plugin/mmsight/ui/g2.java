package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140537d;

    public g2(SightCaptureUI sightCaptureUI) {
        this.f140537d = sightCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SightCaptureUI sightCaptureUI = this.f140537d;
        eo.e eVar = sightCaptureUI.f140455y0;
        if (eVar != null) {
            eVar.a();
        }
        sightCaptureUI.T6();
        sightCaptureUI.P6(true);
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
