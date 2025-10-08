package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.DialogInterface;
import wq4.gc6;

/* loaded from: classes10.dex */
public class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gc6 f147366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147367e;

    public h1(MobileRemittanceUI mobileRemittanceUI, gc6 gc6Var) {
        this.f147367e = mobileRemittanceUI;
        this.f147366d = gc6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f147366d.f399801f == 1) {
            this.f147367e.finish();
        }
    }
}
