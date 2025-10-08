package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f66178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(androidx.paging.compose.e eVar) {
        super(1);
        this.f66178d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        l5 l5Var = (l5) this.f66178d.b(iIntValue);
        return (l5Var == null || (str = l5Var.f65955a) == null) ? Integer.valueOf(iIntValue) : str;
    }
}
