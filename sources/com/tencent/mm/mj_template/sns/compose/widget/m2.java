package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f65988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f65989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f65990f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f65991g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(String str, di5.a aVar, di5.a aVar2, int i16) {
        super(2);
        this.f65988d = str;
        this.f65989e = aVar;
        this.f65990f = aVar2;
        this.f65991g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f65991g | 1;
        di5.a aVar = this.f65989e;
        di5.a aVar2 = this.f65990f;
        n2.h(this.f65988d, aVar, aVar2, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
