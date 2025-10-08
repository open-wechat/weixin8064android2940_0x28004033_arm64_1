package com.tencent.mm.plugin.wallet_core.id_verify;

import java.util.ArrayList;
import wq4.l75;

/* loaded from: classes10.dex */
public class k2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ l2 f169386a;

    public k2(l2 l2Var) {
        this.f169386a = l2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        l2 l2Var = this.f169386a;
        l2Var.f169394e.f169275u.d();
        if (z16) {
            WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = l2Var.f169394e;
            if (wcPayRealnameVerifyIdInputUI.f169275u.b() < ((ArrayList) wcPayRealnameVerifyIdInputUI.G).size()) {
                wcPayRealnameVerifyIdInputUI.B.f169442f.setValue((l75) ((ArrayList) wcPayRealnameVerifyIdInputUI.G).get(wcPayRealnameVerifyIdInputUI.f169275u.b()));
                l2Var.f169393d = wcPayRealnameVerifyIdInputUI.f169275u.b();
            }
        }
    }
}
