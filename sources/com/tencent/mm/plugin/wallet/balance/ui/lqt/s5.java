package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class s5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ ye4.d f168349d;

    /* renamed from: e */
    public final /* synthetic */ WalletLqtSaveFetchUI f168350e;

    public s5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, ye4.d dVar) {
        this.f168350e = walletLqtSaveFetchUI;
        this.f168349d = dVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Throwable {
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        Bitmap bitmapN;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168350e;
        int size = ((LinkedList) walletLqtSaveFetchUI.f168058y0).size();
        for (int i16 = 0; i16 < size; i16++) {
            Bankcard bankcard = (Bankcard) ((LinkedList) walletLqtSaveFetchUI.f168058y0).get(i16);
            rf4.k kVarC = uf4.b.c(walletLqtSaveFetchUI, bankcard.field_bankcardType, bankcard.L0());
            String str = kVarC != null ? kVarC.f345049a : "";
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            xf4.c1 c1Var = new xf4.c1(str);
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = yy0.w0.d(c1Var);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new p5(this, str, g4Var));
            String str2 = x8.K0(bankcard.field_forbidWord) ? "" : bankcard.field_forbidWord;
            if (x8.K0(bankcard.field_forbid_title)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                str2 = str2 + " ";
                spannableStringBuilder = new SpannableStringBuilder(str2 + bankcard.field_forbid_title);
                q5 q5Var = new q5(this, walletLqtSaveFetchUI, bankcard);
                int length = str2.length();
                int length2 = str2.length() + bankcard.field_forbid_title.length();
                spannableStringBuilder.setSpan(new ForegroundColorSpan(walletLqtSaveFetchUI.getResources().getColor(R.color.vo)), length, length2, 33);
                spannableStringBuilder.setSpan(q5Var, length, length2, 33);
            }
            if (!x8.J0(spannableStringBuilder) || x8.K0(bankcard.field_prompt_info_prompt_text)) {
                spannableStringBuilder2 = spannableStringBuilder;
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(bankcard.field_prompt_info_prompt_text);
                if (!x8.K0(bankcard.field_prompt_info_jump_text) && !x8.K0(bankcard.field_prompt_info_jump_url)) {
                    spannableStringBuilder2.append((CharSequence) bankcard.field_prompt_info_jump_text);
                    spannableStringBuilder2.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7(2, new r5(this, bankcard)), bankcard.field_prompt_info_prompt_text.length(), spannableStringBuilder2.length(), 33);
                }
            }
            String str3 = bankcard.field_desc;
            if (bankcard.E0()) {
                if (bankcard.H2 >= 0.0d) {
                    str3 = str3 + walletLqtSaveFetchUI.getString(R.string.key, com.tencent.mm.wallet_core.ui.r1.m(bankcard.H2));
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "i %d fee %s %s", Integer.valueOf(i16), str3, spannableStringBuilder2);
                g4Var.r(i16, str3, spannableStringBuilder2, walletLqtSaveFetchUI.getResources().getDrawable(R.drawable.ch9), 0, !x8.K0(str2));
                bitmapN = null;
            } else {
                bitmapN = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.N(bitmapD, walletLqtSaveFetchUI.getResources().getDimensionPixelOffset(R.dimen.ae9), walletLqtSaveFetchUI.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false) : null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "i %d fee %s %s", Integer.valueOf(i16), str3, spannableStringBuilder2);
                g4Var.r(i16, str3, spannableStringBuilder2, bitmapN == null ? null : new BitmapDrawable(bitmapN), 0, !x8.K0(str2));
            }
            if (bitmapN == null) {
                walletLqtSaveFetchUI.E1.put(str, Integer.valueOf(i16));
            }
        }
    }
}
