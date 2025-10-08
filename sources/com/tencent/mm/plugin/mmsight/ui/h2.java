package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140543d;

    public h2(SightCaptureUI sightCaptureUI) {
        this.f140543d = sightCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SightCaptureUI.H1;
        SightCaptureUI sightCaptureUI = this.f140543d;
        int i17 = sightCaptureUI.f140428h;
        boolean z16 = true;
        if (i17 != 4 && i17 != 3 && i17 != 1 && i17 != 8 && i17 != 9) {
            z16 = false;
        }
        if (!z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        sightCaptureUI.finish();
        sightCaptureUI.overridePendingTransition(-1, R.anim.f34724e1);
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
