package tw4;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.ui.base.TalkRoomPopupNavV2;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class j9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f367700d;

    /* renamed from: e */
    public final /* synthetic */ TalkRoomPopupNavV2 f367701e;

    public j9(int i16, TalkRoomPopupNavV2 talkRoomPopupNavV2, float f16, float f17) {
        this.f367700d = i16;
        this.f367701e = talkRoomPopupNavV2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        TalkRoomPopupNavV2 talkRoomPopupNavV2 = this.f367701e;
        ViewGroup.LayoutParams layoutParams = talkRoomPopupNavV2.f186094g.getLayoutParams();
        layoutParams.height = (int) (this.f367700d * animatedFraction);
        talkRoomPopupNavV2.f186094g.setLayoutParams(layoutParams);
        float f16 = 90.0f + (180.0f * animatedFraction);
        WeImageView weImageView = talkRoomPopupNavV2.f186104t;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(f16);
    }
}
