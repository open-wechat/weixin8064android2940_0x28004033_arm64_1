package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class zm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f109319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm f109320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(kn knVar, dm dmVar) {
        super(0);
        this.f109319d = knVar;
        this.f109320e = dmVar;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimator = (ValueAnimator) ((ConcurrentHashMap) this.f109319d.B).get(this.f109320e.f106399a);
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        return oh5.f0.f319900a;
    }
}
