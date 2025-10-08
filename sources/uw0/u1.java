package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;

/* loaded from: classes10.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        super(0);
        this.f376391d = subscribeMsgRequestProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f376391d.getIntent().getStringExtra("key_extra_info");
        return stringExtra == null ? "" : stringExtra;
    }
}
