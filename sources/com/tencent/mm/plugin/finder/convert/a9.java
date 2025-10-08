package com.tencent.mm.plugin.finder.convert;

import android.animation.AnimatorSet;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f97357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f97358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f97359f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(boolean z16, od odVar, View view) {
        super(1);
        this.f97357d = z16;
        this.f97358e = odVar;
        this.f97359f = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AnimatorSet animatorSet = (AnimatorSet) obj;
        if (animatorSet != null) {
            od odVar = this.f97358e;
            if (this.f97357d) {
                View videoMask = this.f97359f;
                kotlin.jvm.internal.o.f(videoMask, "$videoMask");
                w7 w7Var = od.N;
                AnimatorSet animatorSetP = odVar.P(videoMask, 200L, 200L, 0L, 800L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.addListener(new z8(odVar, odVar));
                animatorSet2.playTogether(animatorSet, animatorSetP);
                animatorSet2.start();
                odVar.f98492q = animatorSet2;
            } else {
                if (((Boolean) a20.f118939a.t0().p()).booleanValue()) {
                    AnimatorSet animatorSet3 = odVar.f98493r;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                    }
                    odVar.f98493r = animatorSet;
                    animatorSet.addListener(new y8(odVar, odVar));
                }
                animatorSet.start();
            }
        }
        return oh5.f0.f319900a;
    }
}
