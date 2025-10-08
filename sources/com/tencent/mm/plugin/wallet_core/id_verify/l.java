package com.tencent.mm.plugin.wallet_core.id_verify;

import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class l extends w95.g {
    public l(a aVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        if (i16 != 0) {
            return null;
        }
        MMActivity mMActivity = this.f390010a;
        String string = mMActivity.getString(R.string.f49339kx2);
        String string2 = mMActivity.getString(R.string.f49337kx0);
        String string3 = mMActivity.getString(R.string.kx8, string, string2);
        com.tencent.mm.plugin.wallet_core.ui.b4 b4Var = new com.tencent.mm.plugin.wallet_core.ui.b4(mMActivity);
        SpannableString spannableString = new SpannableString(string3);
        spannableString.setSpan(b4Var, string3.length() - string2.length(), string3.length(), 33);
        return spannableString.subSequence(0, spannableString.length());
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
