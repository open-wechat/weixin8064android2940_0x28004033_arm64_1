package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import wq4.l90;

/* loaded from: classes7.dex */
public class n1 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f147388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147389b;

    public n1(MobileRemittanceUI mobileRemittanceUI, o3 o3Var) {
        this.f147389b = mobileRemittanceUI;
        this.f147388a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        MobileRemittanceUI mobileRemittanceUI = this.f147389b;
        l90 l90Var = (l90) ((ArrayList) mobileRemittanceUI.f147312o).get(mobileRemittanceUI.T);
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "DelayOption View click confirm! (code:%s option:%s)", Integer.valueOf(l90Var.f403859e), l90Var.f403858d);
        mobileRemittanceUI.U = mobileRemittanceUI.T;
        mobileRemittanceUI.S = l90Var.f403859e;
        mobileRemittanceUI.N.setText(l90Var.f403858d);
        this.f147388a.z();
    }
}
