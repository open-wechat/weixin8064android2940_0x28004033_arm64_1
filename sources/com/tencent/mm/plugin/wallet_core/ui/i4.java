package com.tencent.mm.plugin.wallet_core.ui;

import java.util.Vector;

/* loaded from: classes10.dex */
public class i4 extends rf4.o0 {
    public i4(j4 j4Var) {
    }

    @Override // rf4.o0
    public String a(Vector vector, int i16) {
        if (vector == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletFavorDialog", "func[getComposedKey] keyList null", null);
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < vector.size(); i17++) {
            rf4.m0 m0Var = ((rf4.n0) vector.get(i17)).f345076b;
            if (i17 == i16 || m0Var == rf4.m0.CHECKED) {
                sb6.append(((String) ((rf4.n0) vector.get(i17)).f345075a) + "-");
            }
        }
        if (sb6.length() == 0) {
            return "0";
        }
        if (sb6.length() > 1) {
            sb6.deleteCharAt(sb6.length() - 1);
        }
        return sb6.toString();
    }
}
