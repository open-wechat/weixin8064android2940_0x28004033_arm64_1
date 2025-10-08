package j72;

import android.graphics.Color;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jb4;
import wq4.tx1;
import wq4.ws1;
import wq4.zs1;
import yc2.q3;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a */
    public static final t f278342a = new t();

    public static void b(t tVar, String tag, View beforePage, View afterPage, boolean z16, di5.a aVar, di5.a aVar2, int i16, Object obj) {
        di5.a aVar3 = (i16 & 16) != 0 ? null : aVar;
        di5.a aVar4 = (i16 & 32) != 0 ? null : aVar2;
        tVar.getClass();
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(beforePage, "beforePage");
        kotlin.jvm.internal.o.g(afterPage, "afterPage");
        m2.j(tag, "pageAnimate beforePage:" + beforePage + ", beforePage:" + beforePage + ", forward:" + z16, null);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(beforePage, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryUtil", "pageAnimate", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        beforePage.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(beforePage, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryUtil", "pageAnimate", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(afterPage, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryUtil", "pageAnimate", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        afterPage.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(afterPage, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryUtil", "pageAnimate", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        float fB = is4.a.b(afterPage.getContext(), 334);
        beforePage.animate().cancel();
        afterPage.animate().cancel();
        beforePage.animate().setListener(new r(aVar3));
        afterPage.animate().setListener(new s(aVar4));
        if (z16) {
            beforePage.setTranslationX(0.0f);
            beforePage.animate().translationX(0.0f - fB).setDuration(300L).start();
            afterPage.setTranslationX(fB);
            afterPage.animate().translationX(0.0f).setDuration(300L).start();
            return;
        }
        beforePage.setTranslationX(0.0f);
        beforePage.animate().translationX(fB).setDuration(300L).start();
        afterPage.setTranslationX(0.0f - fB);
        afterPage.animate().translationX(0.0f).setDuration(300L).start();
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 d(String str, String str2, String str3, String str4) {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(str + str3 + str4);
        if (!(str3 == null || str3.length() == 0)) {
            int I = wk5.n0.I(d0Var, str3, 0, false, 6, null);
            d0Var.b(new ForegroundColorSpan(Color.parseColor(str2)), I, str3.length() + I, 33);
        }
        return d0Var;
    }

    public final Integer a(ws1 lotteryInfo, zs1 zs1Var, tx1 tx1Var) {
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        jb4 jb4Var = lotteryInfo.f413673f;
        boolean z16 = false;
        if (jb4Var != null && jb4Var.f402246g == 1) {
            if (zs1Var != null && zs1Var.f416357d == 2) {
                z16 = true;
            }
            return Integer.valueOf(z16 ? 2 : 1);
        }
        if (!(jb4Var != null && jb4Var.f402246g == 0)) {
            return null;
        }
        if (tx1Var != null && tx1Var.getBoolean(0)) {
            z16 = true;
        }
        return Integer.valueOf(z16 ? 2 : 1);
    }

    public final com.tencent.mm.pluginsdk.ui.span.d0 c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        try {
            Matcher matcher = Pattern.compile("(.*?)<_wc_custom_link_.+?color\\s*=\\s*[\"|']\\s*(.+?)\\s*[\"|']\\s*.*?>(.*?)</_wc_custom_link_>(.*?)").matcher(source);
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                String strGroup3 = matcher.group(3);
                String strGroup4 = matcher.group(4);
                m2.j("parseSponsorStr", "matcher2 prefix:" + strGroup + ",color:" + strGroup2 + ",highLightContent:" + strGroup3 + ",postfix:" + strGroup4 + '!', null);
                kotlin.jvm.internal.o.d(strGroup);
                kotlin.jvm.internal.o.d(strGroup2);
                kotlin.jvm.internal.o.d(strGroup3);
                kotlin.jvm.internal.o.d(strGroup4);
                return d(strGroup, strGroup2, strGroup3, strGroup4);
            }
            Matcher matcher2 = Pattern.compile("(.*?)<_wc_custom_link_.+?color\\s*=\\s*[\"|']\\s*(.+?)\\s*[\"|']\\s*backgroundenabled\\s*=\\s*[\"|']\\s*(.*?)\\s*[\"|']\\s*.*?>(.*?)</_wc_custom_link_>(.*?)").matcher(source);
            if (!matcher2.matches()) {
                return new com.tencent.mm.pluginsdk.ui.span.d0(source);
            }
            String strGroup5 = matcher2.group(1);
            String strGroup6 = matcher2.group(2);
            String strGroup7 = matcher2.group(3);
            String strGroup8 = matcher2.group(4);
            String strGroup9 = matcher2.group(5);
            m2.j("parseSponsorStr", "matcher1 prefix:" + strGroup5 + ",color:" + strGroup6 + ",bgEnabled:" + strGroup7 + ",highLightContent:" + strGroup8 + ",postfix:" + strGroup9 + '!', null);
            kotlin.jvm.internal.o.d(strGroup5);
            kotlin.jvm.internal.o.d(strGroup6);
            kotlin.jvm.internal.o.d(strGroup8);
            kotlin.jvm.internal.o.d(strGroup9);
            return d(strGroup5, strGroup6, strGroup8, strGroup9);
        } catch (Exception e16) {
            String message = e16.getMessage();
            if (message == null) {
                message = "";
            }
            m2.e("parseSponsorStr", message, null);
            return new com.tencent.mm.pluginsdk.ui.span.d0(source);
        }
    }

    public final void e(String lotteryId, int i16, String str, String str2, Integer num) throws JSONException {
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("lottery_id", lotteryId);
        if (str != null) {
            jSONObject.put("coupon_id", lotteryId);
        }
        if (str2 != null) {
            jSONObject.put("notice_id", str2);
        }
        if (num != null) {
            jSONObject.put("position_type", num.intValue());
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, q3.K1, string, 0L, null, null, null, null, null, 252, null);
    }

    public final void g(int i16, String productid, String couponid) throws JSONException {
        kotlin.jvm.internal.o.g(productid, "productid");
        kotlin.jvm.internal.o.g(couponid, "couponid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("commerceAction", i16);
        jSONObject.put("productid", productid);
        jSONObject.put("couponid", couponid);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, q3.f434379s, string, 0L, null, null, null, null, null, 252, null);
    }
}
