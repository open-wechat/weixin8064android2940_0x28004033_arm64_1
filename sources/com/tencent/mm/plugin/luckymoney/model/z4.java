package com.tencent.mm.plugin.luckymoney.model;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.format.Time;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.SelectLuckyMoneyContactUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import nt0.g9;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ja5;
import wq4.nh5;
import wq4.nn3;
import wq4.uc4;

/* loaded from: classes10.dex */
public abstract class z4 {

    /* renamed from: a */
    public static final HashMap f137047a = new HashMap();

    /* renamed from: b */
    public static int f137048b = Integer.MAX_VALUE;

    static {
        new mn0.h(10, z4.class);
    }

    public static void A(View view) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.4f, 0.98f, 0.4f, 0.98f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(200L);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        scaleAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.98f, 1.0f, 0.98f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(50L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation.setAnimationListener(new w4());
        if (view != null) {
            view.startAnimation(scaleAnimation);
        }
    }

    public static void B(View view, Animation.AnimationListener animationListener) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 0.96f, 0.0f, 0.96f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        scaleAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.96f, 1.0f, 0.96f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation.setAnimationListener(new x4(view, scaleAnimation2));
        if (animationListener != null) {
            scaleAnimation2.setAnimationListener(animationListener);
        }
        if (view != null) {
            view.startAnimation(scaleAnimation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean C(java.lang.String r11, java.lang.String r12, int r13) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.z4.C(java.lang.String, java.lang.String, int):boolean");
    }

    public static void D(TextView textView) {
        textView.setShadowLayer(8.0f, 0.0f, 0.0f, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f9));
    }

    public static void E(Context context, TextView textView, String str) {
        if (textView == null) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
    }

    public static Dialog F(Context context, boolean z16) {
        return tw4.e1.N(context, null, 3, R.style.i6, context.getString(R.string.ggc), true, z16, new y4());
    }

    public static void G(ImageView imageView, int i16) {
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(R.drawable.uw);
        AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public static void H(ImageView imageView) {
        AnimationDrawable animationDrawable;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable) || (animationDrawable = (AnimationDrawable) imageView.getDrawable()) == null) {
            return;
        }
        animationDrawable.stop();
    }

    public static void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_VERSIONSV2_STRING_SYNC;
        String str2 = (String) r2VarD.m(y2Var, null);
        if (!x8.K0(str2)) {
            str = str2 + "," + str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "add reddot version, final version is %s", str);
        rg0.j1.u().d().x(y2Var, str);
    }

    public static void b(ImageView imageView, String str, String str2) {
        if (imageView == null) {
            return;
        }
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        if (x8.K0(str2)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            str2 = com.tencent.mm.modelavatar.b1.aa().i(str);
        }
        ((com.tencent.mm.feature.avatar.w) zVar).ma(imageView, str2, 0.1f);
    }

    public static Boolean c(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "target version is null", null);
            return Boolean.FALSE;
        }
        String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_VERSIONSV2_STRING_SYNC, null);
        if (x8.K0(str2)) {
            return Boolean.FALSE;
        }
        String[] strArrSplit = str2.split(",");
        HashSet hashSet = new HashSet();
        for (String str3 : strArrSplit) {
            hashSet.add(str3);
        }
        if (hashSet.contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "target version exist %s", str);
            return Boolean.TRUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "target version not exist %s", str);
        return Boolean.FALSE;
    }

    public static boolean d(Activity activity, int i16, String str, com.tencent.mm.modelbase.n1 n1Var, Bundle bundle, boolean z16, DialogInterface.OnClickListener onClickListener, com.tencent.mm.wallet_core.g gVar, int i17) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        com.tencent.mm.modelbase.o oVar;
        nh5 nh5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "dealWithRealNameVerifyErr call", null);
        if (i16 != 416) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "don't need realname verify", null);
            return false;
        }
        String str2 = "";
        if (n1Var == null || !(n1Var instanceof b5) || (oVar = ((b5) n1Var).f136534e) == null || (nh5Var = ((nn3) oVar.f66621b.f66604a).f405824d) == null) {
            jSONObjectOptJSONObject = null;
        } else {
            try {
                jSONObjectOptJSONObject = new JSONObject(yy0.j1.f(nh5Var));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyUtil", e16, "", new Object[0]);
            }
        }
        if (jSONObjectOptJSONObject != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "dealWithRealNameVerifyErr json is not null", null);
            if (jSONObjectOptJSONObject.has("real_name_info")) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject("real_name_info");
            }
            String strOptString5 = jSONObjectOptJSONObject.optString("guide_flag", "");
            strOptString2 = jSONObjectOptJSONObject.optString("guide_wording");
            strOptString3 = jSONObjectOptJSONObject.optString("left_button_wording", activity.getString(R.string.sg));
            strOptString4 = jSONObjectOptJSONObject.optString("right_button_wording", activity.getString(R.string.x1));
            str2 = strOptString5;
            strOptString = jSONObjectOptJSONObject.optString("upload_credit_url", "");
        } else {
            strOptString = "";
            strOptString2 = strOptString;
            strOptString3 = strOptString2;
            strOptString4 = strOptString3;
        }
        if ("1".equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "showRealnameDialog", null);
            return qf4.q.g(activity, strOptString2, 0, strOptString3, strOptString4, bundle, z16, onClickListener, gVar, i17, 2);
        }
        if ("2".equals(str2) && !x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "showUploadCreditDialog", null);
            qf4.q.h(activity, strOptString2, strOptString, strOptString3, strOptString4, z16, null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyUtil", "guide_flag=" + str2 + ";upload_credit_url=null?" + x8.K0(strOptString), null);
        return false;
    }

    public static void e(ja5 ja5Var) {
        String str;
        try {
            str = new String(ja5Var.toByteArray(), StandardCharsets.ISO_8859_1);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyUtil", e16, "[finalSaveSelectSkinEntryLocalRedDotInfo] save reddot local data fail", new Object[0]);
            str = null;
        }
        if (x8.K0(str)) {
            return;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_INFOV2_STRING_SYNC, str);
    }

    public static String f(Context context, long j16) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 < 3600000) {
            return "";
        }
        long timeInMillis = j16 - new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5)).getTimeInMillis();
        if (timeInMillis > 0 && timeInMillis <= 86400000) {
            return new SimpleDateFormat("HH:mm").format(new Date(j16));
        }
        Time time = new Time();
        time.set(j16);
        return qp4.s.a(context.getString(R.string.fc5, " "), time).toString();
    }

    public static String g(ja5 ja5Var) {
        String str;
        if (ja5Var == null) {
            return "";
        }
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        strF.getClass();
        switch (strF) {
            case "zh_CN":
                str = ja5Var.f402214q;
                break;
            case "zh_HK":
                str = ja5Var.f402215r;
                break;
            case "zh_TW":
                str = ja5Var.f402216s;
                break;
            default:
                str = ja5Var.f402217t;
                break;
        }
        return !x8.K0(str) ? str : "";
    }

    public static long h() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return kc.a();
    }

    public static int i(Context context) {
        if (f137048b == Integer.MAX_VALUE) {
            f137048b = context.getResources().getColor(R.color.wv);
        }
        return f137048b;
    }

    public static String j(String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
        if (q0VarQ0 != null) {
            return q0VarQ0.d();
        }
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || !d3VarN.h1().equals(str) || d3VarN.H == 4) {
            return null;
        }
        rg0.j1.i();
        byte[] bArrS = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().s(str);
        if (x8.M0(bArrS)) {
            return null;
        }
        try {
            return ((uc4) new uc4().parseFrom(bArrS)).U;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyUtil", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }

    public static long k(String str) {
        long jLongValue;
        synchronized (z4.class) {
            try {
                try {
                    jLongValue = ((Long) f137047a.get(str)).longValue();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyUtil", e16, "", new Object[0]);
                    return -1L;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return jLongValue;
    }

    public static String l() {
        rg0.j1.i();
        return (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_SELFINFO_SMALLIMGURL_STRING, null);
    }

    public static String m(String str) {
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || !d3VarN.h1().equals(str)) {
            return null;
        }
        return d3VarN.S0();
    }

    public static ja5 n() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_SELECT_SKIN_REDDOT_INFOV2_STRING_SYNC, null);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "config str is null", null);
            return null;
        }
        ja5 ja5Var = new ja5();
        try {
            ja5Var.parseFrom(str.getBytes(StandardCharsets.ISO_8859_1));
            return ja5Var;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyUtil", e16, "parse RedPacketCoverRedDotLocalData fail", new Object[0]);
            return null;
        }
    }

    public static void o(MMActivity mMActivity, int i16, int i17, int i18, boolean z16) throws ClassNotFoundException {
        if (i17 != 0 || i18 <= 1) {
            p(mMActivity, i16, z16);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(mMActivity, SelectLuckyMoneyContactUI.class);
        intent.putExtra("key_friends_num", i18);
        if (z16) {
            intent.putExtra("scene_from", 5);
        }
        mMActivity.startActivityForResult(intent, i16);
    }

    public static void p(MMActivity mMActivity, int i16, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("select_is_ret", true);
        intent.putExtra("Select_Conv_Type", 3);
        if (z16) {
            intent.putExtra("scene_from", 5);
        }
        oq4.l.v(mMActivity, ".ui.transmit.SelectConversationUI", intent, i16);
    }

    public static void q(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.G1(str2);
        i8Var.C1(3);
        i8Var.g1(str);
        i8Var.h1(g9.m(str2, kc.c() / 1000));
        i8Var.setType(10000);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
    }

    public static boolean r(int i16) {
        return i16 == 2;
    }

    public static boolean s() {
        return ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() == 8;
    }

    public static boolean t(int i16) {
        Set set = nt0.b2.f314095a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "union luckymoney logic\uff1aisOpenImIncludeAssociateRoomOrOpenIMUser sceneid :%s ", Integer.valueOf(i16));
        if (i16 == 1005) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "union luckymoney logic\uff1ause union luckymoney ", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactStorageLogic", "union luckymoney logic\uff1ause normal luckymoney ", null);
        return false;
    }

    public static void u(ImageView imageView, String str, String str2, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "load url: %s", str);
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        if (x8.K0(str)) {
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = j13.m.ma().Ca();
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417299t = z16;
        if (z16) {
            fVar.f417300u = 0.0f;
        }
        if (x8.K0(str2)) {
            fVar.f417284e = false;
        } else {
            fVar.f417287h = str2;
            fVar.f417284e = true;
        }
        vu0.a.b().h(str, imageView, fVar.a());
    }

    public static boolean v() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_busi_luckymoney_normal_new_style_open_config, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "openNewStyleConfig\uff1a%s ", Boolean.valueOf(zNa));
        return zNa;
    }

    public static boolean w() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_atmosphere_dynamic_cover_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyAtmosphereDynamicConfigCover\uff1a%s ", Boolean.valueOf(zNa));
        return zNa;
    }

    public static boolean x() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_atmosphere_dynamic_detail_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyAtmosphereDynamicConfigDetail\uff1a%s ", Boolean.valueOf(zNa));
        return zNa;
    }

    public static boolean y() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_dynamic_cover_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigCover\uff1a%s ", Boolean.valueOf(zNa));
        return zNa;
    }

    public static boolean z() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_dynamic_prepare_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigPrepare\uff1a%s ", Boolean.valueOf(zNa));
        return zNa;
    }
}
