package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import wq4.q84;

/* loaded from: classes4.dex */
public class ie implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI f158820d;

    public ie(SnsBaseGalleryUI snsBaseGalleryUI) {
        this.f158820d = snsBaseGalleryUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SnsBaseGalleryUI snsBaseGalleryUI = this.f158820d;
        SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
        if (snsInfoFlip == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$3");
            return false;
        }
        q84 cntMedia = snsInfoFlip.getCntMedia();
        if (cntMedia != null && cntMedia.f408100e == 2) {
            snsBaseGalleryUI.d7(com.tencent.mm.plugin.sns.model.i1.l(snsBaseGalleryUI.f157061p.getCntMedia()), true);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsBaseGalleryUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$3");
        return false;
    }
}
