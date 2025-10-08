package s05;

import android.graphics.drawable.AnimationDrawable;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class a extends AnimationDrawable {

    /* renamed from: d */
    public int f351378d = 0;

    /* renamed from: e */
    public int f351379e;

    public a() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MMAnimationDrawable", "[init] %s %s", numValueOf, new c4());
    }

    public void a(int i16) {
        m2.j("MMAnimationDrawable", "setCustomDuration() called with: customDuration = [" + i16 + "]", null);
        this.f351378d = i16;
        unscheduleSelf(this);
        selectDrawable(this.f351379e);
        scheduleSelf(this, SystemClock.uptimeMillis() + i16);
    }

    @Override // android.graphics.drawable.AnimationDrawable, java.lang.Runnable
    public void run() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MMAnimationDrawable", "[stop] %s %s", numValueOf, new c4());
        int numberOfFrames = getNumberOfFrames();
        int i16 = this.f351379e + 1;
        this.f351379e = i16;
        if (i16 >= numberOfFrames) {
            this.f351379e = 0;
        }
        if (this.f351378d == 0) {
            super.run();
        } else {
            selectDrawable(this.f351379e);
            scheduleSelf(this, SystemClock.uptimeMillis() + this.f351378d);
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public void start() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MMAnimationDrawable", "[start] %s %s", numValueOf, new c4());
        super.start();
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public void stop() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j("MMAnimationDrawable", "[stop] %s %s", numValueOf, new c4());
        super.stop();
    }
}
