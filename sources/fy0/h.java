package fy0;

import android.animation.ValueAnimator;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ j f234037d;

    public h(j jVar) {
        this.f234037d = jVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        j jVar = this.f234037d;
        jVar.h(currentPlayTime);
        if (((ArrayList) jVar.f234044g).size() != 0 || currentPlayTime < jVar.f234048k) {
            jVar.f234041d.a(jVar.f234042e);
        } else {
            jVar.g();
        }
    }
}
