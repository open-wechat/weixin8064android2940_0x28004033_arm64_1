package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes5.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f65735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65736e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(di5.p pVar, int i16) {
        super(1);
        this.f65735d = pVar;
        this.f65736e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l5 templateData = (l5) obj;
        kotlin.jvm.internal.o.g(templateData, "templateData");
        this.f65735d.invoke(Integer.valueOf(this.f65736e), templateData);
        return oh5.f0.f319900a;
    }
}
