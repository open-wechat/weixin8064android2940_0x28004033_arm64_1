package com.tencent.mm.plugin.offline.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class p2 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ List f143894d;

    /* renamed from: e */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143895e;

    public p2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, List list) {
        this.f143895e = walletOfflineCoinPurseUI;
        this.f143894d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v23, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.CharSequence] */
    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) throws JSONException {
        String strMa;
        String str;
        ?? spannableStringBuilder;
        String str2;
        rf4.k kVar;
        p2 p2Var = this;
        g4Var.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "mmBottomSheet list show", null);
        int i16 = 0;
        while (true) {
            List list = p2Var.f143894d;
            if (i16 >= list.size()) {
                return;
            }
            Bankcard bankcard = (Bankcard) list.get(i16);
            String str3 = bankcard.field_bankcardType;
            if (TextUtils.isEmpty(pd3.l.f326662e)) {
                strMa = com.tencent.mm.plugin.offline.c0.da().ma(196615);
                pd3.l.f326662e = strMa;
            } else {
                strMa = pd3.l.f326662e;
            }
            LinkedList linkedListP = pd3.l.p(strMa);
            String str4 = "";
            if (linkedListP == null) {
                str = "";
            } else {
                for (int i17 = 0; i17 < linkedListP.size(); i17++) {
                    pd3.k kVar2 = (pd3.k) linkedListP.get(i17);
                    if (kVar2 != null && str3.equals(kVar2.f326656a)) {
                        str = kVar2.f326657b;
                        break;
                    }
                }
                str = "";
            }
            if (bankcard.K0() && (kVar = bankcard.T2) != null) {
                str = kVar.f345049a;
            }
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            xf4.c1 c1Var = new xf4.c1(str);
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = yy0.w0.d(c1Var);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new m2(p2Var, str, g4Var));
            String str5 = !x8.K0(bankcard.field_forbidWord) ? bankcard.field_forbidWord : "";
            if (x8.K0(str5) && !bankcard.field_support_micropay) {
                str5 = x8.K0(bankcard.field_no_micro_word) ? "" : bankcard.field_no_micro_word;
            }
            boolean zK0 = x8.K0(bankcard.field_forbid_title);
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = p2Var.f143895e;
            if (zK0) {
                spannableStringBuilder = new SpannableStringBuilder(str5);
            } else {
                String str6 = str5 + " ";
                spannableStringBuilder = new SpannableStringBuilder(str6 + bankcard.field_forbid_title);
                n2 n2Var = new n2(p2Var, walletOfflineCoinPurseUI, bankcard);
                int length = str6.length();
                int length2 = str6.length() + bankcard.field_forbid_title.length();
                spannableStringBuilder.setSpan(new ForegroundColorSpan(walletOfflineCoinPurseUI.getResources().getColor(R.color.aa4)), length, length2, 33);
                spannableStringBuilder.setSpan(n2Var, length, length2, 33);
                str5 = str6;
            }
            if (!x8.J0(spannableStringBuilder) || x8.K0(bankcard.field_prompt_info_prompt_text)) {
                str2 = spannableStringBuilder;
            } else {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(bankcard.field_prompt_info_prompt_text);
                str2 = spannableStringBuilder2;
                if (!x8.K0(bankcard.field_prompt_info_jump_text)) {
                    str2 = spannableStringBuilder2;
                    if (!x8.K0(bankcard.field_prompt_info_jump_url)) {
                        spannableStringBuilder2.append(bankcard.field_prompt_info_jump_text);
                        spannableStringBuilder2.setSpan(new d7(2, new o2(p2Var, bankcard)), bankcard.field_prompt_info_prompt_text.length(), spannableStringBuilder2.length(), 33);
                        str2 = spannableStringBuilder2;
                    }
                }
            }
            String str7 = ((bankcard.E0() || bankcard.K0()) && bankcard.H2 >= 0.0d) ? bankcard.field_desc + walletOfflineCoinPurseUI.getString(R.string.key, com.tencent.mm.wallet_core.ui.r1.m(bankcard.H2)) : bankcard.field_desc;
            Drawable drawableE = bankcard.J0() ? fv4.a.e(walletOfflineCoinPurseUI.getResources(), R.raw.honey_pay_bank_logo, 0.0f) : bitmapD != null ? new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(bitmapD, walletOfflineCoinPurseUI.getResources().getDimensionPixelOffset(R.dimen.ae9), walletOfflineCoinPurseUI.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)) : null;
            if (drawableE == null) {
                walletOfflineCoinPurseUI.f143730p2.put(str, Integer.valueOf(i16));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "can choose list\uff1ai %d fee %s %s\uff0cstatus:%s", Integer.valueOf(i16), str7, str2, Integer.valueOf(bankcard.field_defaultCardState));
            if (bankcard.I0()) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = walletOfflineCoinPurseUI.getContext();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str7);
                String str8 = str2;
                if (x8.K0(str5)) {
                    if (!x8.K0(bankcard.f169551h3)) {
                        str8 = bankcard.f169551h3;
                        str4 = str8;
                    }
                    g4Var.r(i16, spannableStringI, str4, drawableE, 0, true ^ x8.K0(str5));
                } else {
                    str4 = str8;
                    g4Var.r(i16, spannableStringI, str4, drawableE, 0, true ^ x8.K0(str5));
                }
            } else {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context2 = walletOfflineCoinPurseUI.getContext();
                ((w90.e) xVar2).getClass();
                g4Var.r(i16, com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str7), str2, drawableE, 0, true ^ x8.K0(str5));
            }
            i16++;
            p2Var = this;
        }
    }
}
