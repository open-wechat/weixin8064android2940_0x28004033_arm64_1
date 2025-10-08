package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes3.dex */
public final class mf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qf f101504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f101505e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f101506f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(qf qfVar, boolean z16, String str) {
        super(0);
        this.f101504d = qfVar;
        this.f101505e = z16;
        this.f101506f = str;
    }

    @Override // di5.a
    public Object invoke() {
        qf qfVar = this.f101504d;
        jf jfVar = qfVar.f102969j;
        boolean z16 = this.f101505e;
        jfVar.e(z16, this.f101506f);
        di5.l lVar = qfVar.f102983x;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
        return oh5.f0.f319900a;
    }
}
