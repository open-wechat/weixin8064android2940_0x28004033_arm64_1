package ir3;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppHalfScreenHelper f272212d;

    public u(AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper) {
        this.f272212d = adGalleryOpenAppHalfScreenHelper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$initExpandAreaClick$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper$initExpandAreaClick$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button buttonH = this.f272212d.h();
        if (buttonH != null) {
            buttonH.performClick();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2000, 7);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper$initExpandAreaClick$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$initExpandAreaClick$2");
    }
}
