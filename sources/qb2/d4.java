package qb2;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveOpenWxaShopReportStruct;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import com.tencent.mm.plugin.finder.shopping.LivePanelHalfScreenListener;
import com.tencent.mm.plugin.finder.shopping.MiniProgramFullScreenStatusChangeListener;
import com.tencent.mm.plugin.finder.shopping.MiniProgramHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.a02;
import wq4.al2;
import wq4.ao1;
import wq4.ku1;
import wq4.w62;
import wq4.zk1;
import x52.nl;

/* loaded from: classes3.dex */
public final class d4 {

    /* renamed from: a */
    public static final d4 f334257a = new d4();

    public static /* synthetic */ void d(d4 d4Var, Context context, tb2.e eVar, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 2;
        }
        d4Var.c(context, eVar, i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object j(d4 d4Var, Context context, boolean z16, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        d4Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (z16) {
            h0Var.f292782d = qp2.c.a(qp2.f.f338740d, context, null, 0L, null, 14, null);
        }
        qp2.f fVar = (qp2.f) h0Var.f292782d;
        if (fVar != null) {
            fVar.a();
        }
        ma5.g gVarJ = new zk1().d().j();
        gVarJ.K(new w3(h0Var, rVar));
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static void k(d4 d4Var, Context context, tb2.e buContext, boolean z16, String finderUsername, al2 al2Var, boolean z17, Intent intent, int i16, Object obj) {
        al2 al2Var2 = (i16 & 16) != 0 ? null : al2Var;
        boolean z18 = (i16 & 32) != 0 ? false : z17;
        Intent intent2 = (i16 & 64) == 0 ? intent : null;
        d4Var.getClass();
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        if (intent2 == null) {
            intent2 = new Intent();
        }
        Intent intent3 = intent2;
        intent3.putExtra("report_scene", 0);
        if (z16) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(((zd2.v0) buContext.a(zd2.v0.class)).f444185n)) {
                intent3.putExtra("finder_username", "");
                intent3.putExtra("key_finder_object_Id", String.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
                intent3.putExtra("key_finder_object_nonce_id_key", ((zd2.x0) buContext.a(zd2.x0.class)).f444321u);
            } else {
                intent3.putExtra("finder_username", ((zd2.v0) buContext.a(zd2.v0.class)).f444185n);
            }
            intent3.putExtra("finder_read_feed_id", ((zd2.x0) buContext.a(zd2.x0.class)).f444313m);
            intent3.putExtra("finder_from_session_buffer", ((zd2.x0) buContext.a(zd2.x0.class)).f444322v);
            intent3.putExtra("finder_from_feed_id", ((zd2.x0) buContext.a(zd2.x0.class)).f444313m);
            if (((zd2.v0) buContext.a(zd2.v0.class)).x4().getInteger(2) == 3) {
                Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
                kotlin.jvm.internal.o.d(context2);
                intent3.putExtra("follow_participant_finder_username", np2.c.e(context2));
            }
        } else {
            if (z18) {
                intent3.putExtra("finder_read_feed_id", ((zd2.x0) buContext.a(zd2.x0.class)).f444313m);
                intent3.putExtra("finder_from_session_buffer", ((zd2.x0) buContext.a(zd2.x0.class)).f444322v);
                intent3.putExtra("finder_from_feed_id", ((zd2.x0) buContext.a(zd2.x0.class)).f444313m);
                if (((zd2.v0) buContext.a(zd2.v0.class)).x4().getInteger(2) == 3) {
                    Context context3 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
                    kotlin.jvm.internal.o.d(context3);
                    intent3.putExtra("follow_participant_finder_username", np2.c.e(context3));
                }
            }
            intent3.putExtra("finder_username", finderUsername);
        }
        intent3.putExtra("key_enter_profile_type", 11);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_feedid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
        jSONObject.put("liveid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        jSONObject.put("live_entersessionid", ((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        intent3.putExtra("key_aditional_client_udf_kv", jSONObject.toString());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("feedid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444313m));
        jSONObject2.put("liveid", ah0.v.t(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0)));
        jSONObject2.put("panel_sence", "5");
        jSONObject2.put("entersessionid", ah0.v.t(((yc2.p0) bv4.n0.c(yc2.p0.class)).ma(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0))));
        intent3.putExtra("key_aditional_client_udf_kv", jSONObject2.toString());
        if (al2Var2 != null) {
            String string = al2Var2.getString(1);
            String string2 = al2Var2.getString(2);
            if (!TextUtils.isEmpty(string)) {
                intent3.putExtra("key_context_id", string);
            }
            if (!TextUtils.isEmpty(string2)) {
                intent3.putExtra("key_click_tab_context_id", string2);
            }
        }
        if (context != null) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa.t5((dz0.pa) mVarC, context, intent3, 0L, null, 0, 0, false, 124, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.t(context, intent3);
        }
    }

    public static /* synthetic */ void n(d4 d4Var, Context context, tb2.e eVar, j11.w0 w0Var, boolean z16, ValueCallback valueCallback, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            valueCallback = null;
        }
        d4Var.m(context, eVar, w0Var, z16, valueCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r26, java.lang.String r28, long r29, int r31, int r32, int r33, java.lang.String r34, java.lang.String r35, android.content.Context r36, kotlin.coroutines.Continuation r37) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.d4.a(long, java.lang.String, long, int, int, int, java.lang.String, java.lang.String, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(Context context, tb2.e buContext, long j16) throws NumberFormatException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zContains = ((zd2.c6) buContext.a(zd2.c6.class)).f443673y.contains(Long.valueOf(j16));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "announceGotoShopping productId:" + j16 + ", haveBug:" + zContains, null);
        if (j16 == 0 || zContains) {
            return;
        }
        ((zd2.c6) buContext.a(zd2.c6.class)).f443673y.add(Long.valueOf(j16));
        f(context, buContext, rb2.j0.f343977y.a("", 10012, 0, ""), md2.j4.f304079a.m(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r9, tb2.e r10, int r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "buContext"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "closeMiniProgram,purpose:"
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r1 = ", shoppingInMiniProgram:"
            r0.append(r1)
            java.lang.Class<zd2.c6> r1 = zd2.c6.class
            androidx.lifecycle.c1 r2 = r10.a(r1)
            zd2.c6 r2 = (zd2.c6) r2
            boolean r2 = r2.B
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "FinderLiveAssistant2"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            androidx.lifecycle.c1 r10 = r10.a(r1)
            zd2.c6 r10 = (zd2.c6) r10
            boolean r10 = r10.B
            if (r10 == 0) goto Lb9
            java.util.HashMap r10 = xd2.n.f422703n
            r10.clear()
            android.content.Intent r10 = new android.content.Intent
            r10.<init>()
            java.lang.String r0 = "ACTIVITY_PURPOSE"
            r10.putExtra(r0, r11)
            r11 = 335544320(0x14000000, float:6.4623485E-27)
            r10.addFlags(r11)
            boolean r11 = r9 instanceof android.app.Activity
            if (r11 == 0) goto L72
            java.lang.Class<pp2.b8> r11 = pp2.b8.class
            bv4.m r11 = bv4.n0.c(r11)
            pp2.b8 r11 = (pp2.b8) r11
            r0 = r9
            android.app.Activity r0 = (android.app.Activity) r0
            com.tencent.mm.plugin.finder.service.l3 r11 = (com.tencent.mm.plugin.finder.service.l3) r11
            boolean r11 = r11.ga(r0)
            if (r11 == 0) goto L72
            zp2.v0 r11 = zp2.v0.f446720a
            oh5.g r11 = zp2.v0.f446733n
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            java.lang.Class r11 = (java.lang.Class) r11
            goto L7e
        L72:
            zp2.v0 r11 = zp2.v0.f446720a
            oh5.g r11 = zp2.v0.f446732m
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            java.lang.Class r11 = (java.lang.Class) r11
        L7e:
            r10.setClass(r9, r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r11.add(r10)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r1 = r11.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant2"
            java.lang.String r3 = "closeMiniProgram"
            java.lang.String r4 = "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;I)V"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "startActivity"
            java.lang.String r7 = "(Landroid/content/Intent;)V"
            r0 = r9
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r10 = 0
            java.lang.Object r10 = r11.get(r10)
            android.content.Intent r10 = (android.content.Intent) r10
            r9.startActivity(r10)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant2"
            java.lang.String r2 = "closeMiniProgram"
            java.lang.String r3 = "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;I)V"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.d4.c(android.content.Context, tb2.e, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Context context, tb2.e buContext, String str, int i16, int i17, String str2, String sendGiftTargetUserName, int i18, com.tencent.mm.protobuf.g gVar, int i19, tn tnVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(sendGiftTargetUserName, "sendGiftTargetUserName");
        if (!((zd2.v0) buContext.a(zd2.v0.class)).a4() && i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "enableGift:" + ((zd2.v0) buContext.a(zd2.v0.class)).a4() + ",rewardType:" + i18, null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1581, 70);
        String strE = np2.c.e(context);
        String strM = md2.j4.f304079a.m();
        g0Var.c(22129, 1, strM, "", 1, 1, 0, "");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ma5.g gVarJ = new rb2.v1(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) buContext.a(zd2.x0.class)).f444313m, str, i16, strE, i17, strM, str2, sendGiftTargetUserName, ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), ((zd2.x0) buContext.a(zd2.x0.class)).f444322v, i18, gVar, ((zd2.x0) buContext.a(zd2.x0.class)).f444314n, null, ph5.p0.f327427d, null, null, new s3(i17, tnVar, strM, context, i19, str, i16, str2)).j();
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Context context, tb2.e buContext, ku1 liveMsg, String clientMsgId, rb2.h0 h0Var) throws NumberFormatException {
        al2 al2Var;
        long j16;
        String strR;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(clientMsgId, "clientMsgId");
        d05.z zVar = d05.z.f207384a;
        boolean z16 = context instanceof AppCompatActivity;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        al2 al2VarJ3 = ((jz) ((pp2.k9) zVar.a(appCompatActivity).c(pp2.k9.class))).J3();
        md2.k4.f304092a.a(clientMsgId, buContext);
        long j17 = ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0);
        byte[] bArr = ((zd2.x0) buContext.a(zd2.x0.class)).f444314n;
        long j18 = ((zd2.x0) buContext.a(zd2.x0.class)).f444313m;
        String str2 = ((zd2.x0) buContext.a(zd2.x0.class)).f444321u;
        String strE = np2.c.e(context);
        vh0.e eVarA = sh0.w.f356154a.a();
        String str3 = eVarA != null ? eVarA.B : null;
        a02 a02Var = new a02();
        if (z16) {
            a02Var.set(0, ((jz) ((pp2.k9) zVar.a(appCompatActivity).c(pp2.k9.class))).f126838r);
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            a02Var.set(1, strYa);
            al2Var = al2VarJ3;
            a02Var.set(2, Long.valueOf(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p));
            String str4 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434238z1;
            if (str4 != null) {
                j16 = j18;
                strR = wk5.i0.r(str4, ",", ";", false);
            } else {
                j16 = j18;
                strR = "";
            }
            a02Var.set(4, strR);
            a02Var.set(3, Long.valueOf(System.currentTimeMillis()));
            String str5 = ((jz) ((pp2.k9) zVar.a(appCompatActivity).c(pp2.k9.class))).f126840s;
            boolean z17 = str5 == null || str5.length() == 0;
            d4 d4Var = f334257a;
            a02Var.set(5, z17 ? d4Var.g(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "exposeType") : d4Var.g(str5, "exposeType"));
            String str6 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434209i;
            yc2.m1 m1Var = yc2.m1.f434097d;
            if (kotlin.jvm.internal.o.b(str6, "temp_6") && kotlin.jvm.internal.o.b(((mz.o) ((nz.s) bv4.n0.c(nz.s.class))).aa(), "111")) {
                str = "temp_7";
            } else {
                ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                str = ex1.a.f224471n;
                if (str == null) {
                    str = "";
                }
            }
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            a02Var.set(8, Long.valueOf(h4Var.e(str, h4Var.I.f434696d)));
            a02Var.set(7, d4Var.g(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "enter_immerse_type"));
            a02Var.set(19, str);
            tb2.e eVar = tb2.e.f363001m;
            long j19 = 0;
            a02Var.set(9, Long.valueOf(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444311h : 0L));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "FinderLiveCommentScene get " + a02Var.getString(19) + " when genLiveReportObj2", null);
            try {
                if (wk5.n0.I(str, "temp_", 0, false, 6, null) != -1) {
                    j19 = Long.parseLong(wk5.i0.r(str, "temp_", "", false));
                }
                a02Var.set(6, Long.valueOf(j19));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAssistant2", "genLiveReportObj err:" + e16.getMessage(), null);
            }
            ((wd2.e6) d05.z.f207384a.a(appCompatActivity).a(wd2.e6.class)).E3(a02Var);
        } else {
            al2Var = al2VarJ3;
            j16 = j18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "enter_icon_type :" + a02Var.getLong(8) + " chnl_enter_immerse_type: " + a02Var.getString(7) + " chnl_expose_type: " + a02Var.getString(5), null);
        ma5.g gVarJ = new rb2.j0(j17, bArr, j16, str2, strE, al2Var, liveMsg, clientMsgId, str3, a02Var).j();
        gVarJ.K(new t3(h0Var, context, buContext));
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
    }

    public final String g(String jsonVal, String field) {
        kotlin.jvm.internal.o.g(jsonVal, "jsonVal");
        kotlin.jvm.internal.o.g(field, "field");
        if (jsonVal.length() == 0) {
            return "";
        }
        if (field.length() == 0) {
            return "";
        }
        try {
            String strOptString = new JSONObject(wk5.i0.r(jsonVal, ";", ",", false)).optString(field);
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            return strOptString;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", String.valueOf(e16.getMessage()), null);
            return "";
        }
    }

    public final Object h(MMActivity activity, tb2.e eVar, boolean z16, boolean z17, long j16, long j17, String str, byte[] bArr, String str2, String str3, int i16, String str4, Boolean bool, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        int i17 = z16 ? z17 ? 1 : 2 : 0;
        kotlin.jvm.internal.o.g(activity, "activity");
        rb2.y0 y0Var = new rb2.y0(j16, j17, str, bArr, i17, np2.c.e(activity), str2, str3, null, i16, ((jz) ((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class))).J3(), str4, 256, null);
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            qp2.j.r(y0Var, activity, null, 0L, 6, null);
        }
        ma5.g gVarJ = y0Var.j();
        gVarJ.K(new u3(str3, eVar, nVar));
        gVarJ.m(activity);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(android.content.Context r20, wq4.oj1 r21, wq4.um r22, boolean r23, kotlin.coroutines.Continuation r24) {
        /*
            r19 = this;
            r0 = r21
            r1 = r24
            boolean r2 = r1 instanceof qb2.x3
            if (r2 == 0) goto L19
            r2 = r1
            qb2.x3 r2 = (qb2.x3) r2
            int r3 = r2.f335100f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L19
            int r3 = r3 - r4
            r2.f335100f = r3
            r3 = r19
            goto L20
        L19:
            qb2.x3 r2 = new qb2.x3
            r3 = r19
            r2.<init>(r3, r1)
        L20:
            r8 = r2
            java.lang.Object r1 = r8.f335098d
            uh5.a r2 = uh5.a.f373049d
            int r4 = r8.f335100f
            r11 = 0
            r5 = 1
            if (r4 == 0) goto L3b
            if (r4 != r5) goto L33
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: ch0.j -> L31
            goto L68
        L31:
            r0 = move-exception
            goto L70
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = 7
            r4 = r22
            r0.set(r1, r4)     // Catch: ch0.j -> L31
            i62.e r4 = new i62.e     // Catch: ch0.j -> L31
            r1 = 4
            r4.<init>(r1, r0, r11)     // Catch: ch0.j -> L31
            if (r23 == 0) goto L59
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r12 = r4
            r13 = r20
            qp2.j.r(r12, r13, r14, r15, r17, r18)     // Catch: ch0.j -> L31
        L59:
            r0 = 0
            r7 = 0
            r9 = 3
            r10 = 0
            r8.f335100f = r5     // Catch: ch0.j -> L31
            r5 = r0
            java.lang.Object r0 = ch0.h.a(r4, r5, r7, r8, r9, r10)     // Catch: ch0.j -> L31
            if (r0 != r2) goto L68
            return r2
        L68:
            oh5.l r0 = new oh5.l     // Catch: ch0.j -> L31
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: ch0.j -> L31
            r0.<init>(r1, r11)     // Catch: ch0.j -> L31
            return r0
        L70:
            oh5.l r1 = new oh5.l
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.d4.l(android.content.Context, wq4.oj1, wq4.um, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void m(Context context, tb2.e buContext, j11.w0 bundle, boolean z16, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "open fullscreen miniPro appId:" + bundle.f275952b + ",patch:" + bundle.f275960f + ",luanchFromApp:" + z16 + ",is test:" + md2.j4.f304079a.x(), null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(bundle.f275952b)) {
            return;
        }
        zd2.c6 c6Var = (zd2.c6) buContext.a(zd2.c6.class);
        String appId = bundle.f275952b;
        kotlin.jvm.internal.o.f(appId, "appId");
        c6Var.A = appId;
        bundle.H = h21.f3.OPAQUE;
        nc ncVar = nc.f334681a;
        bundle.K = new uk2.l2(buContext, new MiniProgramFullScreenStatusChangeListener(nc.f334687d));
        p(context, buContext, bundle, z16, valueCallback);
    }

    public final void o(Context context, tb2.e buContext, j11.w0 bundle, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        HalfScreenConfig halfScreenConfig;
        String str;
        uk2.g2 g2Var;
        HalfScreenConfig.ShareActionConfig shareActionConfig;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        StringBuilder sb6 = new StringBuilder("open halfscreen miniPro appId:");
        sb6.append(bundle.f275952b);
        sb6.append(",patch:");
        sb6.append(bundle.f275960f);
        sb6.append(",is test:");
        sb6.append(md2.j4.f304079a.x());
        sb6.append(",halfScreenConfig is null:");
        sb6.append(bundle.G == null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(bundle.f275952b) || com.tencent.mm.sdk.platformtools.x8.K0(bundle.f275960f)) {
            return;
        }
        HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = new HalfScreenConfig.BackgroundShapeConfig(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.z_), true, true, false, false, 24, null);
        String name = context.getClass().getName();
        h21.z1 z1Var = h21.z1.f258424d;
        HalfScreenConfig.CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(name, z1Var);
        float f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        if (com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        }
        int iN = (int) ((nl.f420402a.n() / 100.0f) * f16);
        j11.p0 p0Var = bundle.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        boolean z16 = geVar != null ? geVar.f334411s : false;
        ge geVar2 = p0Var instanceof ge ? (ge) p0Var : null;
        boolean z17 = geVar2 != null ? geVar2.f334412t : false;
        ge geVar3 = p0Var instanceof ge ? (ge) p0Var : null;
        boolean z18 = geVar3 != null ? geVar3.f334406n : false;
        WeAppHalfScreenStatusChangeListener miniProgramHalfScreenStatusChangeListener = bundle.G.f72945p;
        if (!(miniProgramHalfScreenStatusChangeListener instanceof LivePanelHalfScreenListener)) {
            miniProgramHalfScreenStatusChangeListener = new MiniProgramHalfScreenStatusChangeListener(k0Var, false);
        }
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = miniProgramHalfScreenStatusChangeListener;
        HalfScreenConfig halfScreenConfig2 = bundle.G;
        if (halfScreenConfig2 == null || kotlin.jvm.internal.o.b(halfScreenConfig2, HalfScreenConfig.Y)) {
            halfScreenConfig = new HalfScreenConfig(true, iN, z1Var, true, backgroundShapeConfig, true, closeWhenClickEmptyAreaConfig, h21.a2.f258101e, z16, true, weAppHalfScreenStatusChangeListener, null, false, false, null, true, 0, null, 0, 0, 0, false, false, false, null, false, null, (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.d1), false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -134256640, 2047, null);
        } else {
            HalfScreenConfig halfScreenConfig3 = bundle.G;
            if (halfScreenConfig3 != null) {
                com.tencent.mm.plugin.appbrand.config.k kVarE = halfScreenConfig3.e();
                kVarE.f73098a = true;
                kVarE.f73104g = true;
                kVarE.f73106i = backgroundShapeConfig;
                kVarE.f73107j = true;
                kVarE.f73105h = closeWhenClickEmptyAreaConfig;
                kVarE.f73109l = z16;
                kVarE.f73110m = z17;
                kVarE.f73112o = weAppHalfScreenStatusChangeListener;
                kVarE.B = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.d1);
                kVarE.C = z18 && z16 && !z17;
                kVarE.f73116s = true;
                halfScreenConfig = kVarE.a();
            } else {
                halfScreenConfig = null;
            }
        }
        bundle.G = halfScreenConfig;
        md2.w wVar = md2.w.f304256a;
        String str2 = ((zd2.v0) buContext.a(zd2.v0.class)).f444185n;
        HalfScreenConfig halfScreenConfig4 = bundle.G;
        if (halfScreenConfig4 == null || (shareActionConfig = halfScreenConfig4.f72952w) == null || (str = shareActionConfig.f72970e) == null) {
            str = "";
        }
        wVar.a(str2, str, bundle);
        zd2.c6 c6Var = (zd2.c6) buContext.a(zd2.c6.class);
        String appId = bundle.f275952b;
        kotlin.jvm.internal.o.f(appId, "appId");
        c6Var.A = appId;
        ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).da(bundle);
        if (k0Var != null) {
            String appId2 = bundle.f275952b;
            kotlin.jvm.internal.o.f(appId2, "appId");
            g2Var = new uk2.g2(k0Var, appId2);
        } else {
            g2Var = null;
        }
        p(context, buContext, bundle, true, g2Var);
    }

    public final void p(Context context, tb2.e liveData, j11.w0 bundle, boolean z16, ValueCallback valueCallback) {
        Class<?> cls;
        xd2.m mVarC;
        LiveConfig liveConfig;
        xd2.m mVarC2;
        LiveConfig liveConfig2;
        xd2.m mVarC3;
        LiveConfig liveConfig3;
        tb2.e eVar;
        MiniProgramHalfScreenStatusChangeListener miniProgramHalfScreenStatusChangeListener;
        String string;
        Object obj;
        ao1 ao1Var;
        w62 w62Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        if (z16) {
            int i16 = (!com.tencent.mm.sdk.platformtools.x8.K0(((zd2.c6) liveData.a(zd2.c6.class)).A) || com.tencent.mm.sdk.platformtools.x8.K0(bundle.f275952b)) ? 0 : 1;
            j11.p0 p0Var = bundle.f275965i;
            ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
            if (!uk2.e2.f373658d || (ao1Var = ((zd2.c6) liveData.a(zd2.c6.class)).f443651n) == null || (w62Var = (w62) ao1Var.getCustom(5)) == null || (string = w62Var.getString(0)) == null) {
                string = "";
            }
            if (((pp2.j9) bv4.n0.c(pp2.j9.class)) != null) {
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                int i17 = geVar != null ? geVar.f334408p : 0;
                if (geVar == null || (obj = geVar.f334409q) == null) {
                    obj = "";
                }
                String strValueOf = String.valueOf(obj);
                String str = bundle.f275952b;
                if (str == null) {
                    str = "";
                }
                int i18 = bundle.f275967k;
                boolean z17 = uk2.e2.f373656b;
                boolean z18 = uk2.e2.f373657c;
                String liveid = String.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0));
                String finderid = np2.c.e(context);
                String sessionid = String.valueOf(((zd2.v0) liveData.a(zd2.v0.class)).f444144f2);
                kotlin.jvm.internal.o.g(liveid, "liveid");
                kotlin.jvm.internal.o.g(finderid, "finderid");
                kotlin.jvm.internal.o.g(sessionid, "sessionid");
                FinderLiveOpenWxaShopReportStruct finderLiveOpenWxaShopReportStruct = new FinderLiveOpenWxaShopReportStruct();
                finderLiveOpenWxaShopReportStruct.f54385i = i18;
                finderLiveOpenWxaShopReportStruct.f54380d = i16;
                finderLiveOpenWxaShopReportStruct.f54381e = i17;
                finderLiveOpenWxaShopReportStruct.f54395s = finderLiveOpenWxaShopReportStruct.b("clickId", strValueOf, true);
                finderLiveOpenWxaShopReportStruct.f54382f = finderLiveOpenWxaShopReportStruct.b("appId", str, true);
                finderLiveOpenWxaShopReportStruct.f54383g = 0L;
                finderLiveOpenWxaShopReportStruct.f54387k = finderLiveOpenWxaShopReportStruct.b("preWarmPath", string, true);
                finderLiveOpenWxaShopReportStruct.f54388l = z17 ? 1 : 0;
                finderLiveOpenWxaShopReportStruct.f54389m = z18 ? 1 : 0;
                finderLiveOpenWxaShopReportStruct.f54390n = finderLiveOpenWxaShopReportStruct.b("liveId", liveid, true);
                finderLiveOpenWxaShopReportStruct.f54391o = finderLiveOpenWxaShopReportStruct.b("finderId", finderid, true);
                finderLiveOpenWxaShopReportStruct.f54392p = finderLiveOpenWxaShopReportStruct.b("shopwindowId", "", true);
                finderLiveOpenWxaShopReportStruct.f54393q = finderLiveOpenWxaShopReportStruct.b("sessionId", sessionid, true);
                finderLiveOpenWxaShopReportStruct.f54384h = 10;
                finderLiveOpenWxaShopReportStruct.f54386j = finderLiveOpenWxaShopReportStruct.b("networkType", String.valueOf(gg5.z.a(context2)), true);
                finderLiveOpenWxaShopReportStruct.f54394r = nt0.kc.c();
                finderLiveOpenWxaShopReportStruct.k();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramReportHelper", "luanch from mini program!", null);
        }
        bundle.f275954c = md2.j4.f304079a.x();
        if (bundle.f275971o == null) {
            bundle.f275971o = valueCallback;
        }
        bundle.f275973q = 1000;
        int iHashCode = bundle.hashCode();
        bundle.L = true;
        j11.z0 l2Var = bundle.K;
        if (l2Var == null) {
            WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = bundle.G.f72945p;
            if (weAppHalfScreenStatusChangeListener instanceof MiniProgramHalfScreenStatusChangeListener) {
                miniProgramHalfScreenStatusChangeListener = (MiniProgramHalfScreenStatusChangeListener) weAppHalfScreenStatusChangeListener;
                eVar = liveData;
            } else {
                eVar = liveData;
                miniProgramHalfScreenStatusChangeListener = null;
            }
            l2Var = new uk2.l2(eVar, miniProgramHalfScreenStatusChangeListener);
        }
        bundle.K = l2Var;
        xd2.n.f422703n.put(Integer.valueOf(iHashCode), bundle);
        xd2.n nVar = nc.D;
        String str2 = (nVar == null || (mVarC3 = nVar.c()) == null || (liveConfig3 = mVarC3.f422690d) == null) ? null : liveConfig3.G;
        xd2.n nVar2 = nc.D;
        String str3 = (nVar2 == null || (mVarC2 = nVar2.c()) == null || (liveConfig2 = mVarC2.f422690d) == null) ? null : liveConfig2.f64538J;
        xd2.n nVar3 = nc.D;
        Integer numValueOf = (nVar3 == null || (mVarC = nVar3.c()) == null || (liveConfig = mVarC.f422690d) == null) ? null : Integer.valueOf(liveConfig.I);
        if (numValueOf != null && numValueOf.intValue() == 1) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(bundle.f275952b, new WCPaySessionInfoRecorder$JsApiPayInfo(kotlin.jvm.internal.o.b(str3, rg0.j1.b().k()) ? str2 : str3, str2, 0, "", ""));
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(bundle.f275952b, new WCPaySessionInfoRecorder$JsApiPayInfo(str2, ""));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "launchMiniProgram,key:" + iHashCode + ",fromUsername:" + str2 + ",toUsername:" + str3 + ",fromShareSceneNew:" + numValueOf, null);
        Intent intent = new Intent();
        intent.putExtra("ACTIVITY_PURPOSE", 1);
        intent.putExtra("LUANCH_KEY", iHashCode);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, -1);
        intent.putExtra("MMActivity.OverrideExitAnimation", -1);
        intent.addFlags(67108864);
        md2.k4 k4Var = md2.k4.f304092a;
        if (((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).Ca(context)) {
            zp2.v0 v0Var = zp2.v0.f446720a;
            cls = (Class) ((oh5.n) zp2.v0.f446733n).getValue();
        } else {
            zp2.v0 v0Var2 = zp2.v0.f446720a;
            cls = (Class) ((oh5.n) zp2.v0.f446732m).getValue();
        }
        intent.setClass(context, cls);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant2", com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME, "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/appbrand/api/WeAppOpenBundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant2", com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME, "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/appbrand/api/WeAppOpenBundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(wq4.v61 r14, tb2.e r15) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.d4.q(wq4.v61, tb2.e):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(android.content.Context r18, z52.h r19, wq4.s56 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.d4.r(android.content.Context, z52.h, wq4.s56, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
