package cs3;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(d4.COL_USERNAME);
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FollowBrand", "username is empty!!", null);
            b(g("username is empty!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        } else {
            if (f()) {
                p(strOptString, new m(this));
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(d4.COL_USERNAME, strOptString);
                i(bundle);
            }
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        }
    }

    @Override // bs3.d
    public void n(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, d4.COL_USERNAME);
        if (strK == null) {
            strK = "";
        }
        q(com.tencent.mm.sdk.platformtools.c2.f(bundle, "error", -1), strK);
        SnsMethodCalculate.markEndTimeMs("onClientRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
    }

    @Override // bs3.d
    public Bundle o(ut3.b bVar, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, d4.COL_USERNAME);
        if (strK == null) {
            strK = "";
        }
        p(strK, new o(bVar));
        SnsMethodCalculate.markEndTimeMs("onServerRun", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(java.lang.String r19, di5.p r20) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = "request"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.Class<r53.i3> r4 = r53.i3.class
            wg0.a r4 = rg0.j1.s(r4)
            r53.i3 r4 = (r53.i3) r4
            com.tencent.mm.plugin.messenger.foundation.u1 r4 = (com.tencent.mm.plugin.messenger.foundation.u1) r4
            com.tencent.mm.storage.o3 r4 = r4.fa()
            r5 = 0
            if (r4 == 0) goto L31
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r19)
            if (r6 != 0) goto L31
            r6 = 1
            com.tencent.mm.storage.d3 r4 = r4.n(r0, r6)
            if (r4 == 0) goto L31
            boolean r4 = r4.u2()
            if (r4 == 0) goto L31
            goto L32
        L31:
            r6 = r5
        L32:
            if (r6 == 0) goto L3f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r1.invoke(r4, r0)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        L3f:
            cs3.p r4 = new cs3.p
            r5 = r18
            r4.<init>(r1, r5)
            java.lang.String r1 = "followRequest"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r3)
            java.lang.String r6 = "whichNetScene"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r3)
            boolean r7 = com.tencent.mm.storage.d3.d4(r19)
            if (r7 == 0) goto L7b
            java.lang.Class<o60.b0> r7 = o60.b0.class
            bv4.m r7 = bv4.n0.c(r7)
            o60.b0 r7 = (o60.b0) r7
            n60.k r7 = (n60.k) r7
            r7.getClass()
            ox0.o r7 = new ox0.o
            r8 = 0
            java.lang.String r9 = ""
            r7.<init>(r0, r9, r8)
            oh5.l r0 = new oh5.l
            r8 = 667(0x29b, float:9.35E-43)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r0.<init>(r7, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            goto Lc5
        L7b:
            r7 = 79
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.util.List r11 = ph5.b0.c(r7)
            java.util.List r10 = ph5.b0.c(r19)
            java.lang.Class<gr.k> r0 = gr.k.class
            bv4.m r0 = bv4.n0.c(r0)
            gr.k r0 = (gr.k) r0
            r9 = 1
            java.util.LinkedList r12 = new java.util.LinkedList
            r12.<init>()
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            r15 = 0
            java.lang.String r16 = ""
            r17 = 0
            fr.a r0 = (fr.a) r0
            r0.getClass()
            com.tencent.mm.pluginsdk.model.a3 r0 = new com.tencent.mm.pluginsdk.model.a3
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            wq4.al6 r7 = new wq4.al6
            r7.<init>()
            r8 = 2
            r7.f394885d = r8
            r0.Q(r7)
            oh5.l r7 = new oh5.l
            r8 = 30
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7.<init>(r0, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r3)
            r0 = r7
        Lc5:
            com.tencent.mm.modelbase.s1 r6 = rg0.j1.d()
            java.lang.Object r7 = r0.f319907d
            com.tencent.mm.modelbase.n1 r7 = (com.tencent.mm.modelbase.n1) r7
            r6.g(r7)
            com.tencent.mm.modelbase.s1 r6 = rg0.j1.d()
            java.lang.Object r0 = r0.f319908e
            java.lang.Number r0 = (java.lang.Number) r0
            int r7 = r0.intValue()
            int r0 = r0.intValue()
            cs3.n r8 = new cs3.n
            r8.<init>(r4, r0)
            r6.a(r7, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.q.p(java.lang.String, di5.p):void");
    }

    public final void q(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        if (i16 != 0 || TextUtils.isEmpty(str)) {
            b(bs3.d.k(this, -1, "follow user failed", null, 4, null));
        } else {
            b(l());
        }
        SnsMethodCalculate.markEndTimeMs("toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
    }
}
