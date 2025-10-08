package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f65992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f65993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(kotlinx.coroutines.x0 x0Var, c1 c1Var) {
        super(2);
        this.f65992d = x0Var;
        this.f65993e = c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        l5 data = (l5) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        kotlinx.coroutines.l.d(this.f65992d, null, null, new l3(iIntValue, this.f65993e, data, null), 3, null);
        return oh5.f0.f319900a;
    }
}
