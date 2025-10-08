package com.tencent.mm.ui.tools;

import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class d5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f197079a;

    /* renamed from: b, reason: collision with root package name */
    public long f197080b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f197081c;

    public d5(WeakReference weakReference) {
        this.f197079a = weakReference;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        MMGestureGallery mMGestureGallery;
        removeMessages(message.what);
        WeakReference weakReference = this.f197079a;
        if (weakReference == null || (mMGestureGallery = (MMGestureGallery) weakReference.get()) == null) {
            return;
        }
        int i16 = message.what;
        com.tencent.mm.sdk.platformtools.q3 q3Var = mMGestureGallery.L;
        if (i16 == 0) {
            if ((mMGestureGallery.B == 1 || this.f197081c) && mMGestureGallery.M != null) {
                q3Var.post(new b5(this, mMGestureGallery));
            }
            mMGestureGallery.B = 0;
            return;
        }
        if (i16 != 1) {
            removeMessages(2);
            if (mMGestureGallery.N != null) {
                q3Var.post(new c5(this, mMGestureGallery));
                return;
            }
            return;
        }
        h4 h4Var = mMGestureGallery.K;
        if (h4Var == null || h4Var.f197148a) {
            mMGestureGallery.f196837h.removeMessages(1);
        } else {
            h4Var.a();
            sendEmptyMessageDelayed(message.what, this.f197080b);
        }
    }
}
