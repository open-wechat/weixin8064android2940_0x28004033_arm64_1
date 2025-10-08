package y45;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public class x1 extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public int f429961d = 0;

    /* renamed from: e, reason: collision with root package name */
    public float f429962e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public long f429963f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f429964g;

    public x1(MMSwitchBtn mMSwitchBtn, t1 t1Var) {
        this.f429964g = mMSwitchBtn;
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(new w1(this, mMSwitchBtn));
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        int i16 = this.f429961d;
        MMSwitchBtn mMSwitchBtn = this.f429964g;
        if (i16 == 0) {
            mMSwitchBtn.A.left = this.f429962e - (f16 * this.f429963f);
        } else {
            mMSwitchBtn.A.left = this.f429962e + (f16 * this.f429963f);
        }
        int i17 = MMSwitchBtn.Q;
        mMSwitchBtn.b(false);
        mMSwitchBtn.invalidate();
    }
}
