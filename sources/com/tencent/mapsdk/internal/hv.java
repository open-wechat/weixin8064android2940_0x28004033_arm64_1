package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.im;
import com.tencent.tencentmap.mapsdk.maps.model.Animation;
import com.tencent.tencentmap.mapsdk.maps.model.AnimationListener;

/* loaded from: classes11.dex */
public abstract class hv implements Animation {

    /* renamed from: a, reason: collision with root package name */
    public im f31299a = null;

    /* renamed from: b, reason: collision with root package name */
    protected a f31300b;

    public static class a implements im.a {

        /* renamed from: a, reason: collision with root package name */
        AnimationListener f31301a;

        public a(AnimationListener animationListener) {
            this.f31301a = animationListener;
        }

        @Override // com.tencent.mapsdk.internal.im.a
        public final void b() {
            if (this.f31301a != null) {
                ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.hv.a.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.f31301a.onAnimationEnd();
                    }
                });
            }
        }

        @Override // com.tencent.mapsdk.internal.im.a
        public final void a() {
            if (this.f31301a != null) {
                ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.hv.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.f31301a.onAnimationStart();
                    }
                });
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public AnimationListener getAnimationListener() {
        a aVar = this.f31300b;
        if (aVar != null) {
            return aVar.f31301a;
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public long getDuration() {
        im imVar = this.f31299a;
        if (imVar != null) {
            return imVar.a();
        }
        return 0L;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public Interpolator getInterpolator() {
        im imVar = this.f31299a;
        if (imVar != null) {
            return imVar.f31346f;
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Animation
    public void setAnimationListener(AnimationListener animationListener) {
        a aVar = new a(animationListener);
        this.f31300b = aVar;
        im imVar = this.f31299a;
        if (imVar != null) {
            imVar.a(aVar);
        }
    }
}
