package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes9.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r8 f112691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(r8 r8Var) {
        super(1);
        this.f112691d = r8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vi0.i key = (vi0.i) obj;
        kotlin.jvm.internal.o.g(key, "key");
        return Integer.valueOf(qb2.d.f334249a.d(this.f112691d.f113015c.getSuit(), key.f382003a, true));
    }
}
