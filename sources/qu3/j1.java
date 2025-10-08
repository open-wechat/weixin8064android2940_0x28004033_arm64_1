package qu3;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class j1 {
    public static void a(View view) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        SnsMethodCalculate.markStartTimeMs("animHideView", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        if (view.getVisibility() == 0) {
            view.hashCode();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/helper/FullCardCoverImageHelper", "animHideView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/helper/FullCardCoverImageHelper", "animHideView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            view.startAnimation(alphaAnimation);
        }
        SnsMethodCalculate.markEndTimeMs("animHideView", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
    }

    public static void b(View view) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        SnsMethodCalculate.markStartTimeMs("animShowView", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        if (view.getVisibility() != 0) {
            view.hashCode();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/helper/FullCardCoverImageHelper", "animShowView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/helper/FullCardCoverImageHelper", "animShowView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            view.startAnimation(alphaAnimation);
        }
        SnsMethodCalculate.markEndTimeMs("animShowView", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
    }

    public static void c(com.tencent.mm.plugin.sns.storage.n nVar, int i16, ImageView imageView, ImageView imageView2) {
        SnsMethodCalculate.markStartTimeMs("checkCoverImageState", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        if (nVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkCoverImageState", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        } else {
            x3.h(new i1(i16, nVar, imageView, nVar.f156335i, imageView2, nVar.f156336j));
            SnsMethodCalculate.markEndTimeMs("checkCoverImageState", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        }
    }

    public static void d(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("checkResetCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markStartTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
            imageView.setVisibility(4);
            imageView.setImageDrawable(null);
            imageView.setTag(R.id.n1z, "");
            SnsMethodCalculate.markEndTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
        } else if (!str.equals((String) imageView.getTag(R.id.n1z))) {
            imageView.setImageDrawable(null);
        }
        SnsMethodCalculate.markEndTimeMs("checkResetCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
    }
}
