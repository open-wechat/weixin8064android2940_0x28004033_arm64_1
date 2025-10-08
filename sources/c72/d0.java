package c72;

import wq4.qe0;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var) {
        super(1);
        this.f20029d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qe0 restoreData = (qe0) obj;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        h0 h0Var = this.f20029d;
        com.tencent.mm.sdk.platformtools.m2.e(h0Var.f20064b, "launchStickerOperationContainer operation cancel", null);
        h0Var.f20063a.b4("operation cancel");
        h0Var.a();
        return oh5.f0.f319900a;
    }
}
