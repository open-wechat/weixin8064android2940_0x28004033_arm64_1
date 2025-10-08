package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ao f113821d;

    /* renamed from: e */
    public final /* synthetic */ Context f113822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn(ao aoVar, Context context) {
        super(0);
        this.f113821d = aoVar;
        this.f113822e = context;
    }

    @Override // di5.a
    public Object invoke() {
        ao aoVar = this.f113821d;
        return new xn(this.f113822e, aoVar, aoVar.Q, aoVar.N, aoVar.P, new yn(aoVar));
    }
}
