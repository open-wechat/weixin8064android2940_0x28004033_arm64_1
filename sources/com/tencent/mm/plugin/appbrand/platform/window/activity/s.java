package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.database.ContentObserver;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class s extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f82561a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, Handler handler) {
        super(handler);
        this.f82561a = wVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        w wVar;
        super.onChange(z16);
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "hy: lock orientation settings changed! request now", null);
        synchronized (this) {
            try {
                w wVar2 = this.f82561a;
                if (wVar2.f82578g == null || wVar2.f82576e.get() == null) {
                    this.f82561a.f82574c = null;
                    return;
                }
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "hy: need change", null);
                w wVar3 = this.f82561a;
                nb1.m mVar = wVar3.f82578g;
                wVar3.getClass();
                nb1.m mVar2 = nb1.m.UNSPECIFIED;
                if (mVar != mVar2) {
                    mVar2 = nb1.m.LANDSCAPE_SENSOR;
                    if (!mVar.a(mVar2)) {
                        mVar2 = nb1.m.PORTRAIT;
                    } else if (w.f()) {
                        mVar2 = nb1.m.LANDSCAPE_LOCKED;
                    }
                }
                wVar.b(mVar2, null);
            } finally {
                this.f82561a.f82574c = null;
            }
        }
    }
}
