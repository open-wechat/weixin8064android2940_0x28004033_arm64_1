package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class qb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xb f107969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(ViewGroup viewGroup, xb xbVar) {
        super(0);
        this.f107968d = viewGroup;
        this.f107969e = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f107968d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new o62.d(context, 0, this.f107969e);
    }
}
