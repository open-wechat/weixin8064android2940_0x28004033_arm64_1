package com.tencent.mm.plugin.wallet_core.ui;

import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

/* loaded from: classes10.dex */
public class v0 implements Comparator {

    /* renamed from: d */
    public final Collator f170628d = Collator.getInstance(Locale.getDefault());

    public v0(r0 r0Var) {
    }

    public final int a(xf4.n nVar, xf4.n nVar2) {
        String fullPY;
        if (com.tencent.mm.sdk.platformtools.x8.K0(nVar.f423095d)) {
            com.tencent.mm.sdk.platformtools.m2.e("WalletBankCardSelectUI", "should not go here", null);
            fullPY = WalletBankCardSelectUI.getFullPY(nVar.f423094c, "#", "_", true);
        } else {
            fullPY = nVar.f423095d.toUpperCase();
        }
        String upperCase = !com.tencent.mm.sdk.platformtools.x8.K0(nVar2.f423095d) ? nVar2.f423095d.toUpperCase() : WalletBankCardSelectUI.getFullPY(nVar2.f423094c, "#", "_", true);
        if (fullPY.equals("#")) {
            return 1;
        }
        if (upperCase.equals("#")) {
            return -1;
        }
        int iMin = Math.min(fullPY.length(), upperCase.length());
        for (int i16 = 0; i16 < iMin; i16++) {
            char cCharAt = fullPY.charAt(i16);
            char cCharAt2 = upperCase.charAt(i16);
            if (cCharAt == '_' && cCharAt2 == '_') {
                return this.f170628d.compare(nVar.f423094c, nVar2.f423094c);
            }
            if (cCharAt != cCharAt2) {
                if (cCharAt == '_') {
                    return -1;
                }
                return (cCharAt2 != '_' && cCharAt < cCharAt2) ? -1 : 1;
            }
        }
        if (fullPY.length() > iMin) {
            return 1;
        }
        return upperCase.length() > iMin ? -1 : 0;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        vw4.n nVar = (vw4.n) obj;
        vw4.n nVar2 = (vw4.n) obj2;
        if (nVar == null && nVar2 == null) {
            return 0;
        }
        if (nVar != null) {
            if (nVar2 != null) {
                if (nVar.f387047a.equals("\u2606") && nVar2.f387047a.equals("\u2606")) {
                    return a((xf4.n) nVar.f387048b, (xf4.n) nVar2.f387048b);
                }
                if (!nVar2.f387047a.equals("\u2606")) {
                    if (!nVar.f387047a.equals("\u2606")) {
                        if (!nVar2.f387047a.equals("\u2606")) {
                            return a((xf4.n) nVar.f387048b, (xf4.n) nVar2.f387048b);
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }
}
