package c72;

import wq4.qe0;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h0 h0Var) {
        super(2);
        this.f20205d = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qe0 restoreData = (qe0) obj2;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        h0 h0Var = this.f20205d;
        com.tencent.mm.sdk.platformtools.m2.e(h0Var.f20064b, "onError: " + ((Exception) obj) + ",restoreData:" + restoreData.hashCode(), null);
        x xVar = h0Var.f20063a;
        xVar.i4("finishErrorCallback", restoreData);
        xVar.a4("sticker error");
        h0Var.a();
        return oh5.f0.f319900a;
    }
}
