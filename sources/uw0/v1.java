package uw0;

import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;

/* loaded from: classes10.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestProxyUI f376395d;

    public v1(SubscribeMsgRequestProxyUI subscribeMsgRequestProxyUI) {
        this.f376395d = subscribeMsgRequestProxyUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = SubscribeMsgRequestProxyUI.f67752v;
        this.f376395d.finish();
    }
}
