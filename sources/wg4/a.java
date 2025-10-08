package wg4;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashSet;
import org.json.JSONArray;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a */
    public static long f391910a = -1;

    /* JADX WARN: Removed duplicated region for block: B:38:0x0036 A[Catch: Exception -> 0x00a5, TryCatch #1 {Exception -> 0x00a5, blocks: (B:29:0x000e, B:36:0x0030, B:38:0x0036, B:40:0x0042, B:41:0x004c, B:43:0x0060, B:35:0x002a, B:32:0x0023), top: B:50:0x000e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0042 A[Catch: Exception -> 0x00a5, TryCatch #1 {Exception -> 0x00a5, blocks: (B:29:0x000e, B:36:0x0030, B:38:0x0036, B:40:0x0042, B:41:0x004c, B:43:0x0060, B:35:0x002a, B:32:0x0023), top: B:50:0x000e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0060 A[Catch: Exception -> 0x00a5, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a5, blocks: (B:29:0x000e, B:36:0x0030, B:38:0x0036, B:40:0x0042, B:41:0x004c, B:43:0x0060, B:35:0x002a, B:32:0x0023), top: B:50:0x000e, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r9) {
        /*
            java.lang.String r0 = ""
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            java.lang.String r2 = "MicroMsg.FingerprintInfoStorage"
            java.lang.String r3 = "add fid to local: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            r1 = 0
            rg0.b0 r3 = rg0.j1.u()     // Catch: java.lang.Exception -> La5
            com.tencent.mm.storage.r2 r3 = r3.d()     // Catch: java.lang.Exception -> La5
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_WALLETLOCK_FINGERPRINT_FID_LIST_STRING_SYNC     // Catch: java.lang.Exception -> La5
            r5 = 0
            java.lang.Object r3 = r3.m(r4, r5)     // Catch: java.lang.Exception -> La5
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> La5
            if (r3 != 0) goto L23
        L21:
            r4 = r5
            goto L30
        L23:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> L29
            r4.<init>(r3)     // Catch: java.lang.Exception -> L29
            goto L30
        L29:
            r3 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> La5
            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r0, r4)     // Catch: java.lang.Exception -> La5
            goto L21
        L30:
            java.util.HashSet r3 = c(r4)     // Catch: java.lang.Exception -> La5
            if (r4 != 0) goto L40
            java.lang.String r4 = "list is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r4, r5)     // Catch: java.lang.Exception -> La5
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> La5
            r4.<init>()     // Catch: java.lang.Exception -> La5
        L40:
            if (r3 != 0) goto L4c
            java.lang.String r3 = "fidSet is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r3, r5)     // Catch: java.lang.Exception -> La5
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Exception -> La5
            r3.<init>()     // Catch: java.lang.Exception -> La5
        L4c:
            java.lang.String r5 = "fidList: %s before add fid"
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> La5
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Exception -> La5
            r7[r1] = r8     // Catch: java.lang.Exception -> La5
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r7)     // Catch: java.lang.Exception -> La5
            boolean r3 = r3.contains(r9)     // Catch: java.lang.Exception -> La5
            if (r3 != 0) goto Lab
            java.lang.String r3 = "fidSet contains fid %s: %b"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> La5
            r5[r1] = r9     // Catch: java.lang.Exception -> La5
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> La5
            r5[r6] = r7     // Catch: java.lang.Exception -> La5
            com.tencent.mm.sdk.platformtools.m2.s(r2, r3, r5)     // Catch: java.lang.Exception -> La5
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> La5
            r3.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = "fid"
            r3.put(r5, r9)     // Catch: java.lang.Exception -> La5
            r4.put(r3)     // Catch: java.lang.Exception -> La5
            java.lang.String r9 = "list: %s"
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = r4.toString()     // Catch: java.lang.Exception -> La5
            r3[r1] = r5     // Catch: java.lang.Exception -> La5
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r3)     // Catch: java.lang.Exception -> La5
            rg0.b0 r9 = rg0.j1.u()     // Catch: java.lang.Exception -> La5
            com.tencent.mm.storage.r2 r9 = r9.d()     // Catch: java.lang.Exception -> La5
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_WALLETLOCK_FINGERPRINT_FID_LIST_STRING_SYNC     // Catch: java.lang.Exception -> La5
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> La5
            r9.x(r3, r4)     // Catch: java.lang.Exception -> La5
            rg0.b0 r9 = rg0.j1.u()     // Catch: java.lang.Exception -> La5
            com.tencent.mm.storage.r2 r9 = r9.d()     // Catch: java.lang.Exception -> La5
            r9.i(r6)     // Catch: java.lang.Exception -> La5
            return r6
        La5:
            r9 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r9, r0, r3)
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wg4.a.a(java.lang.String):boolean");
    }

    public static void b() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.FingerprintInfoStorage", "clear local fids, stack: %s", new c4());
        j1.u().d().x(y2.USERINFO_WALLETLOCK_FINGERPRINT_FID_LIST_STRING_SYNC, null);
        j1.u().d().i(true);
    }

    public static HashSet c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            HashSet hashSet = new HashSet();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                hashSet.add(jSONArray.getJSONObject(i16).getString("fid"));
            }
            return hashSet;
        } catch (Exception e16) {
            m2.n("MicroMsg.FingerprintInfoStorage", e16, "", new Object[0]);
            return null;
        }
    }

    public static boolean d(String str) {
        JSONArray jSONArray = null;
        String str2 = (String) j1.u().d().m(y2.USERINFO_WALLETLOCK_FINGERPRINT_FID_LIST_STRING_SYNC, null);
        m2.j("MicroMsg.FingerprintInfoStorage", "fid: %s, fidInfoList: %s", str, str2);
        if (str2 != null) {
            try {
                jSONArray = new JSONArray(str2);
            } catch (Exception e16) {
                m2.n("MicroMsg.FingerprintInfoStorage", e16, "", new Object[0]);
            }
        }
        HashSet hashSetC = c(jSONArray);
        return hashSetC != null && hashSetC.contains(str);
    }

    public static boolean e() throws IOException {
        String str;
        yg4.l lVar;
        r2 r2VarD = j1.u().d();
        if (r2VarD == null || (str = (String) r2VarD.m(y2.USERINFO_WALLETLOCK_FINGERPRINT_LAST_BLOCK_TIME_STRING_SYNC, null)) == null) {
            lVar = new yg4.l();
        } else {
            yg4.l lVar2 = new yg4.l();
            lVar2.a(yg4.j.h(str));
            lVar = lVar2;
        }
        if (lVar.f436641a != -1) {
            yg4.j.b(lVar);
            long j16 = lVar.f436642b;
            if (j16 / 1000 < 30) {
                f(lVar.f436641a, j16);
                return true;
            }
            r2 r2VarD2 = j1.u().d();
            if (r2VarD2 != null) {
                r2VarD2.x(y2.USERINFO_WALLETLOCK_FINGERPRINT_LAST_BLOCK_TIME_STRING_SYNC, null);
                r2VarD2.i(true);
            }
        }
        return false;
    }

    public static void f(long j16, long j17) {
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            y2 y2Var = y2.USERINFO_WALLETLOCK_FINGERPRINT_LAST_BLOCK_TIME_STRING_SYNC;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeLong(j16);
                dataOutputStream.writeLong(j17);
                dataOutputStream.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.TimeInfo", e16, "", new Object[0]);
            }
            r2VarD.x(y2Var, yg4.j.a(byteArrayOutputStream.toByteArray()));
            r2VarD.i(true);
        }
    }
}
