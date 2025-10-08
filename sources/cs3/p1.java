package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p1 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("finderUsername");
        String strOptString2 = data.optString("finderLiveNoticeId");
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            if (!(strOptString2 == null || wk5.n0.K(strOptString2))) {
                if (f()) {
                    fr3.h.c(String.valueOf(System.currentTimeMillis()), strOptString, strOptString2, new n1(this));
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("userName", strOptString);
                    bundle.putString("noticeId", strOptString2);
                    i(bundle);
                }
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.FinderLivingNotice", "finder user name or notice id are empty!!!", null);
        b(g("finder user name or notice id are empty!!!"));
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
    }

    @Override // bs3.d
    public void n(Bundle bundle) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FinderLivingNotice", "the result is null, are you sure??", null);
            b(g(": the result is null, are you sure??"));
            SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
            return;
        }
        boolean zB = com.tencent.mm.sdk.platformtools.c2.b(bundle, "noticed", false);
        int iF = com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", 0);
        if (iF == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticed", zB);
            m(jSONObject);
            b(jSONObject);
        } else {
            b(bs3.d.k(this, 600001, "fail: query finder living notice failed: " + iF, null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // bs3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle o(ut3.b r8, android.os.Bundle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "onServerRun"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryFinderLivingNoticeState"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r9 == 0) goto L13
            java.lang.String r3 = "userName"
            java.lang.String r3 = r9.getString(r3)
            goto L14
        L13:
            r3 = r2
        L14:
            if (r9 == 0) goto L1e
            java.lang.String r4 = "noticeId"
            java.lang.String r9 = r9.getString(r4)
            goto L1f
        L1e:
            r9 = r2
        L1f:
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L2c
            boolean r6 = wk5.n0.K(r3)
            if (r6 == 0) goto L2a
            goto L2c
        L2a:
            r6 = r4
            goto L2d
        L2c:
            r6 = r5
        L2d:
            if (r6 != 0) goto L4c
            if (r9 == 0) goto L37
            boolean r6 = wk5.n0.K(r9)
            if (r6 == 0) goto L38
        L37:
            r4 = r5
        L38:
            if (r4 == 0) goto L3b
            goto L4c
        L3b:
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            cs3.o1 r5 = new cs3.o1
            r5.<init>(r8)
            fr3.h.c(r4, r3, r9, r5)
            goto L5e
        L4c:
            if (r8 == 0) goto L5e
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r3 = "error"
            r4 = -1
            r9.putInt(r3, r4)
            vt3.b r8 = (vt3.b) r8
            r8.e(r9)
        L5e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.p1.o(ut3.b, android.os.Bundle):android.os.Bundle");
    }
}
