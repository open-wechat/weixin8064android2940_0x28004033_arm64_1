package com.tencent.mm.plugin.scanner.model;

import android.content.Context;

/* loaded from: classes3.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f149790d;

    /* renamed from: e */
    public final /* synthetic */ boolean f149791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, boolean z16) {
        super(1);
        this.f149790d = context;
        this.f149791e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lz.f request = (lz.f) obj;
        kotlin.jvm.internal.o.g(request, "$this$request");
        com.tencent.mm.plugin.expansions.w wVar = (com.tencent.mm.plugin.expansions.w) request;
        wVar.f94232a = new x0(this.f149790d, this.f149791e);
        wVar.getClass();
        return oh5.f0.f319900a;
    }
}
