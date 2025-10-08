package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;

/* loaded from: classes6.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f180501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(t tVar, u uVar) {
        super(0);
        this.f180500d = tVar;
        this.f180501e = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f180500d;
        Context context = tVar.f180565a;
        u data = this.f180501e;
        kotlin.jvm.internal.o.f(data, "$data");
        tVar.b(context, data);
        return oh5.f0.f319900a;
    }
}
