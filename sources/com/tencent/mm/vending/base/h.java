package com.tencent.mm.vending.base;

/* loaded from: classes15.dex */
public class h implements a0 {

    /* renamed from: a */
    public final /* synthetic */ Vending f199336a;

    public h(Vending vending) {
        this.f199336a = vending;
    }

    public void a(int i16, Object obj) {
        Vending vending = this.f199336a;
        d65.b.b("Vending", "%s synchronizing", vending);
        vending.mVendingDeferring.clear();
        vending.mLoader.a();
        vending.mSubscriberHandler.removeCallbacksAndMessages(null);
        if (i16 == 2) {
            obj = vending.prepareVendingDataAsynchronous();
        }
        if (i16 == 2 || i16 == 1) {
            vending.applyChangeSynchronized(obj);
        }
        vending.synchronizing(i16, obj);
        vending.mArray.clear();
    }
}
