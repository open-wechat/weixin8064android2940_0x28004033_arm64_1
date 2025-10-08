package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes5.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f66241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(di5.p pVar, int i16) {
        super(1);
        this.f66241d = pVar;
        this.f66242e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l5 templateData = (l5) obj;
        kotlin.jvm.internal.o.g(templateData, "templateData");
        this.f66241d.invoke(Integer.valueOf(this.f66242e), templateData);
        return oh5.f0.f319900a;
    }
}
