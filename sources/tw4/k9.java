package tw4;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.ui.base.TalkRoomPopupNavV2;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class k9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f367712d;

    /* renamed from: e */
    public final /* synthetic */ TalkRoomPopupNavV2 f367713e;

    public k9(int i16, int i17, TalkRoomPopupNavV2 talkRoomPopupNavV2, float f16, float f17) {
        this.f367712d = i16;
        this.f367713e = talkRoomPopupNavV2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        float f16 = this.f367712d + ((0 - r0) * animatedFraction);
        TalkRoomPopupNavV2 talkRoomPopupNavV2 = this.f367713e;
        ViewGroup.LayoutParams layoutParams = talkRoomPopupNavV2.f186094g.getLayoutParams();
        layoutParams.height = (int) f16;
        talkRoomPopupNavV2.f186094g.setLayoutParams(layoutParams);
        float f17 = 270.0f + ((-180.0f) * animatedFraction);
        WeImageView weImageView = talkRoomPopupNavV2.f186104t;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(f17);
    }
}
