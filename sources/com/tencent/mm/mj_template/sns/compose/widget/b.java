package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f65744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f65745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f65746f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(float f16, q qVar, int i16) {
        super(2);
        this.f65744d = f16;
        this.f65745e = qVar;
        this.f65746f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f65746f | 1;
        p.a(this.f65744d, this.f65745e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
