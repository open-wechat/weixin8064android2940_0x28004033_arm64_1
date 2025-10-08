package y45;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.tencent.mm.ui.widget.WeSwitch;

/* loaded from: classes3.dex */
public class h4 extends Animation {

    /* renamed from: d, reason: collision with root package name */
    public int f429846d = 0;

    /* renamed from: e, reason: collision with root package name */
    public float f429847e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public long f429848f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeSwitch f429849g;

    public h4(WeSwitch weSwitch, d4 d4Var) {
        this.f429849g = weSwitch;
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(new g4(this, weSwitch));
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        int i16 = this.f429846d;
        WeSwitch weSwitch = this.f429849g;
        if (i16 == 0) {
            weSwitch.A.left = this.f429847e - (f16 * this.f429848f);
        } else {
            weSwitch.A.left = this.f429847e + (f16 * this.f429848f);
        }
        int i17 = WeSwitch.N;
        weSwitch.b(false);
        weSwitch.invalidate();
    }
}
