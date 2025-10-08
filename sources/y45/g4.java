package y45;

import android.view.animation.Animation;
import com.tencent.mm.ui.widget.WeSwitch;

/* loaded from: classes3.dex */
public class g4 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ h4 f429837a;

    public g4(h4 h4Var, WeSwitch weSwitch) {
        this.f429837a = h4Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        h4 h4Var = this.f429837a;
        WeSwitch weSwitch = h4Var.f429849g;
        boolean z16 = weSwitch.f198119x;
        int i16 = h4Var.f429846d;
        if (z16 != (i16 == 1)) {
            weSwitch.f198119x = i16 == 1;
            weSwitch.post(new f4(this));
        }
        h4Var.f429849g.f198110o = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
