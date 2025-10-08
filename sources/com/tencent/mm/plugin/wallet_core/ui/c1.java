package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class c1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ List f170131d;

    /* renamed from: e */
    public final /* synthetic */ Context f170132e;

    /* renamed from: f */
    public final /* synthetic */ HashMap f170133f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f170134g;

    /* renamed from: h */
    public final /* synthetic */ boolean f170135h;

    /* renamed from: i */
    public final /* synthetic */ boolean f170136i;

    /* renamed from: m */
    public final /* synthetic */ String f170137m;

    public c1(List list, Context context, HashMap map, com.tencent.mm.ui.widget.dialog.i1 i1Var, boolean z16, boolean z17, String str) {
        this.f170131d = list;
        this.f170132e = context;
        this.f170133f = map;
        this.f170134g = i1Var;
        this.f170135h = z16;
        this.f170136i = z17;
        this.f170137m = str;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Throwable {
        rf4.k kVarC;
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        int i16;
        int i17 = 0;
        for (Bankcard bankcard : this.f170131d) {
            if (bankcard.K0()) {
                Bankcard bankcard2 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345175m;
                kVarC = bankcard2 != null ? bankcard2.T2 : null;
            } else {
                kVarC = uf4.b.c(this.f170132e, bankcard.field_bankcardType, bankcard.L0());
            }
            String str = kVarC != null ? kVarC.f345049a : "";
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            xf4.c1 c1Var = new xf4.c1(str);
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = yy0.w0.d(c1Var);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new z0(this, str, g4Var));
            String str2 = com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_forbidWord) ? "" : bankcard.field_forbidWord;
            if (com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_forbid_title)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
            } else {
                str2 = str2 + " ";
                spannableStringBuilder = new SpannableStringBuilder(str2 + bankcard.field_forbid_title);
                a1 a1Var = new a1(this, this.f170132e, bankcard);
                int length = str2.length();
                int length2 = str2.length() + bankcard.field_forbid_title.length();
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f170132e.getResources().getColor(R.color.aa4)), length, length2, 33);
                spannableStringBuilder.setSpan(a1Var, length, length2, 33);
            }
            if (this.f170135h && com.tencent.mm.sdk.platformtools.x8.J0(spannableStringBuilder) && !com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_fetchArriveTimeWording)) {
                spannableStringBuilder = new SpannableStringBuilder(bankcard.field_fetchArriveTimeWording);
            }
            if (com.tencent.mm.sdk.platformtools.x8.J0(spannableStringBuilder) || com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_prompt_info_prompt_text)) {
                spannableStringBuilder2 = spannableStringBuilder;
            } else {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(bankcard.field_prompt_info_prompt_text);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_prompt_info_jump_text) && !com.tencent.mm.sdk.platformtools.x8.K0(bankcard.field_prompt_info_jump_url)) {
                    spannableStringBuilder3.append((CharSequence) bankcard.field_prompt_info_jump_text);
                    spannableStringBuilder3.setSpan(new d7(2, new b1(this, bankcard)), bankcard.field_prompt_info_prompt_text.length(), spannableStringBuilder3.length(), 33);
                }
                spannableStringBuilder2 = spannableStringBuilder3;
            }
            String str3 = bankcard.field_desc;
            Bitmap bitmapN = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.N(bitmapD, this.f170132e.getResources().getDimensionPixelOffset(R.dimen.ae9), this.f170132e.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false) : null;
            if (bitmapN == null) {
                this.f170133f.put(str, Integer.valueOf(i17));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBankcardBottomSheetHelper", "i %d fee %s %s", Integer.valueOf(i17), str3, spannableStringBuilder2);
            if (bankcard.E0()) {
                i16 = i17 + 1;
                g4Var.r(i17, str3, spannableStringBuilder2, this.f170132e.getResources().getDrawable(R.drawable.ch9), 0, !com.tencent.mm.sdk.platformtools.x8.K0(str2));
            } else {
                i16 = i17 + 1;
                g4Var.r(i17, str3, spannableStringBuilder2, bitmapN == null ? null : new BitmapDrawable(bitmapN), 0, !com.tencent.mm.sdk.platformtools.x8.K0(str2));
            }
            i17 = i16;
        }
        if (!this.f170136i || com.tencent.mm.sdk.platformtools.x8.K0(this.f170137m)) {
            return;
        }
        g4Var.s(i17, this.f170137m, "", com.tencent.mm.sdk.platformtools.a3.f181964e.getDrawable(R.drawable.ch6), false);
    }
}
