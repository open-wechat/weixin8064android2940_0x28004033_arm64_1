package com.tencent.mm.plugin.mmsight.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140571d;

    public m2(SightCaptureUI sightCaptureUI) {
        this.f140571d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SightCaptureUI sightCaptureUI = this.f140571d;
        View view = sightCaptureUI.f140443t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$16", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$16", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        sightCaptureUI.f140439r.setBackgroundResource(R.drawable.apb);
        sightCaptureUI.f140439r.setImageResource(R.raw.mmsight_camera_preview_icon_done);
        sightCaptureUI.f140439r.setEnabled(true);
    }
}
