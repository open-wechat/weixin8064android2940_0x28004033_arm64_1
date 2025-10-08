package com.tencent.mm.plugin.remittance.mobile.ui;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class x1 implements d30.l0 {

    /* renamed from: a */
    public final /* synthetic */ MobileRemittanceUI f147432a;

    public x1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147432a = mobileRemittanceUI;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        x3.h(new w1(this, bitmap));
    }
}
