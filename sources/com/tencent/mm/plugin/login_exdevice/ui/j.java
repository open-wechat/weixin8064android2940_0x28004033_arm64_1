package com.tencent.mm.plugin.login_exdevice.ui;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.network.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.lk;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f136333d;

    /* renamed from: e */
    public final /* synthetic */ LoginAsExDeviceUI f136334e;

    public j(LoginAsExDeviceUI loginAsExDeviceUI, String str) {
        this.f136334e = loginAsExDeviceUI;
        this.f136333d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Bitmap bitmapK = x.K(n.b(this.f136333d, 10000, 20000));
            if (bitmapK != null) {
                x3.h(new i(this, x.o0(bitmapK, true, lk.e(this.f136334e.getContext(), R.dimen.cn))));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.LoginAsExDeviceUI", "download avatar failed", null);
            m2.n("MicroMsg.LoginAsExDeviceUI", e16, "", new Object[0]);
        }
    }
}
