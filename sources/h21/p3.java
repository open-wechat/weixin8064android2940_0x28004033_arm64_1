package h21;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.WxaAttrStorageNotifyEvent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import wq4.u07;
import wq4.v07;

/* loaded from: classes4.dex */
public abstract class p3 extends ht4.l0 {

    /* renamed from: d */
    public final ht4.i0 f258287d;

    public p3(ht4.i0 i0Var, String str, String[] strArr) {
        super(i0Var, b5.f258121x1, str, strArr);
        this.f258287d = i0Var;
    }

    public static boolean d1(String str, String str2) {
        if (TextUtils.isEmpty(str) != TextUtils.isEmpty(str2)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (str2 == null) {
            str2 = "";
        }
        return iHashCode == str2.hashCode();
    }

    public static com.tencent.mm.protobuf.g r1(b5 b5Var) {
        byte[] bArrH;
        if (b5Var == null) {
            bArrH = new byte[0];
        } else {
            String str = b5Var.field_syncVersion;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            bArrH = x8.h(str);
        }
        return new com.tencent.mm.protobuf.g(bArrH, 0, bArrH.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G0(int r18, wq4.cg r19, java.util.List r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r19
            r2 = r20
            java.lang.String r3 = "MicroMsg.WxaAttrStorage"
            java.util.LinkedList r4 = r0.f396373d
            int r4 = r4.size()
            ht4.i0 r5 = r1.f258287d
            r8 = 1
            if (r4 > r8) goto L16
            r9 = -1
            goto L24
        L16:
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r9 = r4.getId()
            long r9 = r5.b(r9)
        L24:
            java.util.LinkedList r4 = new java.util.LinkedList
            r4.<init>()
            r11 = 0
            java.util.LinkedList r0 = r0.f396373d     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L79
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L79
            r12 = r11
        L31:
            boolean r13 = r0.hasNext()     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            if (r13 == 0) goto L6a
            java.lang.Object r13 = r0.next()     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            wq4.x07 r13 = (wq4.x07) r13     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            java.lang.String r14 = "batchSyncInGroup, scene(%d), flushAttrs(%s)"
            r15 = 2
            java.lang.Object[] r15 = new java.lang.Object[r15]     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            java.lang.Integer r16 = java.lang.Integer.valueOf(r18)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            r15[r11] = r16     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            java.lang.String r6 = r13.f413899d     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            r15[r8] = r6     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r15)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            java.lang.String r6 = r13.f413899d     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            com.tencent.mm.protobuf.g r7 = r13.f413900e     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            java.util.LinkedList r14 = r13.f413901f     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            boolean r6 = r1.e1(r6, r7, r14, r11)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            r12 = r12 | r6
            if (r12 == 0) goto L31
            java.lang.String r6 = r13.f413899d     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            if (r6 != 0) goto L31
            java.lang.String r6 = r13.f413899d     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            r4.add(r6)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L77
            goto L31
        L6a:
            r6 = -1
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 == 0) goto L8d
            r5.h(r9)
            goto L8d
        L74:
            r0 = move-exception
            r11 = r12
            goto L7a
        L77:
            r0 = move-exception
            goto L9f
        L79:
            r0 = move-exception
        L7a:
            java.lang.String r6 = "batchUpdateWithProto fail: %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L77
            com.tencent.mm.sdk.platformtools.m2.e(r3, r6, r0)     // Catch: java.lang.Throwable -> L77
            r6 = -1
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 == 0) goto L8c
            r5.h(r9)
        L8c:
            r12 = r11
        L8d:
            int r0 = r4.size()
            if (r0 <= 0) goto L9e
            if (r2 == 0) goto L98
            r2.addAll(r4)
        L98:
            java.lang.String r0 = "batch"
            r2 = 3
            r1.doNotify(r0, r2, r4)
        L9e:
            return r12
        L9f:
            r2 = -1
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 == 0) goto La8
            r5.h(r9)
        La8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h21.p3.G0(int, wq4.cg, java.util.List):boolean");
    }

    public b5 G1(String str, String... strArr) {
        b5 b5Var;
        if (x8.K0(str) || !str.endsWith("@app")) {
            return null;
        }
        try {
            Cursor cursorK = this.f258287d.k(getTableName(), x8.N0(strArr) ? null : strArr, String.format(Locale.US, "%s=?", "usernameHash"), new String[]{String.valueOf(str.hashCode())}, null, null, null, 2);
            if (cursorK == null) {
                if (cursorK != null) {
                    cursorK.close();
                }
                return null;
            }
            try {
                if (cursorK.moveToFirst()) {
                    b5Var = new b5();
                    b5Var.convertFrom(cursorK);
                    b5Var.field_username = str;
                } else {
                    b5Var = null;
                }
                cursorK.close();
                return b5Var;
            } finally {
            }
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaAttrStorage", e16, "queryWithUsername", new Object[0]);
            return null;
        }
    }

    public final boolean J1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("syncTimeSecond", (Long) 0L);
        return this.f258287d.e(getTableName(), contentValues, String.format(Locale.US, "%s=?", "appId"), new String[]{str}) > 0;
    }

    public boolean K1(String str, v07 v07Var) {
        b5 b5VarV1;
        String str2 = null;
        if (!x8.K0(str) && (b5VarV1 = v1(str, gl.d4.COL_USERNAME)) != null) {
            str2 = b5VarV1.field_username;
        }
        if (TextUtils.isEmpty(str2)) {
            Iterator it = v07Var.f412145e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                u07 u07Var = (u07) it.next();
                if ("UserName".equalsIgnoreCase(u07Var.f411212d)) {
                    str2 = u07Var.f411213e;
                    break;
                }
            }
            if (TextUtils.isEmpty(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorage", "updateAttrsWithProto appId=%s, username EMPTY", str);
                return false;
            }
        }
        return e1(str2, v07Var.f412144d, v07Var.f412145e, true);
    }

    @Override // ht4.l0
    /* renamed from: M1 */
    public final boolean updateNotify(b5 b5Var, boolean z16, String... strArr) {
        if (!x8.N0(strArr)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strArr.length) {
                    break;
                }
                if (strArr[i16].equals(gl.d4.COL_USERNAME)) {
                    strArr[i16] = "usernameHash";
                    b5Var.field_usernameHash = b5Var.field_username.hashCode();
                    break;
                }
                i16++;
            }
        }
        boolean zUpdateNotify = super.updateNotify(b5Var, false, strArr);
        if (zUpdateNotify && z16 && !TextUtils.isEmpty(b5Var.field_username)) {
            doNotify("single", 3, b5Var.field_username);
        }
        return zUpdateNotify;
    }

    public boolean O0() {
        ht4.i0 i0Var = this.f258287d;
        return (i0Var == null || i0Var.m()) ? false : true;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0 */
    public boolean delete(b5 b5Var, boolean z16, String... strArr) {
        if (!x8.K0(b5Var.field_username)) {
            b5Var.field_usernameHash = b5Var.field_username.hashCode();
        }
        boolean zDelete = super.delete((ht4.f0) b5Var, false, strArr);
        if (zDelete && z16 && !TextUtils.isEmpty(b5Var.field_username)) {
            doNotify("single", 5, b5Var.field_username);
        }
        return zDelete;
    }

    public boolean S0(String str, boolean z16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorage", "delete with invalid username", null);
            return false;
        }
        b5 b5Var = new b5();
        b5Var.field_username = str;
        return delete(b5Var, z16, new String[0]);
    }

    @Override // ht4.q0
    public void doNotify(String str, int i16, Object obj) {
        super.doNotify(str, i16, obj);
        new WxaAttrStorageNotifyEvent(str, i16, obj).e();
    }

    public boolean e1(String str, com.tencent.mm.protobuf.g gVar, List list, boolean z16) {
        if (x8.L0(list)) {
            return false;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d", str, Integer.valueOf(list.size()));
        }
        b5 b5Var = new b5();
        b5Var.field_username = str;
        boolean z17 = !get(b5Var, gl.d4.COL_USERNAME);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d, doInsert:%b", str, Integer.valueOf(list.size()), Boolean.valueOf(z17));
        }
        Iterator it = list.iterator();
        boolean zX0 = false;
        while (it.hasNext()) {
            u07 u07Var = (u07) it.next();
            if (u07Var != null) {
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d, doInsert:%b, applyFieldChange(%s):start", str, Integer.valueOf(list.size()), Boolean.valueOf(z17), u07Var.f411212d);
                }
                zX0 |= x0(b5Var, u07Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d, doInsert:%b, applyFieldChange(%s):%b", str, Integer.valueOf(list.size()), Boolean.valueOf(z17), u07Var.f411212d, Boolean.valueOf(zX0));
            }
        }
        b5Var.field_syncTimeSecond = x8.i1();
        b5Var.field_syncVersion = x8.l(gVar == null ? new byte[0] : gVar.f181696a);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d, doInsert:%b, apply:%b", str, Integer.valueOf(list.size()), Boolean.valueOf(z17), Boolean.valueOf(zX0));
        }
        if (!zX0) {
            updateNotify(b5Var, false, gl.d4.COL_USERNAME);
        } else if (z17) {
            insertNotify(b5Var, z16);
        } else {
            updateNotify(b5Var, z16, gl.d4.COL_USERNAME);
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrStorage", "flushAttrs username:%s, list.size:%d, doInsert:%b, apply:%b, complete", str, Integer.valueOf(list.size()), Boolean.valueOf(z17), Boolean.valueOf(zX0));
        }
        return zX0;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: g1 */
    public boolean get(b5 b5Var, String... strArr) {
        if (!x8.N0(strArr)) {
            int i16 = 0;
            while (true) {
                if (i16 >= strArr.length) {
                    break;
                }
                if (strArr[i16].equals(gl.d4.COL_USERNAME)) {
                    strArr[i16] = "usernameHash";
                    b5Var.field_usernameHash = b5Var.field_username.hashCode();
                    break;
                }
                i16++;
            }
        }
        return super.get(b5Var, strArr);
    }

    @Override // ht4.l0
    /* renamed from: m1 */
    public final boolean insertNotify(b5 b5Var, boolean z16) {
        b5Var.field_usernameHash = b5Var.field_username.hashCode();
        super.insertNotify(b5Var, false);
        boolean z17 = G1(b5Var.field_username, "appId") != null;
        if (z17 && z16 && !TextUtils.isEmpty(b5Var.field_username)) {
            doNotify("single", 2, b5Var.field_username);
            doNotify("single", 3, b5Var.field_username);
        }
        return z17;
    }

    public b5 v1(String str, String... strArr) {
        b5 b5Var = null;
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f258287d.k(getTableName(), x8.N0(strArr) ? null : strArr, String.format(Locale.US, "%s=?", "appId"), new String[]{str}, null, null, null, 2);
        if (cursorK == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorage", "queryWithAppId(%s) null==cursor", str);
            return null;
        }
        if (cursorK.moveToFirst()) {
            b5Var = new b5();
            b5Var.convertFrom(cursorK);
            b5Var.field_appId = str;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorage", "queryWithAppId(%s) !cursor.moveToFirst()", str);
        }
        cursorK.close();
        return b5Var;
    }

    public boolean x0(b5 b5Var, u07 u07Var) {
        int iO;
        if ("NickName".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_nickname)) {
            String str = u07Var.f411213e;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            b5Var.field_nickname = str;
            return true;
        }
        if ("BrandIconURL".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_brandIconURL)) {
            b5Var.field_brandIconURL = u07Var.f411213e;
            return true;
        }
        if ("BigHeadImgUrl".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_bigHeadURL)) {
            b5Var.field_bigHeadURL = u07Var.f411213e;
            return true;
        }
        if ("SmallHeadImgUrl".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_smallHeadURL)) {
            b5Var.field_smallHeadURL = u07Var.f411213e;
            return true;
        }
        if ("Signature".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_signature)) {
            b5Var.field_signature = u07Var.f411213e;
            return true;
        }
        if ("WxAppOpt".equals(u07Var.f411212d) && (iO = x8.O(u07Var.f411213e, 0)) != b5Var.field_appOpt) {
            b5Var.field_appOpt = iO;
            return true;
        }
        if ("RegisterSource".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_registerSource)) {
            b5Var.field_registerSource = u07Var.f411213e;
            return true;
        }
        if ("WxaAppInfo".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_appInfo)) {
            b5Var.field_appInfo = u07Var.f411213e;
            try {
                JSONObject jSONObject = new JSONObject(u07Var.f411213e);
                b5Var.field_appId = jSONObject.getString("Appid");
                b5Var.field_roundedSquareIconURL = jSONObject.getString("RoundedSquareIconUrl");
                b5Var.field_shortNickname = jSONObject.optString("ShortNickName");
            } catch (Exception unused) {
            }
            return true;
        }
        if ("WxaAppVersionInfo".equalsIgnoreCase(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_versionInfo)) {
            b5Var.field_versionInfo = u07Var.f411213e;
            return true;
        }
        if ("BindWxaInfo".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_bindWxaInfo)) {
            b5Var.field_bindWxaInfo = u07Var.f411213e;
            return true;
        }
        if ("WxaAppDynamic".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_dynamicInfo)) {
            b5Var.field_dynamicInfo = u07Var.f411213e;
            return true;
        }
        if ("MMBizMenu".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_bizMenu)) {
            b5Var.field_bizMenu = u07Var.f411213e;
            return true;
        }
        if ("PassThroughInfo".equals(u07Var.f411212d) && !d1(u07Var.f411213e, b5Var.field_passThroughInfo)) {
            b5Var.field_passThroughInfo = u07Var.f411213e;
            return true;
        }
        if (!"StablePassThroughInfo".equals(u07Var.f411212d) || d1(u07Var.f411213e, b5Var.field_stablePassThroughInfo)) {
            return false;
        }
        b5Var.field_stablePassThroughInfo = u07Var.f411213e;
        return true;
    }
}
