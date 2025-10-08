package md2;

import android.content.Context;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.LiveAudienceCommodityLogStruct;
import com.tencent.mm.plugin.appbrand.service.z4;
import h21.b5;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.ge;
import wq4.cu2;
import wq4.k15;
import wq4.la0;
import wq4.mw3;
import wq4.tm6;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a */
    public static final w f304256a = new w();

    /* renamed from: b */
    public static final ConcurrentHashMap f304257b = new ConcurrentHashMap();

    /* renamed from: c */
    public static vi2 f304258c;

    public static /* synthetic */ String d(w wVar, vi2 vi2Var, String str, String str2, Integer num, String str3, int i16, Object obj) {
        String str4 = (i16 & 2) != 0 ? null : str;
        String str5 = (i16 & 4) != 0 ? null : str2;
        Integer num2 = (i16 & 8) != 0 ? null : num;
        if ((i16 & 16) != 0) {
            str3 = "";
        }
        return wVar.c(vi2Var, str4, str5, num2, str3);
    }

    public static void k(w wVar, Context context, vi2 shareObject, di5.l callback, boolean z16, int i16, int i17, Object obj) {
        boolean z17 = (i17 & 8) != 0 ? true : z16;
        int i18 = (i17 & 16) != 0 ? 0 : i16;
        wVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        kotlin.jvm.internal.o.g(callback, "callback");
        wVar.g(shareObject, "Finder.FinderProductShareUtil_requestProductInfo");
        String string = shareObject.getString(1);
        String str = string == null ? "" : string;
        String string2 = shareObject.getString(2);
        if (string2 == null) {
            string2 = "0";
        }
        long jY = ah0.v.Y(string2);
        String string3 = shareObject.getString(7);
        long jY2 = ah0.v.Y(string3 != null ? string3 : "0");
        String string4 = shareObject.getString(0);
        int i19 = (string4 == null || string4.length() == 0) ^ true ? 1 : 2;
        String string5 = shareObject.getString(17);
        if (string5 == null) {
            string5 = "";
        }
        String string6 = shareObject.getString(33);
        g32.j1 j1Var = new g32.j1(str, jY, jY2, i19, string5, string6 == null ? "" : string6, i18);
        if (z17) {
            j1Var.q(context, context.getResources().getString(R.string.f9y), 500L);
        }
        j1Var.j().K(new v(shareObject, callback));
    }

    public final void a(String finderUsername, String token, j11.w0 bundle) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(token, "token");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", "fillShareJsApiParams finderUsername:" + finderUsername + ", token:" + token, null);
        if (bundle.f275965i == null) {
            bundle.f275965i = new ge();
        }
        j11.p0 p0Var = bundle.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        if (geVar != null) {
            geVar.f334404i = token;
            geVar.f334405m = finderUsername;
        }
    }

    public final String b(vi2 value, String live_id, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(live_id, "live_id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_id", live_id);
        jSONObject.put("live_status", i16);
        jSONObject.put("seckill", value.getInteger(15) > 0 ? 1 : 0);
        jSONObject.put("seckilling", value.getLong(16) <= kc.c() ? 0 : 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String c(vi2 value, String str, String str2, Integer num, String gmsgId) throws JSONException {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        String string = value.getString(7);
        JSONObject jSONObject = new JSONObject();
        if (string == null) {
            string = "";
        }
        jSONObject.put("commodity_id", string);
        if (str != null) {
            jSONObject.put("to_username", str);
        }
        if (str2 != null) {
            jSONObject.put("share_way", str2);
        }
        if (num != null) {
            num.intValue();
            jSONObject.put("commodity_status", num.intValue());
        }
        jSONObject.put("seckill", value.getInteger(15) > 0 ? 1 : 0);
        jSONObject.put("seckilling", value.getLong(16) <= kc.c() ? 0 : 1);
        jSONObject.put("gmsgid", gmsgId);
        jSONObject.put("promoter_key", value.getString(30));
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public final vi2 e(String finderUsername, long j16, String nonceId, cu2 productInfo, String liveId, la0 la0Var) {
        String string;
        String string2;
        String str;
        String str2;
        String string3;
        String string4;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        vi2 vi2Var = new vi2();
        vi2Var.set(0, liveId);
        vi2Var.set(1, finderUsername);
        vi2Var.set(2, ah0.v.t(j16));
        vi2Var.set(3, nonceId);
        vi2Var.set(4, "");
        la0 la0Var2 = (la0) productInfo.getCustom(9);
        if (la0Var2 == null || (string = la0Var2.getString(0)) == null) {
            string = "";
        }
        vi2Var.set(5, string);
        la0 la0Var3 = (la0) productInfo.getCustom(9);
        if (la0Var3 == null || (string2 = la0Var3.getString(1)) == null) {
            string2 = "";
        }
        vi2Var.set(6, string2);
        vi2Var.set(7, ah0.v.t(productInfo.getLong(0)));
        LinkedList list = productInfo.getList(2);
        kotlin.jvm.internal.o.f(list, "getImg_urls(...)");
        String str3 = (String) ph5.n0.Y(list, 0);
        if (str3 == null) {
            str3 = "";
        }
        vi2Var.set(8, str3);
        String string5 = productInfo.getString(1);
        if (string5 == null) {
            string5 = "";
        }
        vi2Var.set(9, string5);
        vi2Var.set(11, Integer.valueOf(productInfo.getInteger(5)));
        vi2Var.set(27, Boolean.valueOf(productInfo.getInteger(37) != 0));
        b5 b5VarAa = ((h21.m3) ((z4) bv4.n0.c(z4.class))).aa(vi2Var.getString(5));
        if (b5VarAa == null || (str = b5VarAa.field_bigHeadURL) == null) {
            str = "";
        }
        vi2Var.set(12, str);
        if (b5VarAa == null || (str2 = b5VarAa.field_nickname) == null) {
            str2 = "";
        }
        vi2Var.set(13, str2);
        tm6 tm6Var = (tm6) productInfo.getCustom(33);
        vi2Var.set(18, tm6Var != null ? tm6Var.getString(2) : null);
        LinkedList list2 = productInfo.getList(35);
        vi2Var.set(20, list2 != null ? (String) ph5.n0.X(list2) : null);
        LinkedList list3 = productInfo.getList(35);
        vi2Var.set(22, list3 != null ? (String) ph5.n0.Y(list3, 1) : null);
        vi2Var.set(34, productInfo.getBoolean(64) ? "1" : "");
        vi2Var.set(35, productInfo.getString(66));
        k15 k15Var = (k15) productInfo.getCustom(77);
        vi2Var.set(36, k15Var != null ? k15Var.getString(0) : null);
        vi2Var.set(37, k15Var != null ? k15Var.getString(1) : null);
        vi2Var.set(38, k15Var != null ? k15Var.getString(2) : null);
        vi2Var.set(39, k15Var != null ? k15Var.getString(3) : null);
        String string6 = la0Var != null ? la0Var.getString(2) : null;
        if (!(string6 == null || string6.length() == 0)) {
            String string7 = la0Var != null ? la0Var.getString(3) : null;
            if (!(string7 == null || string7.length() == 0)) {
                if (la0Var == null || (string3 = la0Var.getString(2)) == null) {
                    string3 = vi2Var.getString(12);
                }
                vi2Var.set(12, string3);
                if (la0Var == null || (string4 = la0Var.getString(3)) == null) {
                    string4 = vi2Var.getString(13);
                }
                vi2Var.set(13, string4);
            }
        }
        if (productInfo.getInteger(32) != 0) {
            vi2Var.set(10, Integer.valueOf(productInfo.getInteger(4)));
        }
        StringBuilder sb6 = new StringBuilder("platformHeadImg:");
        sb6.append(vi2Var.getString(12));
        sb6.append(" platformName: ");
        sb6.append(vi2Var.getString(13));
        sb6.append(", page:");
        sb6.append(la0Var != null ? la0Var.getString(2) : null);
        sb6.append(", ");
        sb6.append(la0Var != null ? la0Var.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", sb6.toString(), null);
        vi2Var.set(14, "");
        mw3 mw3VarC = qd2.a.f335566a.c(productInfo);
        if (mw3VarC != null) {
            long jC = kc.c();
            if (mw3VarC.getLong(1) > jC && mw3VarC.getInteger(0) > 0) {
                vi2Var.set(15, Integer.valueOf(mw3VarC.getInteger(0)));
                vi2Var.set(16, Long.valueOf(mw3VarC.getLong(1)));
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", productInfo.getString(1) + ",discount_price:" + mw3VarC.getInteger(0) + ", serverTime:" + jC + ",end_time_ms:" + mw3VarC.getLong(1), null);
        }
        vi2Var.set(29, productInfo.getString(31));
        return vi2Var;
    }

    public final vi2 f(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        ConcurrentHashMap concurrentHashMap = f304257b;
        if (((vi2) concurrentHashMap.get(key)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", "getProduct key:" + key + ", result is null", null);
        }
        return (vi2) concurrentHashMap.get(key);
    }

    public final void g(vi2 vi2Var, String TAG) {
        kotlin.jvm.internal.o.g(vi2Var, "<this>");
        kotlin.jvm.internal.o.g(TAG, "TAG");
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "FinderProductShareObject LogInfo, , liveId:" + vi2Var.getString(0) + ", finderUsername:" + vi2Var.getString(1) + ", finderObjectID:" + vi2Var.getString(2) + ", finderNonceID: " + vi2Var.getString(3), null);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "FinderProductShareObject LogInfo, , appId:" + vi2Var.getString(5) + ", pagePath:" + vi2Var.getString(6) + ", productId:" + vi2Var.getString(7) + ", ecSource:" + vi2Var.getString(17), null);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "FinderProductShareObject LogInfo, , productTitle:" + vi2Var.getString(9) + ", marketPrice:" + vi2Var.getInteger(10) + ", sellingPrice:" + vi2Var.getInteger(11) + ", coverUrl:" + vi2Var.getString(8), null);
        StringBuilder sb6 = new StringBuilder("FinderProductShareObject LogInfo, , platformName:");
        sb6.append(vi2Var.getString(13));
        sb6.append(", shopWindowId:");
        sb6.append(vi2Var.getString(14));
        sb6.append(", platformHeadImg:");
        sb6.append(vi2Var.getString(12));
        com.tencent.mm.sdk.platformtools.m2.j(TAG, sb6.toString(), null);
    }

    public final String h(vi2 value) {
        kotlin.jvm.internal.o.g(value, "value");
        f304258c = value;
        String strT = ah0.v.t(kc.a());
        f304257b.put(strT, value);
        g(value, "Finder.FinderProductShareUtilput");
        return strT;
    }

    public final void i(vi2 value, String eventName, String params) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(params, "params");
        LiveAudienceCommodityLogStruct liveAudienceCommodityLogStruct = new LiveAudienceCommodityLogStruct();
        String string = value.getString(0);
        if (string == null) {
            string = "";
        }
        liveAudienceCommodityLogStruct.f55733d = liveAudienceCommodityLogStruct.b("LiveID", string, true);
        String string2 = value.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        liveAudienceCommodityLogStruct.f55734e = liveAudienceCommodityLogStruct.b("FeedID", string2, true);
        String string3 = value.getString(1);
        liveAudienceCommodityLogStruct.f55735f = liveAudienceCommodityLogStruct.b("UserName", string3 != null ? string3 : "", true);
        liveAudienceCommodityLogStruct.p(eventName);
        liveAudienceCommodityLogStruct.q(wk5.i0.r(params, ",", ";", false));
        liveAudienceCommodityLogStruct.k();
        l(liveAudienceCommodityLogStruct);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(android.content.Context r20, java.lang.String r21, long r22, java.lang.String r24, int r25, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            r19 = this;
            r0 = r27
            boolean r1 = r0 instanceof md2.r
            if (r1 == 0) goto L17
            r1 = r0
            md2.r r1 = (md2.r) r1
            int r2 = r1.f304173h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f304173h = r2
            r2 = r19
            goto L1e
        L17:
            md2.r r1 = new md2.r
            r2 = r19
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f304171f
            uh5.a r3 = uh5.a.f373049d
            int r4 = r1.f304173h
            r5 = 2
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L4a
            if (r4 == r7) goto L42
            if (r4 != r5) goto L3a
            java.lang.Object r3 = r1.f304170e
            m82.h r3 = (m82.h) r3
            java.lang.Object r1 = r1.f304169d
            kotlin.jvm.internal.h0 r1 = (kotlin.jvm.internal.h0) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto Lb0
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.Object r4 = r1.f304169d
            kotlin.jvm.internal.h0 r4 = (kotlin.jvm.internal.h0) r4
            kotlin.ResultKt.throwOnFailure(r0)
            goto L8f
        L4a:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlin.jvm.internal.h0 r0 = new kotlin.jvm.internal.h0
            r0.<init>()
            g32.j1 r4 = new g32.j1
            r10 = 0
            r14 = 0
            if (r24 != 0) goto L5d
            java.lang.String r8 = ""
            r15 = r8
            goto L5f
        L5d:
            r15 = r24
        L5f:
            java.lang.String r16 = ""
            r8 = r4
            r9 = r21
            r12 = r22
            r17 = r25
            r8.<init>(r9, r10, r12, r14, r15, r16, r17)
            if (r26 == 0) goto L7f
            android.content.res.Resources r8 = r20.getResources()
            r9 = 2131768241(0x7f1033b1, float:1.9167723E38)
            java.lang.String r8 = r8.getString(r9)
            r9 = 500(0x1f4, double:2.47E-321)
            r11 = r20
            r4.q(r11, r8, r9)
        L7f:
            r1.f304169d = r0
            r1.f304173h = r7
            java.lang.Object r4 = m82.g.c(r4, r6, r1, r7, r6)
            if (r4 != r3) goto L8a
            return r3
        L8a:
            r18 = r4
            r4 = r0
            r0 = r18
        L8f:
            m82.h r0 = (m82.h) r0
            boolean r7 = r0 instanceof m82.i
            if (r7 == 0) goto Lb1
            th5.l r7 = r0.f303344a
            if (r7 != 0) goto L9d
            th5.l r7 = r1.getContext()
        L9d:
            md2.q r8 = new md2.q
            r8.<init>(r0, r6, r4)
            r1.f304169d = r4
            r1.f304170e = r0
            r1.f304173h = r5
            java.lang.Object r0 = kotlinx.coroutines.l.g(r7, r8, r1)
            if (r0 != r3) goto Laf
            return r3
        Laf:
            r1 = r4
        Lb0:
            r4 = r1
        Lb1:
            java.lang.Object r0 = r4.f292782d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.w.j(android.content.Context, java.lang.String, long, java.lang.String, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void l(ql3.a struct) {
        kotlin.jvm.internal.o.g(struct, "struct");
        if (!(struct instanceof FinderFeedDataStruct)) {
            StringBuilder sb6 = new StringBuilder("report");
            sb6.append(struct.g());
            sb6.append(' ');
            String strN = struct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", sb6.toString(), null);
            return;
        }
        FinderFeedDataStruct finderFeedDataStruct = (FinderFeedDataStruct) struct;
        String str = finderFeedDataStruct.f53943k;
        try {
            FinderFeedDataStruct finderFeedDataStruct2 = (FinderFeedDataStruct) struct;
            String str2 = ((FinderFeedDataStruct) struct).f53943k;
            finderFeedDataStruct2.p(!(str2 == null || str2.length() == 0) ? "..." : str);
            String strN2 = struct.n();
            kotlin.jvm.internal.o.f(strN2, "toShowString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", "report18054 ".concat(wk5.i0.r(strN2, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        } finally {
            finderFeedDataStruct.p(str);
        }
    }
}
