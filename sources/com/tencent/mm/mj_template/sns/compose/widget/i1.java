package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f65883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(String str, int i16) {
        super(2);
        this.f65883d = str;
        this.f65884e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f65884e | 1;
        n2.c(this.f65883d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
