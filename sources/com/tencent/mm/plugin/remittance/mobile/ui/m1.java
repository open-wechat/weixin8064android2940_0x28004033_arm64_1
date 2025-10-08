package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes7.dex */
public class m1 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f147384a;

    public m1(MobileRemittanceUI mobileRemittanceUI, o3 o3Var) {
        this.f147384a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "DelayOption View click cancel!", null);
        this.f147384a.z();
    }
}
