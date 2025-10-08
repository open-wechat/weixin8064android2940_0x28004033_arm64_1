package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;

/* loaded from: classes10.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376415d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        super(0);
        this.f376415d = subscribeMsgRequestProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f376415d.getIntent().getStringExtra("key_subscribe_url");
        return stringExtra == null ? "" : stringExtra;
    }
}
