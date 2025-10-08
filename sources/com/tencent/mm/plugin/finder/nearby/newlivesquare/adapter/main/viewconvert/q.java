package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f114945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f114946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, int i16) {
        super(1);
        this.f114945d = tVar;
        this.f114946e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ViewGroup.LayoutParams layoutParams = it.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f114945d.f114994e;
        }
        ViewGroup.LayoutParams layoutParams2 = it.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = this.f114946e;
        }
        return oh5.f0.f319900a;
    }
}
