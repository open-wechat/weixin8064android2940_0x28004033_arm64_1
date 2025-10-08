package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class fn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f106658d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(kn knVar) {
        super(0);
        this.f106658d = knVar;
    }

    @Override // di5.a
    public Object invoke() {
        kn knVar = this.f106658d;
        Iterator it = ((ConcurrentHashMap) knVar.B).entrySet().iterator();
        while (it.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it.next()).getValue()).cancel();
        }
        Iterator it5 = ((ConcurrentHashMap) knVar.C).entrySet().iterator();
        while (it5.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it5.next()).getValue()).cancel();
        }
        return oh5.f0.f319900a;
    }
}
