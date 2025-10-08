package ea;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f219919d;

    /* renamed from: e */
    public final /* synthetic */ int f219920e;

    /* renamed from: f */
    public final /* synthetic */ int f219921f;

    /* renamed from: g */
    public final /* synthetic */ int f219922g;

    /* renamed from: h */
    public final /* synthetic */ h f219923h;

    public f(h hVar, int i16, int i17, int i18, int i19) {
        this.f219923h = hVar;
        this.f219919d = i16;
        this.f219920e = i17;
        this.f219921f = i18;
        this.f219922g = i19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        TimeInterpolator timeInterpolator = m9.a.f303588a;
        int i16 = this.f219920e;
        int iRound = this.f219919d + Math.round((i16 - r1) * animatedFraction);
        int i17 = this.f219922g;
        int iRound2 = this.f219921f + Math.round(animatedFraction * (i17 - r2));
        h hVar = this.f219923h;
        if (iRound == hVar.f219931i && iRound2 == hVar.f219932m) {
            return;
        }
        hVar.f219931i = iRound;
        hVar.f219932m = iRound2;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(hVar);
    }
}
