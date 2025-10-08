package com.tencent.mm.plugin.offline;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import rf4.z0;

/* loaded from: classes10.dex */
public class h extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ i f143670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f143670c = iVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.d(new if4.b((z0) objArr[0]), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof jf4.e0;
        MMActivity mMActivity = this.f390010a;
        if (z16) {
            if (((WalletBaseUI) mMActivity).getInput() == null || ((WalletBaseUI) mMActivity).getInput().getInt("key_bind_scene", -1) != 5 || pd3.l.k()) {
                return false;
            }
            i.H(this.f143670c, mMActivity);
            return true;
        }
        if (!(n1Var instanceof nd3.k)) {
            return false;
        }
        Bundle input = ((WalletBaseUI) mMActivity).getInput();
        input.putBoolean("intent_bind_end", true);
        com.tencent.mm.wallet_core.a.d(mMActivity, input);
        pd3.l.v(mMActivity);
        return true;
    }
}
