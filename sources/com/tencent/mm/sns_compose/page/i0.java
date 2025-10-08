package com.tencent.mm.sns_compose.page;

import android.content.res.Resources;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ iu4.s f183009d;

    /* renamed from: e */
    public final /* synthetic */ LifecycleScope f183010e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f183011f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f183012g;

    /* renamed from: h */
    public final /* synthetic */ int f183013h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(iu4.s sVar, LifecycleScope lifecycleScope, di5.a aVar, di5.a aVar2, int i16) {
        super(2);
        this.f183009d = sVar;
        this.f183010e = lifecycleScope;
        this.f183011f = aVar;
        this.f183012g = aVar2;
        this.f183013h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        s0.k(this.f183009d, this.f183010e, this.f183011f, this.f183012g, (j1.o) obj, this.f183013h | 1);
        return oh5.f0.f319900a;
    }
}
