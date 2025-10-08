package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;

/* loaded from: classes10.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        super(0);
        this.f376400d = subscribeMsgRequestProxyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f376400d.getIntent().getBooleanExtra("key_need_result", false));
    }
}
