package ph1;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f327235d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context) {
        super(0);
        this.f327235d = context;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f327235d, R.anim.f34791fw);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        return animationLoadAnimation;
    }
}
