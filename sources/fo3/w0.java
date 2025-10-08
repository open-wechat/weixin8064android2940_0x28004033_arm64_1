package fo3;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScanInfoMaskView f232496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ScanInfoMaskView scanInfoMaskView) {
        super(0);
        this.f232496d = scanInfoMaskView;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ScanInfoMaskView.f150367z;
        ScanInfoMaskView scanInfoMaskView = this.f232496d;
        Animation animation = scanInfoMaskView.f150376o;
        if (animation != null) {
            animation.cancel();
        }
        View view = scanInfoMaskView.f150371g;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingIcon");
            throw null;
        }
        view.clearAnimation();
        if (scanInfoMaskView.f150376o == null) {
            scanInfoMaskView.f150376o = AnimationUtils.loadAnimation(scanInfoMaskView.getContext(), R.anim.s);
            float dimensionPixelSize = scanInfoMaskView.getResources().getDimensionPixelSize(R.dimen.db) / 2.0f;
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, dimensionPixelSize, dimensionPixelSize);
            scanInfoMaskView.f150376o = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setRepeatMode(-1);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setDuration(1000L);
        }
        View view2 = scanInfoMaskView.f150371g;
        if (view2 != null) {
            view2.startAnimation(scanInfoMaskView.f150376o);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("loadingIcon");
        throw null;
    }
}
