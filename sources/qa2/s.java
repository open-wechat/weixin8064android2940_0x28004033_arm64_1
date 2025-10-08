package qa2;

import ah0.v;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveMicConnectReportStruct;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.nc;
import yc2.f4;
import yc2.h0;
import yc2.h1;
import yc2.i4;
import yc2.m2;
import zd2.x0;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a */
    public static final s f334078a = new s();

    public static void b(s sVar, m2 type, String str, String str2, int i16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 2) != 0) {
            str = "";
        }
        if ((i18 & 4) != 0) {
            str2 = "";
        }
        if ((i18 & 8) != 0) {
            i16 = -1;
        }
        if ((i18 & 16) != 0) {
            i17 = -1;
        }
        sVar.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f434127d);
        jSONObject.put("result", str != null ? str : "");
        if (!(str2 == null || str2.length() == 0)) {
            jSONObject.put("result_switch", str2);
        }
        jSONObject.put("MicType", i16);
        jSONObject.put("InviteType", i17);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportMic21054 json: " + jSONObject, null);
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434031y, jSONObject.toString(), null, 4, null);
    }

    public static /* synthetic */ void d(s sVar, m2 m2Var, String str, String str2, String[] strArr, int i16, Object obj) throws JSONException {
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        if ((i16 & 8) != 0) {
            strArr = null;
        }
        sVar.c(m2Var, str, str2, strArr);
    }

    public static /* synthetic */ void g(s sVar, f4 f4Var, String str, int i16, int i17, int i18, Object obj) throws JSONException {
        if ((i18 & 2) != 0) {
            str = null;
        }
        if ((i18 & 4) != 0) {
            i16 = -1;
        }
        if ((i18 & 8) != 0) {
            i17 = -1;
        }
        sVar.f(f4Var, str, i16, i17);
    }

    public final void a(h1 battleType) throws JSONException {
        kotlin.jvm.internal.o.g(battleType, "battleType");
        StringBuilder sb6 = new StringBuilder("reportBattle21054 battleType: ");
        int i16 = battleType.f433930d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", sb6.toString(), null);
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        i4 i4Var = i4.G;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("type", Integer.valueOf(i16));
        qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(yc2.m2 r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.o.g(r12, r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            int r12 = r12.f434127d
            r1.put(r0, r12)
            r12 = 0
            r0 = 1
            if (r14 == 0) goto L1c
            int r2 = r14.length()
            if (r2 != 0) goto L1a
            goto L1c
        L1a:
            r2 = r12
            goto L1d
        L1c:
            r2 = r0
        L1d:
            if (r2 != 0) goto L24
            java.lang.String r2 = "finder_username"
            r1.put(r2, r14)
        L24:
            if (r15 == 0) goto L31
            int r14 = r15.length
            if (r14 != 0) goto L2b
            r14 = r0
            goto L2c
        L2b:
            r14 = r12
        L2c:
            if (r14 == 0) goto L2f
            goto L31
        L2f:
            r14 = r12
            goto L32
        L31:
            r14 = r0
        L32:
            if (r14 != 0) goto L48
            java.lang.String r3 = "#"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 62
            r10 = 0
            r2 = r15
            java.lang.String r14 = ph5.z.Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r15 = "finder_username_list"
            r1.put(r15, r14)
        L48:
            if (r13 == 0) goto L50
            int r14 = r13.length()
            if (r14 != 0) goto L51
        L50:
            r12 = r0
        L51:
            if (r12 != 0) goto L58
            java.lang.String r12 = "ai_msg_id"
            r1.put(r12, r13)
        L58:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "reportMicAnchor21054 json: "
            r12.<init>(r13)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            r13 = 0
            java.lang.String r14 = "FinderLiveMicReportUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r12, r13)
            java.lang.Class<yc2.h0> r12 = yc2.h0.class
            bv4.m r12 = bv4.n0.c(r12)
            java.lang.String r13 = "getService(...)"
            kotlin.jvm.internal.o.f(r12, r13)
            r2 = r12
            pp2.qa r2 = (pp2.qa) r2
            yc2.i4 r3 = yc2.i4.f434031y
            java.lang.String r4 = r1.toString()
            r5 = 0
            r6 = 4
            r7 = 0
            pp2.qa.L6(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.s.c(yc2.m2, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public final void e(int i16, String str, String str2) {
        FinderLiveMicConnectReportStruct finderLiveMicConnectReportStruct = new FinderLiveMicConnectReportStruct();
        finderLiveMicConnectReportStruct.f54346d = i16;
        finderLiveMicConnectReportStruct.f54347e = finderLiveMicConnectReportStruct.b("opMsg", str2, true);
        finderLiveMicConnectReportStruct.f54348f = finderLiveMicConnectReportStruct.b("userId", str, true);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        finderLiveMicConnectReportStruct.f54349g = finderLiveMicConnectReportStruct.b("liveId", eVar != null ? v.t(((x0) eVar.a(x0.class)).f444317q.getLong(0)) : "", true);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportMicPv " + i16 + " msg: " + str2, null);
        finderLiveMicConnectReportStruct.k();
    }

    public final void f(f4 type, String str, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(type, "type");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type.f433875d);
        if (str != null) {
            jSONObject.put(d4.COL_USERNAME, str);
        }
        if (i16 != -1) {
            jSONObject.put("last_index", i16);
        }
        if (i17 != -1) {
            jSONObject.put("after_index", i17);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportVoiceRoom21054 json: " + jSONObject, null);
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.K1, jSONObject.toString(), null, 4, null);
    }
}
