package ca1;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.app.h9;
import r53.a4;

/* loaded from: classes4.dex */
public enum r2 implements a4 {
    INSTANCE;

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    @Override // r53.a4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 B6(java.lang.String r18, java.util.Map r19, com.tencent.mm.modelbase.p0 r20) {
        /*
            r17 = this;
            r0 = r19
            java.lang.String r1 = "WeAppPushCommand"
            r2 = r18
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lcb
            r1 = 0
            java.lang.String r2 = ".sysmsg.WeAppPushCommand.weapp"
            r4 = r1
            r3 = r2
        L11:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r6 = ".$cmdtype"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.Object r5 = r0.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r7 = ".$appid"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.Object r6 = r0.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            java.lang.String r3 = ".expireSeconds"
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            r8 = 1
            if (r7 != 0) goto L71
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L71
            boolean r7 = android.text.TextUtils.isEmpty(r3)
            if (r7 != 0) goto L71
            boolean r7 = android.text.TextUtils.isDigitsOnly(r3)
            if (r7 == 0) goto L71
            r7 = r8
            goto L72
        L71:
            r7 = r1
        L72:
            if (r7 == 0) goto La2
            r5.getClass()
            java.lang.String r7 = "copypath"
            boolean r9 = r5.equals(r7)
            if (r9 != 0) goto L80
            goto La2
        L80:
            java.lang.Long r9 = java.lang.Long.valueOf(r3)
            long r9 = r9.longValue()
            h21.u r11 = com.tencent.mm.plugin.appbrand.app.h9.ya()
            r12 = r17
            java.lang.String r7 = r12.b(r6, r7)
            long r13 = java.lang.System.currentTimeMillis()
            r15 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 * r15
            long r13 = r13 + r9
            java.lang.String r9 = java.lang.String.valueOf(r13)
            r11.x2(r7, r9)
            goto La4
        La2:
            r12 = r17
        La4:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r6, r5, r3}
            java.lang.String r5 = "MicroMsg.WxaWeAppPushCommandMgr"
            java.lang.String r6 = "[consumeNewXml] index = %d, appId =%s, cmdType=%s, expireSeconds = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r3)
            int r4 = r4 + r8
            if (r4 != 0) goto Lb8
            r3 = r2
            goto Lc4
        Lb8:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        Lc4:
            boolean r5 = r0.containsKey(r3)
            if (r5 != 0) goto L11
            goto Lcd
        Lcb:
            r12 = r17
        Lcd:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ca1.r2.B6(java.lang.String, java.util.Map, com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }

    public final String b(String str, String str2) {
        return str + "#WxaWeAppPushCommandMgr#" + str2;
    }

    public Long l(String str, String str2) {
        h21.u uVarYa = h9.ya();
        if (uVarYa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaWeAppPushCommandMgr", "getExpireTime(appId:%s, type:%s), kvStorage==NULL, account initialized:%b", str, str2, Boolean.valueOf(rg0.j1.b().f345558p));
            return null;
        }
        String strG0 = uVarYa.G0(b(str, str2), "");
        if (TextUtils.isEmpty(strG0)) {
            return null;
        }
        if (Long.valueOf(strG0).longValue() < System.currentTimeMillis()) {
            h9.ya().e(b(str, str2));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaWeAppPushCommandMgr", "delete data app id=" + str, null);
        }
        return Long.valueOf(strG0);
    }
}
