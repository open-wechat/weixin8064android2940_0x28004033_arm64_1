package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import wq4.l75;

/* loaded from: classes10.dex */
public class l2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public int f169393d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169394e;

    public l2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169394e = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        Boolean bool = (Boolean) obj;
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169394e;
        wcPayRealnameVerifyIdInputUI.hideTenpayKB();
        if (bool == null || !bool.booleanValue()) {
            com.tencent.mm.ui.widget.picker.b0 b0Var = wcPayRealnameVerifyIdInputUI.f169275u;
            if (b0Var != null) {
                b0Var.d();
                return;
            }
            return;
        }
        List list = wcPayRealnameVerifyIdInputUI.G;
        if (((ArrayList) list).size() <= 0) {
            return;
        }
        String[] strArr = new String[((ArrayList) list).size()];
        wcPayRealnameVerifyIdInputUI.getResources().getIntArray(R.array.f34882an);
        for (int i16 = 0; i16 < ((ArrayList) list).size(); i16++) {
            strArr[i16] = ((l75) ((ArrayList) list).get(i16)).f403820d.f413186e;
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var2 = new com.tencent.mm.ui.widget.picker.b0(wcPayRealnameVerifyIdInputUI.getContext(), strArr);
        wcPayRealnameVerifyIdInputUI.f169275u = b0Var2;
        b0Var2.f198850t = new k2(this);
        b0Var2.i(this.f169393d);
        wcPayRealnameVerifyIdInputUI.f169275u.l();
    }
}
