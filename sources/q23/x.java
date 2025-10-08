package q23;

import com.tencent.mm.wemedia.WeMediaCallback;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x implements WeMediaCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332654a;

    public x(b1 b1Var) {
        this.f332654a = b1Var;
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public String getAbTest(String str) {
        String strJ = qy1.d.g().j(str, "", true, true);
        kotlin.jvm.internal.o.f(strJ, "getMulitExpt(...)");
        return strJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    @Override // com.tencent.mm.wemedia.WeMediaCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getAbsolutePath(java.lang.String r8) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            q23.b1 r0 = r7.f332654a
            java.lang.String r1 = r0.L
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "wemedia: getFilePath "
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            r1 = 0
            if (r8 == 0) goto L23
            int r2 = r8.length()
            if (r2 != 0) goto L21
            goto L23
        L21:
            r2 = r1
            goto L24
        L23:
            r2 = 1
        L24:
            if (r2 != 0) goto Le7
            java.lang.String r2 = "http://"
            boolean r2 = wk5.i0.w(r8, r2, r1)
            if (r2 != 0) goto Le7
            java.lang.String r2 = "https://"
            boolean r2 = wk5.i0.w(r8, r2, r1)
            if (r2 == 0) goto L38
            goto Le7
        L38:
            java.lang.String r2 = "wxfile://"
            boolean r1 = wk5.i0.w(r8, r2, r1)
            java.lang.String r2 = "pkgManagement"
            if (r1 == 0) goto L74
            j23.t r1 = r0.f332565p
            if (r1 == 0) goto L70
            com.tencent.mm.plugin.appbrand.appstorage.t1 r1 = r1.b()
            com.tencent.mm.vfs.r6 r1 = r1.getAbsoluteFile(r8)
            if (r1 == 0) goto L74
            boolean r4 = r1.m()
            if (r4 == 0) goto L74
            java.lang.String r8 = r1.o()
            java.lang.String r0 = r0.L
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "wemedia: getFilePath ret = "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
            return r8
        L70:
            kotlin.jvm.internal.o.o(r2)
            throw r3
        L74:
            b43.g0 r1 = b43.g0.f11874a
            j23.t r4 = r0.f332565p
            if (r4 == 0) goto Le3
            java.nio.ByteBuffer r1 = r1.c(r4, r8)
            if (r1 == 0) goto Lc5
            int r4 = r1.capacity()
            if (r4 <= 0) goto Lc5
            j23.t r4 = r0.f332565p
            if (r4 == 0) goto Lc1
            com.tencent.mm.plugin.appbrand.appstorage.t1 r2 = r4.b()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r0.L
            r4.append(r5)
            java.lang.String r5 = "_wemedia_getAbsolutePath_"
            r4.append(r5)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r5 = android.os.SystemClock.elapsedRealtime()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.vfs.r6 r2 = r2.allocTempFile(r4)
            if (r2 == 0) goto Lc5
            int r4 = r1.remaining()
            byte[] r4 = new byte[r4]
            r1.get(r4)
            com.tencent.mm.vfs.s6.c(r2, r4)
            java.lang.String r1 = r2.o()
            goto Lc6
        Lc1:
            kotlin.jvm.internal.o.o(r2)
            throw r3
        Lc5:
            r1 = r8
        Lc6:
            java.lang.String r0 = r0.L
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "wemedia: getFilePath ret, before "
            r2.<init>(r4)
            r2.append(r8)
            java.lang.String r8 = " after "
            r2.append(r8)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r3)
            return r1
        Le3:
            kotlin.jvm.internal.o.o(r2)
            throw r3
        Le7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: q23.x.getAbsolutePath(java.lang.String):java.lang.String");
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public boolean getExternalConfig(String str, boolean z16) {
        return qy1.d.g().l(str, z16, true, true);
    }

    @Override // com.tencent.mm.wemedia.WeMediaCallback
    public void reportEvent(String event, String reportInfo, String extJson) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        kotlin.jvm.internal.o.g(extJson, "extJson");
        tk0.a0 a0Var = (tk0.a0) ((tk0.r) bv4.n0.c(tk0.r.class));
        a0Var.getClass();
        if (reportInfo.length() == 0) {
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        JSONObject jSONObject = new JSONObject(reportInfo);
        String strOptString = jSONObject.optString("bizName");
        h0Var.f292782d = strOptString;
        if (a0Var.f365089e.contains(strOptString)) {
            h0Var2.f292782d = jSONObject.optString("frameSetName");
            s65.a1.f(new tk0.y(event, h0Var, true, h0Var2, extJson));
        }
    }
}
