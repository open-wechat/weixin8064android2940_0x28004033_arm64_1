package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class df extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f111570d;

    /* renamed from: e */
    public final /* synthetic */ jf f111571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(int i16, jf jfVar) {
        super(1);
        this.f111570d = i16;
        this.f111571e = jfVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l wecoinClickCallBack;
        ((Boolean) obj).booleanValue();
        StringBuilder sb6 = new StringBuilder("showWecoinInfo charge ok:");
        sb6.append(this.f111570d);
        sb6.append(", ");
        jf jfVar = this.f111571e;
        sb6.append(jfVar.f112187m);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", sb6.toString(), null);
        if (jfVar.f112187m == null && (wecoinClickCallBack = jfVar.getWecoinClickCallBack()) != null) {
            wecoinClickCallBack.invoke(jfVar.f112198x);
        }
        return oh5.f0.f319900a;
    }
}
