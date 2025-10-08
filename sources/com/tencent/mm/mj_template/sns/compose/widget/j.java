package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f65893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f65894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q qVar, boolean z16) {
        super(1);
        this.f65893d = qVar;
        this.f65894e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float f16 = ((i3.h) obj).f266497d;
        di5.l lVar = this.f65893d.f66083h;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.f65894e));
        }
        return oh5.f0.f319900a;
    }
}
