package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147390d;

    public o(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI) {
        this.f147390d = mobileRemitHistoryRecodUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = this.f147390d;
        if (mobileRemitHistoryRecodUI.f147255e.getScrollState() == 0 && !mobileRemitHistoryRecodUI.f147262o.f147415d && mobileRemitHistoryRecodUI.f147261n.y() + 1 == mobileRemitHistoryRecodUI.f147262o.getItemCount()) {
            m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "first screen refresh data!", null);
            m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "doFetchHistoryRecord() mLastId:%s", mobileRemitHistoryRecodUI.f147258h);
            mobileRemitHistoryRecodUI.doSceneProgress(new zk3.f(mobileRemitHistoryRecodUI.f147258h, mobileRemitHistoryRecodUI.f147257g), false);
        }
    }
}
