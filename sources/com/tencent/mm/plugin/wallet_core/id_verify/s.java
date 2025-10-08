package com.tencent.mm.plugin.wallet_core.id_verify;

import android.os.Bundle;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.s75;

/* loaded from: classes10.dex */
public class s implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f169468a;

    public s(u uVar) {
        this.f169468a = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        u uVar = this.f169468a;
        if (!uVar.f390010a.isFinishing()) {
            MMActivity mMActivity = uVar.f390010a;
            if (!mMActivity.isDestroyed()) {
                ((WalletBaseUI) mMActivity).hideProgress();
                if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                    s75 s75Var = (s75) fVar.f66523d;
                    if (s75Var.f409666d == 0) {
                        uVar.f169480d.o(mMActivity, 0, new Bundle());
                    } else {
                        com.tencent.mm.wallet_core.ui.r1.O(mMActivity, s75Var.f409667e);
                    }
                    return Boolean.TRUE;
                }
                com.tencent.mm.wallet_core.ui.r1.M(mMActivity, fVar.f66522c);
            }
        }
        return null;
    }
}
