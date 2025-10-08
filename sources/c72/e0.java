package c72;

import wq4.qe0;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var) {
        super(2);
        this.f20043d = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qe0 restoreData = (qe0) obj2;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        h0 h0Var = this.f20043d;
        com.tencent.mm.sdk.platformtools.m2.e(h0Var.f20064b, "launchStickerOperationContainer onError: " + ((Exception) obj) + ",restoreData:" + restoreData.hashCode(), null);
        h0Var.f20063a.b4("operation error");
        h0Var.a();
        return oh5.f0.f319900a;
    }
}
