package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;

/* loaded from: classes10.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        super(0);
        this.f376407d = subscribeMsgRequestProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f376407d.getIntent().getIntExtra("key_scene", -1));
    }
}
