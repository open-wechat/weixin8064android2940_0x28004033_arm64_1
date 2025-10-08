package com.tencent.mm.sns_compose.page;

import android.content.res.Resources;
import wq4.q84;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ q84 f183056d;

    /* renamed from: e */
    public final /* synthetic */ boolean f183057e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f183058f;

    /* renamed from: g */
    public final /* synthetic */ int f183059g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q84 q84Var, boolean z16, di5.a aVar, int i16) {
        super(2);
        this.f183056d = q84Var;
        this.f183057e = z16;
        this.f183058f = aVar;
        this.f183059g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f183059g | 1;
        boolean z16 = this.f183057e;
        di5.a aVar = this.f183058f;
        s0.e(this.f183056d, z16, aVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
