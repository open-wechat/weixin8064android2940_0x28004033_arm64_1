package com.tencent.mm.sns_compose.page;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f183043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f183044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f183045f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f183046g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, boolean z16, di5.a aVar, int i16) {
        super(2);
        this.f183043d = str;
        this.f183044e = z16;
        this.f183045f = aVar;
        this.f183046g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Number) obj2).intValue();
        int i16 = this.f183046g | 1;
        boolean z16 = this.f183044e;
        di5.a aVar = this.f183045f;
        s0.d(this.f183043d, z16, aVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
