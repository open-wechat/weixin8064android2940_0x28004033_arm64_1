package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes6.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f78249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var) {
        super(1);
        this.f78249d = h2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p2 shareResult = (p2) obj;
        kotlin.jvm.internal.o.g(shareResult, "shareResult");
        this.f78249d.finishProcess(new ShareToConversationResult(shareResult.f78317d));
        return oh5.f0.f319900a;
    }
}
