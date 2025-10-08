package tz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368357d;

    public j(FlexibleLivePhotoView flexibleLivePhotoView) {
        this.f368357d = flexibleLivePhotoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1$1$1");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368357d;
        FlexibleLivePhotoView.f(flexibleLivePhotoView).setVisibility(8);
        View viewA = FlexibleLivePhotoView.a(flexibleLivePhotoView);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleLivePhotoView$checkShowTranslateResImg$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleLivePhotoView$checkShowTranslateResImg$1$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1$1$1");
    }
}
