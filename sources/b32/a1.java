package b32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Pair;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.ui.FinderCollectionUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderHalfJumpEmptyUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoHalfFeedUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderHorizontalVideoNewFormUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveOperationUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderPaidCollectionUI;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordListParcelable;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.na;
import dz0.w6;
import fk2.q2;
import g32.w3;
import gf5.l30;
import gf5.m30;
import gf5.sl;
import gf5.u30;
import gl.d4;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import nr3.u4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.b8;
import pp2.f5;
import pp2.h9;
import pp2.m4;
import pp2.m9;
import pp2.qa;
import qb2.nc;
import r90.q4;
import tw4.g4;
import tw4.u7;
import urgen.ur_54A4.UR_6075;
import v52.y4;
import wq4.a72;
import wq4.ag2;
import wq4.al2;
import wq4.ew0;
import wq4.jp1;
import wq4.kr2;
import wq4.ku2;
import wq4.nu0;
import wq4.om2;
import wq4.ss0;
import wq4.tf1;
import wq4.th1;
import wq4.uz1;
import wq4.vl2;
import wq4.yw3;
import y42.t2;
import yc2.f3;

/* loaded from: classes2.dex */
public final class a1 implements m9 {

    /* renamed from: a */
    public static final a1 f11528a = new a1();

    /* renamed from: b */
    public static Pair f11529b;

    public static void K(a1 a1Var, lf0.g gVar, Context context, m4 m4Var, m4 m4Var2, int i16, Object obj) {
        a1Var.getClass();
        String strOptString = gVar.optString(d4.COL_USERNAME);
        String strOptString2 = gVar.optString("fromUsername");
        String strOptString3 = gVar.optString("nickname");
        String strOptString4 = gVar.optString("headUrl");
        String strOptString5 = gVar.optString("signature");
        String strOptString6 = gVar.optString("liveContactExtInfo");
        lf0.e eVarF = gVar.f("badgeInfo");
        boolean zOptBoolean = gVar.optBoolean("isDarkMode");
        int iOptInt = gVar.optInt("liveIdentity", 0);
        String strOptString7 = gVar.optString("liveId", "");
        String strOptString8 = gVar.optString("objectId", "");
        th1 th1Var = new th1();
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(strOptString);
        finderContact.setHeadUrl(strOptString4);
        finderContact.setSignature(strOptString5);
        finderContact.setNickname(strOptString3);
        th1Var.set(0, finderContact);
        th1Var.set(7, Integer.valueOf(iOptInt));
        if ((eVarF != null ? eVarF.length() : 0) > 0) {
            lf0.g jSONObject = eVarF != null ? eVarF.getJSONObject(0) : null;
            if (jSONObject != null) {
                LinkedList list = th1Var.getList(11);
                tf1 tf1Var = new tf1();
                tf1Var.set(0, Integer.valueOf(jSONObject.optInt("badgeType")));
                tf1Var.set(2, Integer.valueOf(jSONObject.optInt("badgeLevel")));
                tf1Var.set(4, jSONObject.optString("badgeName"));
                list.add(tf1Var);
            }
        }
        kotlin.jvm.internal.o.d(strOptString6);
        byte[] bytes = strOptString6.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        th1Var.set(9, ah0.b0.h(bytes));
        kotlin.jvm.internal.o.d(strOptString7);
        kotlin.jvm.internal.o.d(strOptString8);
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.d(strOptString2);
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        if (activity != null) {
            Intent intent = new Intent();
            intent.setClass(activity, FinderHalfJumpEmptyUI.class);
            intent.putExtra("isDarkMode", zOptBoolean);
            intent.putExtra("liveContact", th1Var.toByteArray());
            intent.putExtra("fromUsername", strOptString2);
            intent.putExtra("liveId", strOptString7);
            intent.putExtra("objectId", strOptString8);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            Activity activity2 = activity;
            ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "openFinderLiveMemberProfileWidget", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;ZLjava/lang/String;Lcom/tencent/mm/feature/finder/live/api/IFinderLiveFeatureService$LiveParam;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Lcom/tencent/mm/plugin/findersdk/api/ICallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity2, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "openFinderLiveMemberProfileWidget", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;ZLjava/lang/String;Lcom/tencent/mm/feature/finder/live/api/IFinderLiveFeatureService$LiveParam;Lcom/tencent/mm/plugin/findersdk/api/ICallback;Lcom/tencent/mm/plugin/findersdk/api/ICallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public static void L(a1 a1Var, lf0.g gVar, Context context, m4 m4Var, String str, int i16, Object obj) {
        a1Var.getClass();
        int iOptInt = gVar.optInt("requestScene");
        boolean zOptBoolean = gVar.optBoolean("useDarkStyle");
        int iOptInt2 = gVar.optInt("selectTabId");
        int iOptInt3 = gVar.optInt("selectSecondTabId");
        String strOptString = gVar.optString("byPass");
        int iOptInt4 = gVar.optInt("entryScene");
        String strOptString2 = gVar.optString("feedID");
        String strOptString3 = gVar.optString("nonceID");
        String strOptString4 = gVar.optString("pageTitle");
        kotlin.jvm.internal.o.d(strOptString);
        kotlin.jvm.internal.o.d(strOptString2);
        kotlin.jvm.internal.o.d(strOptString3);
        kotlin.jvm.internal.o.d(strOptString4);
        a1Var.M(context, iOptInt, zOptBoolean, iOptInt2, iOptInt3, strOptString, iOptInt4, strOptString2, strOptString3, strOptString4);
        if (m4Var != null) {
            m4Var.a(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void O(b32.a1 r16, lf0.g r17, android.content.Context r18, pp2.m4 r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.O(b32.a1, lf0.g, android.content.Context, pp2.m4, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(b32.a1 r1, android.content.Context r2, int r3, java.lang.String r4) throws android.content.res.Resources.NotFoundException {
        /*
            r1.getClass()
            r1 = -4036(0xfffffffffffff03c, float:NaN)
            java.lang.String r0 = "getString(...)"
            if (r3 == r1) goto L36
            r1 = -4033(0xfffffffffffff03f, float:NaN)
            if (r3 == r1) goto L25
            r1 = -4011(0xfffffffffffff055, float:NaN)
            if (r3 == r1) goto L14
            java.lang.String r1 = ""
            goto L47
        L14:
            if (r4 != 0) goto L46
            android.content.res.Resources r1 = r2.getResources()
            r3 = 2131762399(0x7f101cdf, float:1.9155874E38)
            java.lang.String r4 = r1.getString(r3)
            kotlin.jvm.internal.o.f(r4, r0)
            goto L46
        L25:
            if (r4 != 0) goto L46
            android.content.res.Resources r1 = r2.getResources()
            r3 = 2131762531(0x7f101d63, float:1.9156142E38)
            java.lang.String r4 = r1.getString(r3)
            kotlin.jvm.internal.o.f(r4, r0)
            goto L46
        L36:
            if (r4 != 0) goto L46
            android.content.res.Resources r1 = r2.getResources()
            r3 = 2131767882(0x7f10324a, float:1.9166995E38)
            java.lang.String r4 = r1.getString(r3)
            kotlin.jvm.internal.o.f(r4, r0)
        L46:
            r1 = r4
        L47:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L5b
            android.content.res.Resources r1 = r2.getResources()
            r3 = 2131762127(0x7f101bcf, float:1.9155322E38)
            java.lang.String r1 = r1.getString(r3)
            kotlin.jvm.internal.o.f(r1, r0)
        L5b:
            r3 = 0
            android.widget.Toast r1 = tw4.u7.makeText(r2, r1, r3)
            r1.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.g(b32.a1, android.content.Context, int, java.lang.String):void");
    }

    public void A(Context context, String str, m4 m4Var) {
        String str2;
        Context context2 = context;
        kotlin.jvm.internal.o.g(context2, "context");
        lf0.g gVarA = new lf0.g(str).a("extInfo");
        String strOptString = gVarA.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        int iOptInt = gVarA.optInt("topicType");
        String strOptString2 = gVarA.optString("poiClassifyId");
        double dOptDouble = gVarA.optDouble("longitude");
        double dOptDouble2 = gVarA.optDouble("latitude");
        String strOptString3 = gVarA.optString("eventEncryptedTopicId");
        int iOptInt2 = gVarA.optInt("entryScene");
        String strOptString4 = gVarA.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO);
        String strOptString5 = gVarA.optString("clientKVReportInfo");
        int iOptInt3 = gVarA.optInt("KEY_JSAPI_SOURCE_TYPE", 0);
        String strOptString6 = gVarA.optString("sourceBuffer", "");
        if (iOptInt == 7) {
            if (TextUtils.isEmpty(strOptString3) || m4Var == null) {
                str2 = "";
            } else {
                com.tencent.mm.plugin.finder.assist.m0 m0Var = com.tencent.mm.plugin.finder.assist.m0.f96895b;
                m0Var.getClass();
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                m0Var.f96855a.put(string, m4Var);
                str2 = string;
            }
            if (!(context2 instanceof Activity)) {
                context2 = w1.f97146a.b();
            }
            Context context3 = context2;
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((com.tencent.mm.plugin.finder.assist.j0) mVarC).ga(context3, strOptString3, strOptString, "", iOptInt2, strOptString4, str2, strOptString5, iOptInt3, strOptString6);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_topic_title", strOptString);
        intent.putExtra("key_topic_type", iOptInt);
        intent.putExtra("KEY_JSAPI_SOURCE_TYPE", iOptInt3);
        intent.putExtra("KEY_JSAPI_SOURCE_BUFFER", strOptString6);
        a72 a72Var = new a72();
        a72Var.set(5, strOptString2);
        a72Var.set(0, Float.valueOf((float) dOptDouble));
        a72Var.set(1, Float.valueOf((float) dOptDouble2));
        try {
            intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
        } catch (IOException unused) {
            m2.e("FinderRouterApi", "location toByteArray exception", null);
        }
        if (36 == iOptInt2) {
            String str3 = fk2.p0.f230541a;
            if (!(str3 == null || str3.length() == 0)) {
                intent.putExtra("key_context_id", str3);
                intent.putExtra("KEY_IGNORE_REPORT_INIT", true);
            }
        }
        if (T()) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).jh(context2, intent);
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e8  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B(android.content.Context r26, java.lang.String r27, pp2.m4 r28, di5.l r29) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.B(android.content.Context, java.lang.String, pp2.m4, di5.l):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void C(Context context, boolean z16, String str, m4 m4Var, m4 m4Var2, m4 m4Var3) {
        s00.s0 s0Var;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            lf0.g gVarA = new lf0.g(str).a("extInfo");
            String string = gVarA.getString("action");
            String strOptString = gVarA.optString("sourceId", "");
            m2.j("FinderRouterApi", "enterFinderUIFromMiniApp json = " + str + ", appid:" + strOptString, null);
            gVarA.o("KEY_JSAPI_SOURCE_TYPE", 1);
            if (!kotlin.jvm.internal.o.b(string, "openFinderLive") && !kotlin.jvm.internal.o.b(string, "autoOpenFinderLive") && context.getResources().getConfiguration().orientation != 1 && (s0Var = (s00.s0) bv4.n0.c(s00.s0.class)) != null) {
                ((com.tencent.mm.feature.finder.live.o1) s0Var).aa();
            }
            if (string != null) {
                switch (string.hashCode()) {
                    case -1167465866:
                        if (!string.equals("openChannelsRewardedVideoAd")) {
                            break;
                        } else {
                            H(context, gVarA, m4Var, m4Var2);
                            return;
                        }
                    case -1160307446:
                        if (!string.equals("openFinderMultiMoreLive")) {
                            break;
                        } else {
                            L(this, gVarA, context, m4Var, null, 8, null);
                            return;
                        }
                    case -412058418:
                        if (!string.equals("openFinderFeed")) {
                            break;
                        } else if (!((w6) ((f5) bv4.n0.c(f5.class))).ef()) {
                            kotlin.jvm.internal.o.d(strOptString);
                            m9.b(this, gVarA, context, m4Var, strOptString, true, m4Var3, null, 64, null);
                            return;
                        } else {
                            i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
                            i0 i0Var = new i0(gVarA, context, m4Var, strOptString, m4Var3);
                            ((h90.z0) u0Var).getClass();
                            yp3.k0.h(context, 34359738368L, null, i0Var, 3);
                            return;
                        }
                    case -411875300:
                        if (!string.equals("openFinderLive")) {
                            break;
                        } else {
                            j0 j0Var = new j0(m4Var2);
                            k0 k0Var = new k0(m4Var);
                            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
                            kotlin.jvm.internal.o.d(strOptString);
                            ((v4) x0Var).Me(gVarA, z16, j0Var, k0Var, strOptString);
                            return;
                        }
                    case 50881657:
                        if (!string.equals(com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME)) {
                            break;
                        } else {
                            kotlin.jvm.internal.o.d(strOptString);
                            N(gVarA, context, m4Var, strOptString);
                            return;
                        }
                    case 819909547:
                        if (!string.equals("autoOpenFinderLive")) {
                            break;
                        } else {
                            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ga(gVarA, "", context, m4Var, m4Var2);
                            return;
                        }
                    case 1303658160:
                        if (!string.equals(com.tencent.mm.plugin.appbrand.jsapi.channels.x.NAME)) {
                            break;
                        } else {
                            Q(gVarA, context, m4Var, m4Var2);
                            return;
                        }
                    case 1950532136:
                        if (!string.equals(com.tencent.mm.plugin.appbrand.jsapi.channels.e0.NAME)) {
                            break;
                        } else {
                            P(gVarA, context, m4Var, m4Var2);
                            return;
                        }
                }
            }
            m2.j("FinderRouterApi", "unKnow action:" + string, null);
            if (m4Var2 != null) {
                m4Var2.a(-1000);
            }
        } catch (Throwable th6) {
            m2.n("FinderRouterApi", th6, "enterFinderUI exception", new Object[0]);
            if (m4Var2 != null) {
                m4Var2.a(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR));
            }
        }
    }

    public void D(Context context, int i16, long j16, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof Activity)) {
            context = w1.f97146a.b();
        }
        if (intent == null) {
            intent = new Intent();
        }
        m2.j("FinderRouterApi", "OpenFinderTemplateViewTask context:" + context, null);
        intent.putExtra("key_activity_id", j16);
        intent.putExtra("key_entrance_source_type", i16);
        m2.j("FinderRouterApi", "JsEnterTemplateCollectionUI :" + j16 + " sourceType:" + i16, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yg(context, intent);
    }

    public final String E(int i16, int i17, int i18, Intent intent) {
        return ((w6) ((f5) bv4.n0.c(f5.class))).Rb(i16, i17, i18, intent);
    }

    public void F(Context context, String appId, String page, String query, String defaultUrl) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(defaultUrl, "defaultUrl");
        t2 t2Var = t2.f429717a;
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        yw3 yw3Var = new yw3();
        yw3Var.set(0, appId);
        yw3Var.set(2, query);
        yw3Var.set(1, page);
        yw3Var.set(3, defaultUrl);
        finderJumpInfo.setLite_app_info(yw3Var);
        t2.I(t2Var, context, new y42.l0(finderJumpInfo), null, null, null, 28, null);
    }

    public boolean G(Context context, Bundle bundle, boolean z16, di5.l lVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        String string = bundle.getString("appId");
        m2.j("FinderRouterApi", "lite_app appId: " + string, null);
        boolean z17 = true;
        if ((string == null || string.length() == 0) || (z16 && !((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc(string))) {
            z17 = false;
        }
        if (z17) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(context, bundle, true, false, new m0(lVar));
        }
        return z17;
    }

    public void H(Context context, JSONObject extInfo, m4 m4Var, m4 m4Var2) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        String strOptString = extInfo.optString("feedId");
        String strOptString2 = extInfo.optString("nonceId");
        int iOptInt = extInfo.optInt("shareScene", 0);
        String strOptString3 = extInfo.optString("sessionId", "");
        String strOptString4 = extInfo.optString("reportExtraInfo", "");
        int iOptInt2 = extInfo.optInt("entryScene", 0);
        int iOptInt3 = extInfo.optInt("adJSAPIType", 0);
        String strOptString5 = extInfo.optString("userName", "");
        wl2.p.f393432a = m4Var;
        int iB = xp2.d.f425846a.b("entrance");
        if (iB != 0) {
            if (m4Var2 != null) {
                m4Var2.a(Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND));
            }
            m2.j("FinderRouterApi", "[openChannelsRewardedVideoAd] spamAction:" + iB + ' ', null);
            return;
        }
        int iA = pp2.r.a(iOptInt);
        if (iA != -1) {
            iOptInt2 = iA;
        } else if (iOptInt2 == 0) {
            iOptInt2 = 15;
        }
        int i16 = j42.k.h(strOptString4) ? 4 : 2;
        if (iOptInt3 == 1) {
            ux1.o.f376758a.f(strOptString4, strOptString5);
            Intent intent = new Intent();
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(iOptInt2, i16, 104, intent);
            bv4.m mVarC = bv4.n0.c(q4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            SnsMethodCalculate.markStartTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.feature.sns.SnsFinderService");
            u4.f(intent, context, strOptString5, strOptString2, strOptString, strOptString4, -1);
            SnsMethodCalculate.markEndTimeMs("doJumpFinderFeedsDetailUI", "com.tencent.mm.feature.sns.SnsFinderService");
            return;
        }
        ku2 ku2Var = new ku2();
        ku2Var.set(0, strOptString);
        ku2Var.set(1, strOptString2);
        ku2Var.set(2, extInfo.optString("finderUserName"));
        ku2Var.set(3, extInfo.optString("expReportLink"));
        ku2Var.set(4, extInfo.optString("clkReportLink"));
        JSONObject jSONObjectOptJSONObject = extInfo.optJSONObject("reportInfo");
        if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.toString()) == null) {
            string = new JSONObject().toString();
        }
        ku2Var.set(5, string);
        JSONObject jSONObjectOptJSONObject2 = extInfo.optJSONObject("clickPosMap");
        if (jSONObjectOptJSONObject2 == null || (string2 = jSONObjectOptJSONObject2.toString()) == null) {
            string2 = new JSONObject().toString();
        }
        ku2Var.set(6, string2);
        ku2Var.set(7, extInfo.optString("feedbackUrl"));
        ku2Var.set(9, extInfo.optString("marketingWord", ""));
        ku2Var.set(10, Integer.valueOf(extInfo.optInt("rewardTime", 15)));
        m2.j("FinderRouterApi", "adFlowInfo feedId:" + strOptString + ", nonceId:" + ku2Var.getString(1) + ", finderUserName:" + ku2Var.getString(2), null);
        m2.j("FinderRouterApi", "adFlowInfo expReportLink:" + ku2Var.getString(3) + ", clkReportLink:" + ku2Var.getString(4) + ", reportInfo:" + ku2Var.getString(5), null);
        m2.j("FinderRouterApi", "adFlowInfo clickPosMap:" + ku2Var.getString(6) + ", feedbackUrl:" + ku2Var.getString(7) + " marketingWord:" + ku2Var.getString(9), null);
        ux1.o.f376758a.f(strOptString4, ku2Var.getString(2));
        Intent intent2 = new Intent();
        intent2.putExtra("KEY_MINI_APP_AD_FLOW_INFO", ku2Var.toByteArray());
        intent2.putExtra("from_user", nt0.w1.s());
        intent2.putExtra("feed_encrypted_object_id", strOptString);
        intent2.putExtra("feed_object_nonceId", strOptString2);
        intent2.putExtra("key_need_related_list", true);
        intent2.putExtra("key_comment_scene", 104);
        intent2.putExtra("key_reuqest_scene", 23);
        intent2.putExtra("key_session_id", strOptString3);
        intent2.putExtra("key_extra_info", strOptString4);
        intent2.putExtra("is_from_ad", true);
        String strRb = ((w6) ((f5) bv4.n0.c(f5.class))).Rb(iOptInt2, i16, 104, intent2);
        if (!x8.K0("")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21140, strRb, "", strOptString, "");
        }
        intent2.putExtra("report_scene", iOptInt);
        intent2.putExtra("tab_type", 9);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Je(context, intent2, false);
        yo3.l.INSTANCE.b(540999685);
    }

    public void I(Context context, Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        long longExtra = intent.getLongExtra("feed_object_id", 0L);
        long longExtra2 = intent.getLongExtra("feed_object_nonceId", 0L);
        int intExtra = intent.getIntExtra("key_reuqest_scene", 35);
        m2.j("FinderRouterApi", "openFinderFeedFromTing: objectId=" + longExtra + ", nonceId=" + longExtra2 + ", requestScene=" + intExtra, null);
        intent.putExtra("feed_object_id", longExtra);
        intent.putExtra("feed_object_nonceId", longExtra2);
        intent.putExtra("report_scene", 19);
        intent.putExtra("tab_type", 302);
        intent.putExtra("key_reuqest_scene", intExtra);
        if (!z16) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Je(context, intent, false);
            return;
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderHorizontalVideoHalfFeedUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderHalfScreenUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderHalfScreenUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void J(int i16, int i17, int i18, Context context, Intent intent, View view, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!((w6) ((f5) bv4.n0.c(f5.class))).ef()) {
            S(i16, i17, i18, context, intent, view, z16);
            return;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        t0 t0Var = new t0(i16, i17, i18, context, intent, view, z16);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 34359738368L, null, t0Var, 3);
    }

    public final void M(Context context, int i16, boolean z16, int i17, int i18, String str, int i19, String str2, String str3, String str4) {
        int i26;
        String str5;
        Intent intent = new Intent();
        intent.putExtra("key_request_scene", i16);
        intent.putExtra("key_use_dark_style", z16 ? 1 : 0);
        intent.putExtra("key_select_tab_id", i17);
        intent.putExtra("key_select_second_tab_id", i18);
        intent.putExtra("key_by_pass", str);
        intent.putExtra("key_feed_export_id", str2);
        intent.putExtra("key_feed_nonce_id", str3);
        intent.putExtra("key_page_title", str4);
        intent.putExtra("nearby_live_target_auto_refresh_params_key", true);
        intent.putExtra("nearby_live_all_auto_refresh_params_key", true);
        if (i16 != 1) {
            i26 = 9500002;
            if (i16 != 2 && i16 != 3) {
                if (i16 == 4) {
                    i26 = 9500004;
                } else if (i16 == 5) {
                    i26 = 9500003;
                }
            }
        } else {
            i26 = 9500001;
        }
        if (i16 != 1) {
            str5 = "9002";
            if (i16 != 2 && i16 != 3) {
                if (i16 == 4) {
                    str5 = "9004";
                } else if (i16 == 5) {
                    str5 = "9003";
                }
            }
        } else {
            str5 = "9001";
        }
        intent.putExtra("key_from_comment_scene", i26);
        intent.putExtra("key_click_tab_id", str5);
        E(i19, 2, i26, intent);
        ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderLiveOperationUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLiveOperationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLiveOperationUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void N(lf0.g gVar, Context context, m4 m4Var, String str) {
        String strOptString = gVar.optString("finderUserName", "");
        String strOptString2 = gVar.optString("exportUsername", "");
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() > 0) {
            O(this, gVar, context, m4Var, str, strOptString, null, null, 96, null);
            return;
        }
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() > 0) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.Wc).getValue()).p()).booleanValue()) {
                O(this, gVar, context, m4Var, str, null, null, strOptString2, 48, null);
            } else {
                new g32.m1(ph5.p0.f327427d, strOptString2).j().K(new u0(gVar, context, m4Var, str));
            }
        }
    }

    public final void P(lf0.g extInfo, Context context, m4 m4Var, m4 m4Var2) throws Resources.NotFoundException {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            m2.j("FinderRouterApi", "[openRedPacketEditPage] exit in teen mode", null);
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            return;
        }
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(context, "context");
        int iOptInt = extInfo.optInt("durationMinLimit");
        int iOptInt2 = extInfo.optInt("durationMaxLimit");
        String strOptString = extInfo.optString("encryptedID");
        String strOptString2 = extInfo.optString("nonceID");
        q52.b0.f333194d = m4Var;
        q52.b0.f333195e = m4Var2;
        kotlin.jvm.internal.o.d(strOptString2);
        kotlin.jvm.internal.o.d(strOptString);
        r3 r3Var = q52.b0.f333193c;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        String string = context.getResources().getString(R.string.vx);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r3 r3VarP = tw4.e1.P(context, "", string, true, true, new q52.a0(context));
        q52.b0.f333193c = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        new w3(0L, strOptString2, 0, 0, "", true, null, null, 0L, null, false, false, strOptString, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null).j().K(new q52.z(context, iOptInt, iOptInt2));
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(lf0.g r17, android.content.Context r18, pp2.m4 r19, pp2.m4 r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.Q(lf0.g, android.content.Context, pp2.m4, pp2.m4):void");
    }

    public final void R(lf0.g gVar, Context context) throws JSONException {
        String strOptString;
        String str;
        String str2;
        Class cls;
        long j16;
        long jY;
        com.tencent.mm.plugin.finder.live.plugin.n0 n0Var;
        zd2.h hVarU1;
        Activity activityYa;
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        tb2.e eVar = tb2.e.f363001m;
        if (((v4) x0Var).we(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444317q : null)) {
            u7.m(context, context.getResources().getString(R.string.efl));
            return;
        }
        Context context2 = ((context instanceof Activity) || (activityYa = ((l3) ((b8) bv4.n0.c(b8.class))).ya()) == null) ? context : activityYa;
        String strOptString2 = gVar.optString("replayUrl");
        int iOptInt = gVar.optInt("replayStartOffset");
        lf0.g gVarB = gVar.b("replayLiveInfo");
        if (gVarB == null || (strOptString = gVarB.optString("liveId")) == null) {
            strOptString = gVar.optString("liveId");
        }
        long jY2 = ah0.v.Y(strOptString);
        boolean zOptBoolean = gVar.optBoolean("replayRotationEnabled");
        if (gVarB == null || (strOptString = gVarB.optString("finderUsername")) == null) {
            tb2.e eVar2 = tb2.e.f363001m;
            if (eVar2 != null) {
                String strOptString3 = ((zd2.v0) eVar2.a(zd2.v0.class)).f444185n;
                str = strOptString3;
            } else {
                str = "";
            }
        } else {
            str = strOptString3;
        }
        if (gVarB == null || (strOptString = gVarB.optString("objectNonceId")) == null) {
            tb2.e eVar3 = tb2.e.f363001m;
            if (eVar3 != null) {
                String strOptString4 = ((zd2.x0) eVar3.a(zd2.x0.class)).f444321u;
                str2 = strOptString4;
            } else {
                str2 = "";
            }
        } else {
            str2 = strOptString4;
        }
        String strOptString5 = gVarB != null ? gVarB.optString("objectId") : null;
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        if (strOptString5.length() > 0) {
            jY = ah0.v.Y(strOptString5);
            cls = zd2.x0.class;
        } else {
            tb2.e eVar4 = tb2.e.f363001m;
            if (eVar4 != null) {
                cls = zd2.x0.class;
                j16 = ((zd2.x0) eVar4.a(zd2.x0.class)).f444313m;
            } else {
                cls = zd2.x0.class;
                j16 = 0;
            }
            jY = j16;
        }
        lf0.g gVarB2 = gVar.b("reportInfo");
        String strOptString6 = gVarB2 != null ? gVarB2.optString("songId") : null;
        if (strOptString6 == null) {
            strOptString6 = "";
        }
        String strOptString7 = gVarB2 != null ? gVarB2.optString("songName") : null;
        String str3 = strOptString7 != null ? strOptString7 : "";
        jp1 jp1Var = new jp1();
        jp1Var.set(0, Long.valueOf(jY2));
        jp1Var.set(29, strOptString2);
        uz1 uz1Var = new uz1();
        uz1Var.set(0, Integer.valueOf(zOptBoolean ? 1 : 0));
        jp1Var.set(44, uz1Var);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(jY));
        jSONObject.put("page_type", "program_real");
        jSONObject.put("song_id", strOptString6);
        jSONObject.put("song_name", str3);
        s00.x0 x0Var2 = (s00.x0) bv4.n0.c(s00.x0.class);
        tb2.e eVar5 = tb2.e.f363001m;
        if (((v4) x0Var2).Zd(eVar5 != null ? ((zd2.x0) eVar5.a(cls)).f444317q : null)) {
            jSONObject.put("object_type", 1);
        } else {
            jSONObject.put("object_type", 2);
        }
        qa qaVar = (qa) bv4.n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((yc2.h0) qaVar).sd("watch_live_record", string);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_START_OFFSET", iOptInt);
        intent.putExtra("KEY_PARAMS_IS_LIVING", true);
        intent.putExtra("KEY_PAGE_TYPE", "program_real");
        intent.putExtra("KEY_PARAMS_REPLAY_SONG_ID", strOptString6);
        intent.putExtra("KEY_PARAMS_REPLAY_SONG_NAME", str3);
        intent.putExtra("KEY_PARAMS_NEED_CLOSE_LIVE", false);
        tb2.e eVar6 = tb2.e.f363001m;
        zd2.v0 v0Var = eVar6 != null ? (zd2.v0) eVar6.a(zd2.v0.class) : null;
        if (v0Var != null) {
            v0Var.E1 = false;
        }
        ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).da(jp1Var, intent, context2, jY, jY2, str, str2, null);
        ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).getClass();
        ni0.s sVarQ0 = nc.f334681a.q0();
        if (sVarQ0 != null) {
            sVarQ0.a1(true);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var == null || (n0Var = (com.tencent.mm.plugin.finder.live.plugin.n0) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.n0.class)) == null || (hVarU1 = n0Var.u1()) == null) {
            return;
        }
        hVarU1.setMute(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S(int r49, int r50, int r51, android.content.Context r52, android.content.Intent r53, android.view.View r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.S(int, int, int, android.content.Context, android.content.Intent, android.view.View, boolean):void");
    }

    public final boolean T() {
        return ((w6) ((f5) bv4.n0.c(f5.class))).xg();
    }

    public final void h(Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var, g4 g4Var, int i16, CharSequence charSequence, String str) {
        g4Var.q(i16, charSequence, context.getResources().getString(R.string.ne3), 0, 0);
        i1Var.D = new s(context, str);
        i1Var.E = new t(charSequence, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i(android.content.Context r17, java.lang.String r18, com.tencent.mm.ui.widget.dialog.i1 r19, tw4.g4 r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.i(android.content.Context, java.lang.String, com.tencent.mm.ui.widget.dialog.i1, tw4.g4, int):boolean");
    }

    public void j(Context context, String username, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("FinderRouterApi", "enterChatting anchorUsername=" + username + ", sourceType = " + i16, null);
        bv4.m mVarC = bv4.n0.c(na.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        na.F8((na) mVarC, context, username, 1, null, Integer.valueOf(i16), null, null, null, 224, null);
    }

    public void k(Context context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!T()) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
            return;
        }
        w12.g.f388338a.a(context, intent, kc.c(), i16);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).fa(context, intent, false);
    }

    public void l(Context context, om2 collection, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collection, "collection");
        Intent intent = new Intent();
        ss0 ss0Var = new ss0();
        ss0Var.set(0, Long.valueOf(collection.getLong(0)));
        ss0Var.set(1, collection.getString(1));
        ss0Var.set(2, collection.getString(2));
        ss0Var.set(3, collection.getString(3));
        ss0Var.set(4, Integer.valueOf(collection.getInteger(4)));
        ss0Var.set(21, Integer.valueOf(collection.getInteger(5)));
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        m2.j("FinderRouterApi", "enterFinderCollectionUI %s", ah0.v.t(collection.getLong(0)));
        intent.putExtra("collection_info", ss0Var.toByteArray());
        intent.putExtra("collection_author_username", collection.getString(8));
        intent.putExtra("collection_nickname", collection.getString(9));
        intent.putExtra("collection_avatar_url", collection.getString(10));
        intent.putExtra("collection_authicon_url", collection.getString(11));
        intent.putExtra("collection_authicon_type", collection.getInteger(12));
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        intent.putExtra("collection_ref_comment_scene", collection.getInteger(13) != 0 ? collection.getInteger(13) : al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.setClass(context, FinderCollectionUI.class);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(i16, 2, u51.a0.CTRL_INDEX, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderShareCollection;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderShareCollection;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void m(Context context, vl2 hotWord, int i16, List list, int i17, String reportInfo) {
        Activity activityYa;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(hotWord, "hotWord");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        if (!(context instanceof Activity) && (activityYa = ((l3) ((b8) bv4.n0.c(b8.class))).ya()) != null) {
            context = activityYa;
        }
        Intent intent = new Intent();
        String string = hotWord.getString(0);
        if (string == null) {
            string = "";
        }
        intent.putExtra("key_search_query", string);
        com.tencent.mm.protobuf.g byteString = hotWord.getByteString(4);
        intent.putExtra("key_search_session_buffer", byteString != null ? byteString.g() : null);
        intent.putExtra("key_search_hot_word_info", SearchHotWordListParcelable.CREATOR.a(hotWord, i16, list));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jb(context, null, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.content.Context r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.n(android.content.Context, java.lang.String, boolean):void");
    }

    public void o(Context context, String str) throws JSONException {
        Context context2 = context;
        kotlin.jvm.internal.o.g(context2, "context");
        kr2 kr2VarG0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().G0("FinderLiveIncomeEntrance");
        ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0("FinderLiveIncomeEntrance");
        if (kr2VarG0 != null && raVarI0 != null) {
            q2 q2Var = q2.f230565a;
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            q2.i(q2Var, "4", raVarI0, kr2VarG0, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).ke().Q("FinderLiveIncomeEntrance");
        if (!(context2 instanceof Activity)) {
            context2 = w1.f97146a.b();
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(context2, 0L, false, 2L, 9L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        g32.s0 s0Var = new g32.s0(np2.c.e(context2));
        qp2.j.r(s0Var, context2, null, 0L, 6, null);
        ah0.v.S(s0Var.j(), new l0(context2));
    }

    public void p(Context context, String noticeId, String username) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        r3 r3Var = (r3) h0Var2.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var2.f292782d = r3.g(context, context.getString(R.string.zq), true, 3, new x(h0Var));
        g32.w0 w0Var = new g32.w0(noticeId, null, username, 0, null, null, null, null, 0, null, null, 2042, null);
        w0Var.j().K(new w(noticeId, username, context, h0Var2));
        h0Var.f292782d = w0Var;
    }

    public void q(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = intent == null ? new Intent() : intent;
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        if (((Number) ((o32.g) ((oh5.n) a20.V5).getValue()).p()).intValue() != 1) {
            boolean z16 = context instanceof Activity;
            Intent intent3 = !z16 ? intent2 : null;
            if (intent3 != null) {
                intent3.addFlags(268435456);
            }
            intent2.setClass(context, ((Number) ((o32.g) ((oh5.n) a20.f119226t2).getValue()).p()).intValue() == 1 ? FinderHorizontalVideoNewFormUI.class : ((Number) ((o32.g) ((oh5.n) a20.f119241u2).getValue()).p()).intValue() == 1 ? FinderHorizontalVideoHalfFeedUI.class : FinderNewStyleTimelineUI.class);
            if (intent2.getBooleanExtra("key_enter_content_by_red_dot", false) && z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(16);
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLongVideoShareUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLongVideoShareUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLongVideoShareUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        String stringExtra = intent2.getStringExtra("key_context_id");
        String stringExtra2 = intent2.getStringExtra("from_user");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent2.getStringExtra("key_session_id");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        long longExtra = intent2.getLongExtra("feed_object_id", 0L);
        String stringExtra4 = intent2.getStringExtra("feed_encrypted_object_id");
        String str = stringExtra4 != null ? stringExtra4 : "";
        String stringExtra5 = intent2.getStringExtra("feed_object_nonceId");
        int intExtra = intent2.getIntExtra("key_comment_scene", 162);
        int intExtra2 = intent2.getIntExtra("key_reuqest_scene", 31);
        String stringExtra6 = intent2.getStringExtra("key_firstFeedSessionBuffer");
        long longExtra2 = intent2.getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        int i16 = n53.g1.f308956d;
        String strUR_BC6E = UR_6075.UR_BC6E();
        String strT = ah0.v.t(longExtra);
        m2.j("MicroMsg.MegaVideoJumpRouter", "jumpPlayerDetailUI contextId=" + stringExtra + ", feedId=" + strT + ", encryptedObjectId=" + str + ", nonceId=" + stringExtra5 + ", commentScene=" + intExtra + ", fromUserName=" + stringExtra2 + "\uff0crequestScene=" + intExtra2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Bundle extras = intent2.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        h0Var.f292782d = extras;
        u30 u30Var = new u30();
        u30Var.f(strUR_BC6E);
        u30Var.g((int) longExtra2);
        u30Var.d(intExtra);
        u30Var.f244858h = intExtra2;
        Boolean bool = Boolean.TRUE;
        ArrayMap arrayMap = u30Var.f244872y;
        arrayMap.put(50, bool);
        u30Var.f244859i = stringExtra3;
        arrayMap.put(51, bool);
        FinderItem finderItemH = cl2.k.f24702a.h(longExtra);
        if (finderItemH != null && finderItemH.isUrlValid()) {
            l30 l30Var = new l30();
            l30Var.d(new sl().parseFrom(finderItemH.getFeedObject().toByteArray()));
            u30Var.e(l30Var);
        } else {
            m30 m30Var = new m30();
            m30Var.f242177d = strT;
            boolean[] zArr = m30Var.f242181h;
            zArr[1] = true;
            m30Var.f242178e = stringExtra5;
            zArr[2] = true;
            m30Var.f242180g = str;
            zArr[4] = true;
            m30Var.f242179f = stringExtra6;
            zArr[3] = true;
            u30Var.f244863p = m30Var;
            arrayMap.put(102, bool);
        }
        byte[] byteArray = u30Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        linkedHashMap.put("open_params", byteArray);
        zs4.b.g(new sq2.j(context, linkedHashMap, h0Var, finderItemH, stringExtra));
    }

    public void r(Context context, om2 collection, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collection, "collection");
        ag2 ag2Var = new ag2();
        ag2Var.set(2, Integer.valueOf(collection.getInteger(6)));
        if (collection.getInteger(6) == 1) {
            nu0 nu0Var = new nu0();
            nu0Var.set(0, Long.valueOf(collection.getLong(0)));
            nu0Var.set(1, collection.getString(1));
            nu0Var.set(2, collection.getString(2));
            nu0Var.set(3, collection.getString(3));
            nu0Var.set(4, Integer.valueOf(collection.getInteger(4)));
            nu0Var.set(10, Integer.valueOf(collection.getInteger(7)));
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(collection.getString(8));
            nu0Var.set(11, finderContact);
            ag2Var.set(0, nu0Var);
        } else {
            ew0 ew0Var = new ew0();
            ew0Var.set(0, Long.valueOf(collection.getLong(0)));
            ew0Var.set(1, collection.getString(1));
            ew0Var.set(2, collection.getString(2));
            ew0Var.set(3, collection.getString(3));
            ew0Var.set(4, Integer.valueOf(collection.getInteger(4)));
            ew0Var.set(10, Integer.valueOf(collection.getInteger(7)));
            FinderContact finderContact2 = new FinderContact();
            finderContact2.setUsername(collection.getString(8));
            ew0Var.set(11, finderContact2);
            ag2Var.set(1, ew0Var);
        }
        qi2.m mVar = new qi2.m(ag2Var);
        Intent intent = new Intent();
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        m2.j("FinderRouterApi", "enterFinderPayCourseUI %s", ah0.v.t(mVar.m()));
        intent.putExtra("paid_collection_topic_id", mVar.m());
        intent.putExtra("paid_collection_info", mVar.f337394d.toByteArray());
        intent.putExtra("paid_collection_username", collection.getString(8));
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        intent.putExtra("collection_ref_comment_scene", collection.getInteger(13) != 0 ? collection.getInteger(13) : al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.setClass(context, FinderPaidCollectionUI.class);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(i16, 2, 344, intent);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderPaidCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderShareCollection;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderPaidCollectionUI", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FinderShareCollection;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01bc A[Catch: all -> 0x0291, TRY_ENTER, TryCatch #3 {all -> 0x0291, blocks: (B:136:0x01bc, B:139:0x01c8, B:141:0x0274, B:142:0x027a, B:143:0x028a), top: B:198:0x01ba }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028a A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #3 {all -> 0x0291, blocks: (B:136:0x01bc, B:139:0x01c8, B:141:0x0274, B:142:0x027a, B:143:0x028a), top: B:198:0x01ba }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b8 A[Catch: all -> 0x0354, TryCatch #4 {all -> 0x0354, blocks: (B:149:0x029c, B:151:0x02b8, B:152:0x02e9, B:154:0x02f5, B:155:0x02fa, B:157:0x0318, B:159:0x0331, B:161:0x0339, B:163:0x033e, B:165:0x0344), top: B:199:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f5 A[Catch: all -> 0x0354, TryCatch #4 {all -> 0x0354, blocks: (B:149:0x029c, B:151:0x02b8, B:152:0x02e9, B:154:0x02f5, B:155:0x02fa, B:157:0x0318, B:159:0x0331, B:161:0x0339, B:163:0x033e, B:165:0x0344), top: B:199:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0318 A[Catch: all -> 0x0354, TryCatch #4 {all -> 0x0354, blocks: (B:149:0x029c, B:151:0x02b8, B:152:0x02e9, B:154:0x02f5, B:155:0x02fa, B:157:0x0318, B:159:0x0331, B:161:0x0339, B:163:0x033e, B:165:0x0344), top: B:199:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x038d  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(android.content.Context r22, java.lang.String r23, int r24, pp2.p8 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.s(android.content.Context, java.lang.String, int, pp2.p8):void");
    }

    public void t(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        kotlin.jvm.internal.o.g(context, "context");
        String stringExtra4 = intent != null ? intent.getStringExtra("key_extra_info") : null;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("key_is_in_finder", false) : false;
        int intExtra = intent != null ? intent.getIntExtra("key_entry_type", 0) : 0;
        if (booleanExtra && intExtra == 6) {
            String strEd = ((w6) ((f5) bv4.n0.c(f5.class))).Ed();
            if (!(strEd == null || strEd.length() == 0) && intent != null) {
                intent.putExtra("key_context_id", strEd);
            }
        }
        y00.w0 w0Var = (y00.w0) bv4.n0.c(y00.w0.class);
        String str = stringExtra4 == null ? "" : stringExtra4;
        yc2.p0 p0Var = (yc2.p0) w0Var;
        p0Var.getClass();
        p0Var.f434238z1 = str;
        String stringExtra5 = intent != null ? intent.getStringExtra("key_biz_username") : null;
        if (!x8.K0(stringExtra5) && !kotlin.jvm.internal.o.b("null", stringExtra5)) {
            Intent intent2 = new Intent();
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.putExtra("Contact_User", stringExtra5);
            intent2.putExtra("Contact_Scene", 213);
            intent2.putExtra("biz_profile_enter_from_finder", true);
            intent2.putExtra("force_get_contact", true);
            intent2.putExtra("key_use_new_contact_profile", true);
            intent2.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            return;
        }
        if (intent == null || (stringExtra = intent.getStringExtra("finder_username")) == null) {
            stringExtra = "";
        }
        if (!x8.K0(stringExtra)) {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
            yo3.l.INSTANCE.b(540999686);
            return;
        }
        ux1.o.f376758a.f(stringExtra4, stringExtra);
        if (intent == null || (stringExtra2 = intent.getStringExtra("key_finder_object_Id")) == null) {
            stringExtra2 = "0";
        }
        long jY = ah0.v.Y(stringExtra2);
        String str2 = (intent == null || (stringExtra3 = intent.getStringExtra("key_finder_object_nonce_id_key")) == null) ? "" : stringExtra3;
        int intExtra2 = intent != null ? intent.getIntExtra("share_enter_scene", 25) : 25;
        if (jY == 0) {
            m2.e("FinderRouterApi", "enterFinderProfileUI username & objectId invalid", null);
        } else {
            ah0.v.J(null, new a0(jY, str2, intExtra2, intent, context));
        }
    }

    public void u(Context context, Intent intent, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        String stringExtra = intent.getStringExtra("key_biz_username");
        if (!x8.K0(stringExtra) && !kotlin.jvm.internal.o.b("null", stringExtra)) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", stringExtra);
            intent2.putExtra("Contact_Scene", 213);
            intent2.putExtra("biz_profile_enter_from_finder", true);
            intent2.putExtra("force_get_contact", true);
            intent2.putExtra("key_use_new_contact_profile", true);
            intent2.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            return;
        }
        String strE = np2.c.e(context);
        if (!x8.K0(strE)) {
            intent.putExtra("finder_username", strE);
            intent.putExtra("KEY_FINDER_SELF_FLAG", true);
            E(i16, i17, 33, intent);
            ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).pe(context, intent);
            return;
        }
        if (context instanceof Activity) {
            Intent intent3 = new Intent();
            intent3.putExtra("key_create_scene", 6);
            intent3.putExtra("key_router_to_profile", false);
            ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).ob(context, intent3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(android.content.Context r10, android.content.Intent r11, int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.a1.v(android.content.Context, android.content.Intent, int, boolean):void");
    }

    public void w(Context context, Intent intent, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        v(context, intent, -1, z16);
    }

    public void x(Context context, String json, Intent intent) {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(json, "json");
        try {
            lf0.g gVar = new lf0.g(json);
            long jY = ah0.v.Y(gVar.optString("feedId", "0"));
            lf0.g gVarA = gVar.a("extInfo");
            m2.j("FinderRouterApi", "json = ".concat(json), null);
            String string = gVarA.getString("feedNonceId");
            int iOptInt = gVarA.optInt("reportScene", 11);
            String strOptString = gVarA.optString("encryptedObjectId", "");
            boolean zOptBoolean = gVarA.optBoolean("getRelatedList", false);
            String strOptString2 = gVarA.optString("sessionId", "");
            String strOptString3 = gVarA.optString("reportExtraInfo", "");
            String strOptString4 = gVarA.optString("commonExtraInfo", "");
            int iOptInt2 = gVarA.optInt("requestScene", 3);
            str = "FinderRouterApi";
            try {
                double dOptDouble = gVarA.optDouble("currentTime", 0.0d);
                Intent intent2 = intent == null ? new Intent() : intent;
                intent2.putExtra("report_scene", iOptInt);
                intent2.putExtra("from_user", nt0.w1.s());
                intent2.putExtra("feed_object_id", jY);
                intent2.putExtra("feed_encrypted_object_id", strOptString);
                intent2.putExtra("feed_object_nonceId", string);
                intent2.putExtra("key_need_related_list", zOptBoolean);
                intent2.putExtra("key_session_id", strOptString2);
                intent2.putExtra("key_comment_scene", 39);
                intent2.putExtra("key_reuqest_scene", iOptInt2);
                if (!x8.K0(strOptString4)) {
                    intent2.putExtra("key_common_extra_info", strOptString4);
                }
                long j16 = (long) (dOptDouble * 1000);
                if (j16 > 0) {
                    intent2.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", j16);
                }
                String strOptString5 = gVar.optString(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "");
                kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
                if (!x8.K0(strOptString3)) {
                    intent2.putExtra("key_extra_info", strOptString3);
                } else if (!TextUtils.isEmpty(strOptString5)) {
                    intent2.putExtra("key_extra_info", strOptString5);
                }
                if (xp2.d.f425846a.b("entrance") != 0) {
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
                    return;
                }
                try {
                    E(pp2.r.a(iOptInt), 2, 39, intent2);
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Je(context, intent2, false);
                    yo3.l.INSTANCE.b(540999685);
                } catch (Throwable th6) {
                    th = th6;
                    m2.n(str, th, "enterFinderProfileUI exception", new Object[0]);
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            str = "FinderRouterApi";
        }
    }

    public void y(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        z(context, intent, false);
    }

    public void z(Context context, Intent intent, boolean z16) {
        boolean z17;
        kotlin.jvm.internal.o.g(context, "context");
        fk2.p1.f230543a.d();
        fk2.k1.f230397d = null;
        fk2.k1.f230395b = 0L;
        fk2.k1.f230396c = 0L;
        fk2.k1.f230398e = false;
        fk2.k1.f230400g = true;
        fk2.j1 j1Var = new fk2.j1();
        j1Var.f230373a = SystemClock.elapsedRealtime();
        fk2.k1.f230397d = j1Var;
        fk2.k1.f230395b = 2L;
        fk2.k1.f230396c = 1L;
        j1Var.f230374b = 0L;
        j1Var.f230375c = 0L;
        j1Var.f230376d = 0L;
        j1Var.f230377e = 0L;
        j1Var.f230378f = 0L;
        if (intent != null) {
            if (intent.getBooleanExtra("key_form_sns", false)) {
                String stringExtra = intent.getStringExtra("key_context_id");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                z17 = !x8.K0(q9.f100003a.d(stringExtra, (12 & 2) != 0 ? 0 : 1, (12 & 4) == 0 ? 0 : 0, (12 & 8) != 0 ? new h9(null, 0, false, null, 0, null, null, 127, null) : null));
            } else {
                z17 = false;
            }
            if (z17 | (!x8.K0(intent.getStringExtra("key_red_dot_id")))) {
                fk2.p1.f230545c = true;
            }
        }
        d05.u uVar = d05.u.f207372a;
        if (z16) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119257v3).getValue()).p()).intValue() == 1) {
                if (intent != null && intent.getBooleanExtra("KEY_ROUTE_TO_TOPIC", false)) {
                    t2.f429717a.e(intent, e0.f11546d);
                }
                FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) uVar.e(w6.class).a(FinderStreamTabPreloadCore.class);
                for (cj2.i1 i1Var : finderStreamTabPreloadCore.f115630e) {
                    int iF3 = finderStreamTabPreloadCore.F3();
                    FinderStreamTabPreloadCore finderStreamTabPreloadCore2 = i1Var.f24095b;
                    to2.l0 l0Var = (to2.l0) ((oh5.n) finderStreamTabPreloadCore2.f115631f).getValue();
                    int i16 = i1Var.f24094a;
                    boolean zF3 = l0Var.F3(i16);
                    StringBuilder sb6 = new StringBuilder("[performEnterFinderLoad] targetTab=");
                    sb6.append(iF3);
                    sb6.append(", cache.resp is null = ");
                    cj2.x xVar = i1Var.f24112s;
                    sb6.append(xVar.f24186b == null);
                    sb6.append(", isAutoRefresh = ");
                    sb6.append(zF3);
                    m2.j(i1Var.f24096c, sb6.toString(), null);
                    if (i16 == iF3 && xVar.f24186b == null && zF3) {
                        ((to2.l0) ((oh5.n) finderStreamTabPreloadCore2.f115631f).getValue()).L3(0, i16);
                        i1Var.q(cj2.d0.f24051n, intent, new cj2.p0(i1Var));
                    }
                }
            }
        }
        int intExtra = intent != null ? intent.getIntExtra("FROM_SCENE_KEY", 2) : 2;
        if (intExtra == 6) {
            to2.g0 g0VarA3 = ((to2.l0) uVar.e(w6.class).a(to2.l0.class)).A3(4);
            g0VarA3.a(to2.i0.f366252e);
            g0VarA3.f366226i = System.currentTimeMillis();
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            na.s1((na) mVarC, context, intent, intExtra, false, 8, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            na.s1((na) mVarC2, context, intent, 0, false, 12, null);
        }
        yo3.l.INSTANCE.b(540999684);
    }
}
