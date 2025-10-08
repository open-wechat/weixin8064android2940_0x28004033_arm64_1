package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemitWelcomeUI f147431d;

    public x0(MobileRemitWelcomeUI mobileRemitWelcomeUI) {
        this.f147431d = mobileRemitWelcomeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.mobileRemit.MobileRemitWelcomeUI", "click AlertDialog", null);
        this.f147431d.finish();
    }
}
