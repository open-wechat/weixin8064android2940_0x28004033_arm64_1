package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140577d;

    public n3(SightCaptureUI sightCaptureUI) {
        this.f140577d = sightCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SightCaptureUI sightCaptureUI = this.f140577d;
        if (sightCaptureUI.f140431m != null) {
            sightCaptureUI.X6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
