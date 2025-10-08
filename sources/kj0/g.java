package kj0;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import kotlin.jvm.internal.o;
import mj0.n;

/* loaded from: classes2.dex */
public final class g implements oj0.d {

    /* renamed from: a, reason: collision with root package name */
    public final Animation f290509a;

    /* renamed from: b, reason: collision with root package name */
    public final n f290510b;

    public g(Animation animation, n nVar, int i16, kotlin.jvm.internal.i iVar) {
        animation = (i16 & 1) != 0 ? new AlphaAnimation(0.0f, 1.0f) : animation;
        nVar = (i16 & 2) != 0 ? null : nVar;
        o.g(animation, "animation");
        this.f290509a = animation;
        this.f290510b = nVar;
    }
}
