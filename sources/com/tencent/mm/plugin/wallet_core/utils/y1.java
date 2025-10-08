package com.tencent.mm.plugin.wallet_core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import dz0.w6;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import pp2.f5;
import wq4.bp3;
import wq4.bs4;
import wq4.d96;
import wq4.ex3;
import wq4.g86;
import wq4.ih5;
import wq4.jh5;
import wq4.sm6;
import wq4.ts2;
import wq4.v74;
import wq4.z76;

/* loaded from: classes4.dex */
public abstract class y1 {
    public static int a(long j16) {
        return Color.argb((int) ((j16 >> 24) & 255), (int) ((j16 >> 16) & 255), (int) ((j16 >> 8) & 255), (int) (j16 & 255));
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0097 A[Catch: Exception -> 0x00be, TryCatch #0 {Exception -> 0x00be, blocks: (B:61:0x0014, B:63:0x0027, B:65:0x002c, B:67:0x0034, B:69:0x003a, B:71:0x0044, B:76:0x0055, B:78:0x005f, B:91:0x0097, B:93:0x009c, B:95:0x00b0, B:97:0x00b5, B:79:0x0066, B:81:0x0070, B:84:0x007b, B:85:0x0080, B:86:0x0087, B:87:0x008e), top: B:101:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x009c A[Catch: Exception -> 0x00be, TryCatch #0 {Exception -> 0x00be, blocks: (B:61:0x0014, B:63:0x0027, B:65:0x002c, B:67:0x0034, B:69:0x003a, B:71:0x0044, B:76:0x0055, B:78:0x005f, B:91:0x0097, B:93:0x009c, B:95:0x00b0, B:97:0x00b5, B:79:0x0066, B:81:0x0070, B:84:0x007b, B:85:0x0080, B:86:0x0087, B:87:0x008e), top: B:101:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(java.lang.String r9, boolean r10) {
        /*
            wq4.gc0 r0 = new wq4.gc0
            r0.<init>()
            if (r9 != 0) goto L9
            r9 = 0
            return r9
        L9:
            boolean r1 = com.tencent.mm.ui.oj.C()
            if (r1 != 0) goto L14
            int r9 = android.graphics.Color.parseColor(r9)
            return r9
        L14:
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)     // Catch: java.lang.Exception -> Lbe
            iw1.e0 r1 = (iw1.e0) r1     // Catch: java.lang.Exception -> Lbe
            iw1.d0 r2 = iw1.d0.clicfg_android_no_kinda_dark_mode_sw     // Catch: java.lang.Exception -> Lbe
            oy1.e r1 = (oy1.e) r1     // Catch: java.lang.Exception -> Lbe
            r3 = 1
            int r1 = r1.sa(r2, r3)     // Catch: java.lang.Exception -> Lbe
            if (r1 != 0) goto L2c
            int r9 = android.graphics.Color.parseColor(r9)     // Catch: java.lang.Exception -> Lbe
            return r9
        L2c:
            java.lang.String r1 = "#"
            boolean r1 = r9.startsWith(r1)     // Catch: java.lang.Exception -> Lbe
            if (r1 == 0) goto L39
            java.lang.String r1 = r9.substring(r3)     // Catch: java.lang.Exception -> Lbe
            goto L3a
        L39:
            r1 = r9
        L3a:
            r2 = 16
            long r3 = java.lang.Long.parseLong(r1, r2)     // Catch: java.lang.Exception -> Lbe
            r5 = -1
            if (r10 == 0) goto L8e
            java.lang.String r10 = "ff000000"
            long r7 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 == 0) goto L87
            r7 = 0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 != 0) goto L55
            goto L87
        L55:
            java.lang.String r10 = "78000000"
            long r7 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 != 0) goto L66
            java.lang.String r10 = "80FFFFFF"
            long r1 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            goto L93
        L66:
            java.lang.String r10 = "909090"
            long r7 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 == 0) goto L80
            java.lang.String r10 = "ff909090"
            long r7 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 != 0) goto L7b
            goto L80
        L7b:
            r0.f399786d = r3     // Catch: java.lang.Exception -> Lbe
            r0.f399787e = r5     // Catch: java.lang.Exception -> Lbe
            goto L92
        L80:
            java.lang.String r10 = "4DFFFFFF"
            long r1 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            goto L93
        L87:
            java.lang.String r10 = "CCFFFFFF"
            long r1 = java.lang.Long.parseLong(r10, r2)     // Catch: java.lang.Exception -> Lbe
            goto L93
        L8e:
            r0.f399786d = r3     // Catch: java.lang.Exception -> Lbe
            r0.f399787e = r5     // Catch: java.lang.Exception -> Lbe
        L92:
            r1 = r5
        L93:
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 == 0) goto L9c
            int r9 = a(r1)     // Catch: java.lang.Exception -> Lbe
            return r9
        L9c:
            java.lang.Class<mq4.p> r10 = mq4.p.class
            bv4.m r10 = bv4.n0.c(r10)     // Catch: java.lang.Exception -> Lbe
            mq4.p r10 = (mq4.p) r10     // Catch: java.lang.Exception -> Lbe
            long r1 = r0.f399786d     // Catch: java.lang.Exception -> Lbe
            long r3 = r0.f399787e     // Catch: java.lang.Exception -> Lbe
            long r0 = r10.getColorByMode(r1, r3)     // Catch: java.lang.Exception -> Lbe
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r10 == 0) goto Lb5
            int r9 = a(r0)     // Catch: java.lang.Exception -> Lbe
            return r9
        Lb5:
            int r10 = android.graphics.Color.parseColor(r9)     // Catch: java.lang.Exception -> Lbe
            int r9 = com.tencent.mm.ui.oj.d(r10)     // Catch: java.lang.Exception -> Lbe
            return r9
        Lbe:
            int r9 = android.graphics.Color.parseColor(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.utils.y1.b(java.lang.String, boolean):int");
    }

    public static void c(Context context, jh5 jh5Var, Bundle bundle) {
        d(context, jh5Var, bundle, null, null, null);
    }

    public static void d(Context context, jh5 jh5Var, Bundle bundle, j11.z0 z0Var, x1 x1Var, i40.f0 f0Var) {
        if (jh5Var == null) {
            return;
        }
        m2.j("MicroMsg.WcPayViewEngineRender", "route info type: %s, uri: %s", Integer.valueOf(jh5Var.f402373d), jh5Var.f402374e);
        int i16 = jh5Var.f402373d;
        if (i16 == 1) {
            com.tencent.mm.wallet_core.ui.r1.a0(context, jh5Var.f402374e, true);
            return;
        }
        if (i16 == 2) {
            if (jh5Var.f402375f == null) {
                m2.e("MicroMsg.WcPayViewEngineRender", "tiny app uri is null", null);
                return;
            }
            int i17 = bundle != null ? bundle.getInt("key_tiny_app_scene", 1000) : 1000;
            if (z0Var != null) {
                d96 d96Var = jh5Var.f402375f;
                com.tencent.mm.wallet_core.ui.r1.e0(d96Var.f397241d, d96Var.f397242e, d96Var.f397243f, i17, z0Var);
                return;
            } else {
                d96 d96Var2 = jh5Var.f402375f;
                com.tencent.mm.wallet_core.ui.r1.d0(d96Var2.f397241d, d96Var2.f397242e, d96Var2.f397243f, i17);
                return;
            }
        }
        if (i16 == 3) {
            return;
        }
        if (i16 != 4) {
            if (i16 == 5) {
                if (jh5Var.f402374e.equals("wxpay://lqp/balanceQuotaState")) {
                    oq4.l.j(context, "wallet_ecard", ".ui.WalletECardLogoutUI", new Intent(), null);
                    return;
                }
                return;
            }
            if (i16 == 13) {
                return;
            }
            if (i16 == 15) {
                ts2 ts2Var = jh5Var.f402385s;
                Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
                if (ts2Var == null) {
                    return;
                }
                m2.j("MicroMsg.WalletBaseUtil ", "finder_uri type\uff1a%s\uff0cusername\uff1a%s , feedid\uff1a%s , nonceid\uff1a%s", Integer.valueOf(ts2Var.f411011d), ts2Var.f411012e, ts2Var.f411013f, ts2Var.f411014g);
                int i18 = ts2Var.f411011d;
                if (i18 == 0) {
                    ((w6) ((f5) bv4.n0.c(f5.class))).Hb(context, ts2Var.f411012e, 16, a1.a(1));
                    return;
                } else if (i18 != 1) {
                    m2.j("MicroMsg.WalletBaseUtil ", "unknown type", null);
                    return;
                } else {
                    ((w6) ((f5) bv4.n0.c(f5.class))).vb(context, ts2Var.f411013f, ts2Var.f411014g, false, 16, a1.a(1));
                    return;
                }
            }
            if (i16 != 17) {
                m2.s("MicroMsg.WcPayViewEngineRender", "can't handle type: %s, uri: %s", Integer.valueOf(i16), jh5Var.f402374e);
                return;
            }
            ex3 ex3Var = jh5Var.f402387u;
            Pattern pattern2 = com.tencent.mm.wallet_core.ui.r1.f200865a;
            Bundle bundle2 = new Bundle();
            if (!x8.K0(ex3Var.f398576d)) {
                bundle2.putString("appId", ex3Var.f398576d);
            }
            if (!x8.K0(ex3Var.f398577e)) {
                bundle2.putString(ConstantsKinda.INTENT_LITEAPP_PATH, ex3Var.f398577e);
            }
            if (!x8.K0(ex3Var.f398578f)) {
                bundle2.putString("query", ex3Var.f398578f);
            }
            if (!x8.K0(ex3Var.f398579g)) {
                bundle2.putString("minVersion", ex3Var.f398579g);
            }
            bundle2.putBoolean("isHalfScreen", ex3Var.f398580h);
            bundle2.putDouble("heightPercent", ex3Var.f398581i);
            bundle2.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, ex3Var.f398582m);
            bundle2.putInt("nextAnimIn", R.anim.ea);
            bundle2.putInt("currentAnimOut", R.anim.ed);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(context, bundle2, true, false, f0Var);
            return;
        }
        if (jh5Var.f402374e.equals("balance") || jh5Var.f402374e.equals("balanceEntryUseCase")) {
            if (((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceEntryUseCase(context)) {
                return;
            }
            oq4.l.m(context, "wallet", ".balance.ui.WalletBalanceManagerUI", 65281);
            return;
        }
        if (jh5Var.f402374e.equals("open_wcpay_biz_view")) {
            mq4.z.d(context, bundle);
            return;
        }
        if (jh5Var.f402374e.equals("offline")) {
            Intent intent = new Intent();
            intent.putExtra("key_from_scene", 1);
            oq4.l.j(context, "offline", ".ui.WalletOfflineEntranceUI", intent, null);
            return;
        }
        if (jh5Var.f402374e.equals("facingReceiveMoney")) {
            mq4.z.j(context, 2);
            return;
        }
        if (jh5Var.f402374e.equals("rewardCode")) {
            oq4.l.h(context, "collect", ".reward.ui.QrRewardMainUI");
            return;
        }
        if (jh5Var.f402374e.equals("groupAA")) {
            Intent intent2 = new Intent();
            intent2.putExtra("enter_scene", 2);
            oq4.l.j(context, "aa", ".ui.AAEntranceUI", intent2, null);
            return;
        }
        if (jh5Var.f402374e.equals("f2fLuckyMoney")) {
            oq4.l.h(context, "luckymoney", ".f2f.ui.LuckyMoneyF2FQRCodeUI");
            return;
        }
        if (jh5Var.f402374e.equals("transferMix")) {
            oq4.l.h(context, "remittance", ".mobile.ui.BankMobileRemittanceChooseUI");
            return;
        }
        if (jh5Var.f402374e.equals("FetchBalancePageUseCase")) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceFetchPageUseCase(context, new Bundle());
            return;
        }
        if (jh5Var.f402374e.equals("balanceRechargeUseCase")) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceRechargeUIUseCase(context);
            return;
        }
        if (jh5Var.f402374e.equals("addPayCard")) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("key_bind_scene", 15);
            com.tencent.mm.wallet_core.model.n1.d(6, 0);
            com.tencent.mm.wallet_core.model.i1.b(0);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(context, bundle3);
            return;
        }
        if (jh5Var.f402374e.equals("walletUseCase")) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("walletUseCase", ITransmitKvData.create(), new r1());
            return;
        }
        if (jh5Var.f402374e.equals("bankCard")) {
            m2.j("MicroMsg.WcPayViewEngineRender", "isKindaBankCardManagerEnable", null);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("bankCard", ITransmitKvData.create(), new s1());
            return;
        }
        if (jh5Var.f402374e.equals("qmfCard") || jh5Var.f402374e.equals("HoneyPayPayerUseCase")) {
            if (dy2.h.g()) {
                ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HoneyPayPayerUseCase", ITransmitKvData.create(), new t1());
                return;
            } else {
                oq4.l.n(context, "honey_pay", ".ui.HoneyPayMainUI", new Intent(), 65283);
                return;
            }
        }
        if (jh5Var.f402374e.equals("paySecurity")) {
            Intent intent3 = new Intent();
            intent3.putExtra("wallet_lock_jsapi_scene", 1);
            if (com.tencent.mm.wallet_core.b.a().e()) {
                ((mq4.p) bv4.n0.c(mq4.p.class)).startPaySecurityUseCase(1, null);
                return;
            } else {
                oq4.l.n(context, "wallet", ".pwd.ui.WalletSecuritySettingUI", intent3, 65282);
                return;
            }
        }
        if (jh5Var.f402374e.equals("lqt")) {
            Intent intent4 = new Intent();
            intent4.putExtra("key_account_type", 1);
            if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(context)) {
                return;
            }
            oq4.l.n(context, "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent4, 65286);
            return;
        }
        if (jh5Var.f402374e.equals("realname")) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("real_name_verify_mode", 0);
            bundle4.putInt("entry_scene", 0);
            if (bundle != null) {
                bundle4.putAll(bundle);
            }
            nh5.a.g("context must be activity", context instanceof Activity);
            com.tencent.mm.wallet_core.a.j((Activity) context, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle4, new u1(x1Var));
            return;
        }
        if (jh5Var.f402374e.equals("paySettingsUseCase")) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("modifyPwd.sessionId", rg0.j1.b().j() + "_" + com.tencent.mm.wallet_core.ui.r1.D());
            iTransmitKvDataCreate.putBool("resetPwd.bResetPwdFromPayManage", true);
            iTransmitKvDataCreate.putInt("resetPwd.realnameScene", 0);
            iTransmitKvDataCreate.putInt("resetPwd.payScene", 0);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("paySettingsUseCase", iTransmitKvDataCreate, new v1(x1Var));
        }
    }

    public static CharSequence e(Context context, g86 g86Var, w1 w1Var) {
        return f(context, g86Var, w1Var, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence f(android.content.Context r19, wq4.g86 r20, com.tencent.mm.plugin.wallet_core.utils.w1 r21, java.lang.Boolean r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.utils.y1.f(android.content.Context, wq4.g86, com.tencent.mm.plugin.wallet_core.utils.w1, java.lang.Boolean):java.lang.CharSequence");
    }

    public static void g(CdnImageView cdnImageView, bp3 bp3Var, int i16, int i17, int i18, boolean z16, float f16) {
        cdnImageView.setUseSdcardCache(z16);
        int iB = (int) (is4.a.b(a3.f181960a, (int) bp3Var.f395799f) * f16);
        int iB2 = (int) (f16 * is4.a.b(a3.f181960a, (int) bp3Var.f395800g));
        if (i17 <= 0) {
            i17 = iB;
        }
        if (i18 <= 0) {
            i18 = iB2;
        }
        ViewGroup.LayoutParams layoutParams = cdnImageView.getLayoutParams();
        if (layoutParams != null && i17 > 0 && i18 > 0) {
            layoutParams.width = i17;
            layoutParams.height = i18;
        }
        if (!oj.C() || x8.K0(bp3Var.f395802i)) {
            cdnImageView.b(bp3Var.f395797d, i17, i18, i16);
        } else {
            cdnImageView.b(bp3Var.f395802i, i17, i18, i16);
        }
    }

    public static void h(View view, bs4 bs4Var) {
        if (bs4Var == null) {
            return;
        }
        view.setPadding(is4.a.b(a3.f181960a, (int) bs4Var.f395901f), is4.a.b(a3.f181960a, (int) bs4Var.f395899d), is4.a.b(a3.f181960a, (int) bs4Var.f395902g), is4.a.b(a3.f181960a, (int) bs4Var.f395900e));
    }

    public static void i(TextView textView, ih5 ih5Var) {
        if (ih5Var == null || textView == null) {
            return;
        }
        j(textView, ih5Var.f401588e);
        h(textView, ih5Var.f401589f);
        long j16 = ih5Var.f401591h;
        int i16 = (int) j16;
        if ((j16 & (-16777216)) == 0) {
            i16 = (int) (j16 | (-16777216));
        }
        if (ih5Var.f401592i != null) {
            i16 = (int) (oj.C() ? ih5Var.f401592i.f399787e : ih5Var.f401592i.f399786d);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (ih5Var.f401590g > 0.0f) {
            gradientDrawable.setCornerRadius(is4.a.b(textView.getContext(), (int) ih5Var.f401590g));
        }
        gradientDrawable.setColor(i16);
        textView.setBackground(gradientDrawable);
    }

    public static void j(TextView textView, g86 g86Var) {
        k(textView, g86Var, null, Boolean.FALSE);
    }

    public static void k(TextView textView, g86 g86Var, w1 w1Var, Boolean bool) {
        if (m(g86Var)) {
            textView.setClickable(true);
            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(textView.getContext()));
        }
        textView.setText(f(textView.getContext(), g86Var, w1Var, bool));
    }

    public static void l(View view, ViewGroup.MarginLayoutParams marginLayoutParams, sm6 sm6Var) {
        if (sm6Var == null) {
            return;
        }
        v74 v74Var = sm6Var.f410028e;
        if (v74Var != null) {
            marginLayoutParams.topMargin = is4.a.b(a3.f181960a, (int) v74Var.f412320d);
            marginLayoutParams.bottomMargin = is4.a.b(a3.f181960a, (int) v74Var.f412321e);
            marginLayoutParams.leftMargin = is4.a.b(a3.f181960a, (int) v74Var.f412322f);
            marginLayoutParams.rightMargin = is4.a.b(a3.f181960a, (int) v74Var.f412323g);
        }
        h(view, sm6Var.f410027d);
    }

    public static boolean m(g86 g86Var) {
        LinkedList linkedList = g86Var.f399719d;
        if (linkedList != null && !linkedList.isEmpty()) {
            Iterator it = g86Var.f399719d.iterator();
            while (it.hasNext()) {
                if (((z76) it.next()).f415808h != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
