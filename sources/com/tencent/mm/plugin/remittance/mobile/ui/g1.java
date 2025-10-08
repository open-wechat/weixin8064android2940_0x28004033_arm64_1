package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toast f147362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f147363e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147364f;

    public g1(MobileRemittanceUI mobileRemittanceUI, Toast toast, com.tencent.mm.modelbase.n1 n1Var) {
        this.f147364f = mobileRemittanceUI;
        this.f147362d = toast;
        this.f147363e = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f147362d.cancel();
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "mobile_remit_verify_name_success dialog dismiss", null);
        if (((zk3.b) this.f147363e).f445907u == 2) {
            int i16 = MobileRemittanceUI.f147303l1;
            MobileRemittanceUI mobileRemittanceUI = this.f147364f;
            mobileRemittanceUI.O6(true, true);
            mobileRemittanceUI.P6(2, "");
        }
    }
}
