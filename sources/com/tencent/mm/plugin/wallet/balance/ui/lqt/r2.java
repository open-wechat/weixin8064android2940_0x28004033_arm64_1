package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes9.dex */
public class r2 extends com.tencent.mm.wallet_core.ui.c0 {
    public r2(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) appCompatActivity;
        B3("lqt_save_btn", new um4.a(true, true, 300L, null, R.id.ivs, um4.d.f374400h.toString(), mMFragmentActivity, false, 0, 0));
        B3("lqt_fetch_btn", new um4.a(true, true, 300L, null, R.id.iv8, um4.d.f374401i.toString(), mMFragmentActivity, false, 0, 0));
    }
}
