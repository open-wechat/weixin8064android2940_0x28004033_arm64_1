package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class n1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f168464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f168465e;

    public n1(WalletBalanceSaveUI walletBalanceSaveUI, List list) {
        this.f168465e = walletBalanceSaveUI;
        this.f168464d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) throws Throwable {
        SpannableString spannableString;
        Bitmap bitmap;
        n1 n1Var = this;
        List list = n1Var.f168464d;
        int size = list.size();
        int i16 = 0;
        while (i16 < size) {
            Bankcard bankcard = (Bankcard) list.get(i16);
            String str = bankcard.field_bankcardType;
            boolean zL0 = bankcard.L0();
            WalletBalanceSaveUI walletBalanceSaveUI = n1Var.f168465e;
            rf4.k kVarC = uf4.b.c(walletBalanceSaveUI, str, zL0);
            String str2 = kVarC != null ? kVarC.f345049a : "";
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            xf4.c1 c1Var = new xf4.c1(str2);
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = yy0.w0.d(c1Var);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new l1(n1Var, str2, g4Var));
            String str3 = x8.K0(bankcard.field_forbidWord) ? "" : bankcard.field_forbidWord;
            if (x8.K0(bankcard.field_forbid_title)) {
                spannableString = new SpannableString(str3);
            } else {
                str3 = str3 + " ";
                spannableString = new SpannableString(str3 + bankcard.field_forbid_title);
                m1 m1Var = new m1(n1Var, walletBalanceSaveUI);
                int length = str3.length();
                int length2 = str3.length() + bankcard.field_forbid_title.length();
                spannableString.setSpan(new ForegroundColorSpan(walletBalanceSaveUI.getResources().getColor(R.color.f36364aa4)), length, length2, 33);
                spannableString.setSpan(m1Var, length, length2, 33);
            }
            SpannableString spannableString2 = x8.J0(spannableString) ? new SpannableString(bankcard.field_avail_save_wording) : spannableString;
            String str4 = bankcard.field_desc;
            if (bankcard.E0()) {
                m2.j("MicroMsg.WalletBalanceSaveUI", "i %d fee %s %s", Integer.valueOf(i16), str4, spannableString2);
                g4Var.s(i16, str4, spannableString2, walletBalanceSaveUI.getResources().getDrawable(R.drawable.ch9), true ^ x8.K0(str3));
                bitmap = null;
            } else {
                Bitmap bitmapN = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.N(bitmapD, walletBalanceSaveUI.getResources().getDimensionPixelOffset(R.dimen.ae9), walletBalanceSaveUI.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false) : null;
                m2.j("MicroMsg.WalletBalanceSaveUI", "i %d fee %s %s", Integer.valueOf(i16), str4, spannableString2);
                g4Var.r(i16, str4, spannableString2, bitmapN == null ? null : new BitmapDrawable(bitmapN), 0, !x8.K0(str3));
                bitmap = bitmapN;
            }
            if (bitmap == null) {
                walletBalanceSaveUI.A.put(str2, Integer.valueOf(i16));
            }
            i16++;
            n1Var = this;
        }
    }
}
