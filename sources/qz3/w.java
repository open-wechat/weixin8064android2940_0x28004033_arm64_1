package qz3;

import android.view.View;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f341252a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static TranslateAnimation f341253b;

    /* renamed from: c, reason: collision with root package name */
    public static TranslateAnimation f341254c;

    /* renamed from: d, reason: collision with root package name */
    public static PopupWindow f341255d;

    /* renamed from: e, reason: collision with root package name */
    public static int f341256e;

    /* renamed from: f, reason: collision with root package name */
    public static int f341257f;

    public final void a(LinearLayout linearLayout, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        View viewFindViewById = linearLayout.findViewById(R.id.f39606qc);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        WeImageView weImageView = (WeImageView) viewFindViewById;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.5f, 1.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.5f, 1.0f, 1.5f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(100L);
        scaleAnimation.setRepeatCount(0);
        scaleAnimation.setFillAfter(true);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setRepeatCount(0);
        scaleAnimation2.setFillAfter(true);
        weImageView.clearAnimation();
        weImageView.startAnimation(scaleAnimation);
        scaleAnimation.setAnimationListener(new o(weImageView, scaleAnimation2));
        scaleAnimation2.setAnimationListener(new p(linearLayout, snsInfo));
        SnsMethodCalculate.markEndTimeMs("doWhileSendLiked", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
    }
}
