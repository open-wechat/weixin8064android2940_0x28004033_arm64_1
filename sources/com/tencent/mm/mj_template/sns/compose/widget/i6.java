package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f65890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65891e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(di5.a aVar, int i16) {
        super(2);
        this.f65890d = aVar;
        this.f65891e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f65891e | 1;
        z6.f(this.f65890d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
