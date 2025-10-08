package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f65923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(s2 s2Var, int i16) {
        super(2);
        this.f65923d = s2Var;
        this.f65924e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f65924e | 1;
        n2.g(this.f65923d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
