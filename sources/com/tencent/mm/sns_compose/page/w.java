package com.tencent.mm.sns_compose.page;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.q f183117d;

    /* renamed from: e */
    public final /* synthetic */ int f183118e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.q qVar, int i16) {
        super(2);
        this.f183117d = qVar;
        this.f183118e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f183118e | 1;
        s0.g(this.f183117d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
