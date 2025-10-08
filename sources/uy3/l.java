package uy3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import tv0.y;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f376931a = new l();

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("disableWechatCutSame", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_maas_disable_wechat_cutsame, 0) == 1;
        m2.j("MicroMsg.ThirdAppJumpHelper", "disableWechatCutSame " + z16, null);
        SnsMethodCalculate.markEndTimeMs("disableWechatCutSame", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        return z16;
    }

    public final String b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getJumpJSON", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        String str3 = "";
        if ((str2 == null || str2.length() == 0) || !wk5.n0.A(str2, "miaojianExtInfo", false, 2, null)) {
            SnsMethodCalculate.markEndTimeMs("getJumpJSON", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
            return "";
        }
        SnsMethodCalculate.markStartTimeMs("createSecondCutJson", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        try {
            String strOptString = new lf0.g(str2).optString("miaojianExtInfo");
            if (TextUtils.isEmpty(strOptString)) {
                SnsMethodCalculate.markEndTimeMs("createSecondCutJson", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
            } else {
                lf0.g gVar = new lf0.g();
                gVar.h("APP_TYPE", "APP_TYPE_SECOND_CUP");
                gVar.h("MSG_EXT", strOptString);
                String string = gVar.toString();
                o.f(string, "toString(...)");
                SnsMethodCalculate.markEndTimeMs("createSecondCutJson", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
                str3 = string;
            }
        } catch (lf0.f unused) {
            m2.e("MicroMsg.ThirdAppJumpHelper", "parse SecondCutSimpleStyle JSON error", null);
            SnsMethodCalculate.markStartTimeMs("tryUnescapeXml", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
            try {
                if (TextUtils.isEmpty(str2)) {
                    SnsMethodCalculate.markEndTimeMs("tryUnescapeXml", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
                } else {
                    String strOptString2 = new lf0.g(y.t(str2)).optString("miaojianExtInfo");
                    if (TextUtils.isEmpty(strOptString2)) {
                        SnsMethodCalculate.markEndTimeMs("tryUnescapeXml", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
                    } else {
                        lf0.g gVar2 = new lf0.g();
                        gVar2.h("APP_TYPE", "APP_TYPE_SECOND_CUP");
                        gVar2.h("MSG_EXT", strOptString2);
                        String string2 = gVar2.toString();
                        o.f(string2, "toString(...)");
                        SnsMethodCalculate.markEndTimeMs("tryUnescapeXml", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
                        str3 = string2;
                    }
                }
            } catch (lf0.f unused2) {
                m2.e("MicroMsg.ThirdAppJumpHelper", "parse SecondCutSimpleStyle JSON error", null);
                SnsMethodCalculate.markEndTimeMs("tryUnescapeXml", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
            }
            SnsMethodCalculate.markEndTimeMs("createSecondCutJson", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        }
        SnsMethodCalculate.markEndTimeMs("getJumpJSON", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper");
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final uy3.j c(java.lang.String r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "parsedMiaojianCutSameInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L25
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L25
            byte[] r10 = android.util.Base64.decode(r10, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "decode(...)"
            kotlin.jvm.internal.o.f(r10, r4)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L25
            java.nio.charset.Charset r5 = wk5.c.f393260a     // Catch: java.lang.Throwable -> L25
            r4.<init>(r10, r5)     // Catch: java.lang.Throwable -> L25
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L25
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r3)     // Catch: java.lang.Throwable -> L25
            goto L30
        L25:
            r10 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L30:
            java.lang.Throwable r3 = kotlin.Result.m314exceptionOrNullimpl(r10)
            java.lang.String r4 = "MicroMsg.ThirdAppJumpHelper"
            if (r3 == 0) goto L3f
            java.lang.String r5 = "getJson fail"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r3, r5, r2)
        L3f:
            boolean r2 = kotlin.Result.m317isFailureimpl(r10)
            r3 = 0
            if (r2 == 0) goto L47
            r10 = r3
        L47:
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            if (r10 == 0) goto L98
            java.lang.String r2 = "templateId"
            boolean r5 = r10.has(r2)
            if (r5 == 0) goto L72
            uy3.j r5 = new uy3.j
            java.lang.String r6 = r10.getString(r2)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            java.lang.String r7 = "musicKey"
            java.lang.String r8 = ""
            java.lang.String r10 = r10.optString(r7, r8)
            java.lang.String r7 = "optString(...)"
            kotlin.jvm.internal.o.f(r10, r7)
            r5.<init>(r6, r10)
            goto L73
        L72:
            r5 = r3
        L73:
            if (r5 == 0) goto L98
            java.lang.Class<fs0.g> r10 = fs0.g.class
            bv4.m r10 = bv4.n0.c(r10)
            fs0.g r10 = (fs0.g) r10
            java.lang.String r6 = "getTemplateId"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$MiaoJianCutSameInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            ps0.i r10 = (ps0.i) r10
            r10.getClass()
            java.lang.String r10 = r5.f376926a
            kotlin.jvm.internal.o.g(r10, r2)
            ys0.o r2 = ys0.o.f439136a
            r6 = 4
            r2.e(r10, r6)
            goto L99
        L98:
            r5 = r3
        L99:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "parsedMiaojianCutSameInfo: "
            r10.<init>(r2)
            r10.append(r5)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uy3.l.c(java.lang.String):uy3.j");
    }
}
