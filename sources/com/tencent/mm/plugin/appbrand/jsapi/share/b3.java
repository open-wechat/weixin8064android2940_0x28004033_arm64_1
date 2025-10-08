package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes6.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f78210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c3 c3Var) {
        super(1);
        this.f78210d = c3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p2 shareResult = (p2) obj;
        kotlin.jvm.internal.o.g(shareResult, "shareResult");
        this.f78210d.finishProcess(new ShareToConversationResult(shareResult.f78317d));
        return oh5.f0.f319900a;
    }
}
