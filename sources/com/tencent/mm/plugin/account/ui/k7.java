package com.tencent.mm.plugin.account.ui;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class k7 extends WindowInsetsAnimation.Callback {

    /* renamed from: a, reason: collision with root package name */
    public int f69656a;

    /* renamed from: b, reason: collision with root package name */
    public int f69657b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f69658c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f69659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(View view, di5.a aVar) {
        super(1);
        this.f69658c = view;
        this.f69659d = aVar;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public void onEnd(WindowInsetsAnimation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onEnd(animation);
        di5.a aVar = this.f69659d;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public void onPrepare(WindowInsetsAnimation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onPrepare(animation);
        int[] iArr = new int[2];
        this.f69658c.getLocationInWindow(iArr);
        this.f69656a = iArr[1];
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public WindowInsets onProgress(WindowInsets insets, List runningAnimations) {
        Object next;
        kotlin.jvm.internal.o.g(insets, "insets");
        kotlin.jvm.internal.o.g(runningAnimations, "runningAnimations");
        if (this.f69656a == this.f69657b) {
            return insets;
        }
        Iterator it = runningAnimations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((WindowInsetsAnimation) next).getTypeMask() == WindowInsets.Type.ime()) {
                break;
            }
        }
        WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) next;
        int i16 = this.f69656a - this.f69657b;
        float interpolatedFraction = windowInsetsAnimation != null ? windowInsetsAnimation.getInterpolatedFraction() : 0.0f;
        TimeInterpolator timeInterpolator = m9.a.f303588a;
        this.f69658c.setTranslationY(i16 + Math.round(interpolatedFraction * (0 - i16)));
        return insets;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation animation, WindowInsetsAnimation.Bounds bounds) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(bounds, "bounds");
        int[] iArr = new int[2];
        this.f69658c.getLocationInWindow(iArr);
        this.f69657b = iArr[1];
        this.f69658c.setTranslationY(this.f69656a - r3);
        return bounds;
    }
}
