package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class jp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp f98129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98130f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(sf2.r1 r1Var, pp ppVar, int i16, c75.s0 s0Var) {
        super(0);
        this.f98128d = r1Var;
        this.f98129e = ppVar;
        this.f98130f = i16;
        this.f98131g = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ((to2.w0) d05.u.f207372a.e(dz0.w6.class).a(to2.w0.class)).B3(this.f98128d.getItemId());
        this.f98129e.f98582g.g().f100718k.onItemRangeChanged(this.f98130f, 1);
        Context context = this.f98131g.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            we2.u0.f391426a.c(activity);
        }
        return oh5.f0.f319900a;
    }
}
