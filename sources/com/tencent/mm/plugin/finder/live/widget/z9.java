package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class z9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ fa f113778d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(fa faVar) {
        super(2);
        this.f113778d = faVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        fa faVar = this.f113778d;
        if (iIntValue == 63) {
            fa.a(faVar);
            sh0.f.a(faVar.b(), iIntValue2, false, false, 4, null);
        } else {
            faVar.b().f(iIntValue, iIntValue2);
        }
        return oh5.f0.f319900a;
    }
}
