package com.tencent.mm.plugin.appbrand.jsapi.share;

/* loaded from: classes6.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f78439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var) {
        super(1);
        this.f78439d = a2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        p2 shareResult = (p2) obj;
        kotlin.jvm.internal.o.g(shareResult, "shareResult");
        this.f78439d.finishProcess(new ShareToConversationResult(shareResult.f78317d));
        return oh5.f0.f319900a;
    }
}
