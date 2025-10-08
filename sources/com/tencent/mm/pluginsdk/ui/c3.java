package com.tencent.mm.pluginsdk.ui;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpeechInputLayout f179624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(SpeechInputLayout speechInputLayout) {
        super(0);
        this.f179624d = speechInputLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SpeechInputLayout speechInputLayout = this.f179624d;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(speechInputLayout.f179539i, PropertyValuesHolder.ofFloat("scaleX", 0.5f, 1.1f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.5f, 1.1f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(300L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.addListener(new b3(speechInputLayout));
        return objectAnimatorOfPropertyValuesHolder;
    }
}
