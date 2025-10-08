package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f65899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(c1 c1Var, int i16) {
        super(2);
        this.f65899d = c1Var;
        this.f65900e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f65900e | 1;
        p4.a(this.f65899d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
