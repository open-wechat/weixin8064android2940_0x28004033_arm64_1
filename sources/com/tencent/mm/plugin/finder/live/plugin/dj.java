package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class dj extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(rk rkVar) {
        super(2);
        this.f106389d = rkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ViewGroup view = (ViewGroup) obj;
        z52.h gift = (z52.h) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(gift, "gift");
        String str = rk.C1;
        k82.e1.h((k82.e1) ((oh5.n) this.f106389d.f108130r1).getValue(), view, gift, true, false, 8, null);
        return oh5.f0.f319900a;
    }
}
