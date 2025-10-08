package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes3.dex */
public final class en extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gn f111708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(gn gnVar) {
        super(0);
        this.f111708d = gnVar;
    }

    @Override // di5.a
    public Object invoke() {
        gn gnVar = this.f111708d;
        tb2.e eVar = gnVar.f111904d;
        n92.c cVar = gnVar.f111906f.F;
        Context context = gnVar.f111905e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ba2.v(eVar, cVar, context, gnVar.f111912o);
    }
}
