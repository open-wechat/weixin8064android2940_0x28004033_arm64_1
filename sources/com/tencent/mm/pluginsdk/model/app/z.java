package com.tencent.mm.pluginsdk.model.app;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class z extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f178928e = {ht4.l0.getCreateSQLs(m.Y1, "AppInfo")};

    /* renamed from: d */
    public final rj.j f178929d;

    public z(ht4.i0 i0Var) {
        super(i0Var, m.Y1, "AppInfo", gl.l0.f250650s1);
        this.f178929d = new mn0.i(50);
        m mVar = new m();
        mVar.field_appId = "wx4310bbd51be7d979";
        if (super.get(mVar, new String[0])) {
            return;
        }
        m mVar2 = new m();
        mVar2.field_appId = "wx4310bbd51be7d979";
        mVar2.field_appName = "weixinfile";
        mVar2.field_packageName = "com.tencent.mm.openapi";
        mVar2.field_status = -1;
        super.insert(mVar2);
    }

    public m G0(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "appId is null", null);
            return null;
        }
        rj.j jVar = this.f178929d;
        m mVar = (m) ((on0.f) jVar).i(str);
        if (mVar == null) {
            mVar = null;
        }
        if (mVar != null && !x8.K0(mVar.field_appId)) {
            return mVar;
        }
        m mVar2 = new m();
        mVar2.field_appId = str;
        if (!super.get(mVar2, new String[0])) {
            return null;
        }
        String str2 = mVar2.field_appId;
        if (str2 != null) {
            ((on0.f) jVar).j(str2, mVar2);
        }
        return mVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String O0(java.lang.String r12, int r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.z.O0(java.lang.String, int):java.lang.String");
    }

    public String R0(m mVar, String str, int i16) {
        if (mVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getIconUrl, appInfo does not exist, appId: %s", str);
            return null;
        }
        if (!mVar.field_appId.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getIconUrl, appInfo.appId: %s not equal appId %s", mVar.field_appId, str);
            return null;
        }
        if (i16 == 1) {
            return mVar.field_appIconUrl;
        }
        if (i16 == 2) {
            return mVar.field_appWatermarkUrl;
        }
        if (i16 == 3) {
            return mVar.R;
        }
        if (i16 == 4) {
            return mVar.f250683y0;
        }
        if (i16 == 5) {
            return mVar.f250665l1;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "hasIconUrl, unknown iconType: %s", Integer.valueOf(i16));
        return null;
    }

    public Cursor S0(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append("select * from AppInfo where ");
        if (i16 != 0) {
            sb6.append(" ( serviceAppInfoFlag & ");
            sb6.append(i16);
            sb6.append(" ) != 0 and ");
        }
        sb6.append(" ( serviceShowFlag & ");
        sb6.append(i17);
        sb6.append(" ) != 0");
        Cursor cursorRawQuery = rawQuery(sb6.toString(), new String[0]);
        if (cursorRawQuery != null) {
            return cursorRawQuery;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getServiceByAppInfoFlagAndShowFlag : cursor is null", null);
        return null;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: d1 */
    public boolean insert(m mVar) {
        if (mVar != null && !x8.K0(mVar.field_appId)) {
            ht4.e0 e0Var = m.Y1;
            if ("wxce6f23b478a3a2a2".equals(mVar.field_appId) || "wx6fa7e3bab7e15415".equals(mVar.field_appId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoStorage", "insert appinfo: %s, %s, %s, %s, %s", mVar.field_appId, mVar.field_appName, Integer.valueOf(mVar.field_serviceShowFlag), Integer.valueOf(mVar.field_appInfoFlag), new com.tencent.mm.sdk.platformtools.c4());
            }
            if (super.insertNotify(mVar, false)) {
                String str = mVar.field_appId;
                doNotify(str, 2, str);
                String str2 = mVar.field_appId;
                if (str2 == null) {
                    return true;
                }
                ((on0.f) this.f178929d).j(str2, mVar);
                return true;
            }
        }
        return false;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: e1 */
    public boolean update(m mVar, String... strArr) {
        if (mVar == null || x8.K0(mVar.field_appId)) {
            return false;
        }
        ht4.e0 e0Var = m.Y1;
        if ("wxce6f23b478a3a2a2".equals(mVar.field_appId) || "wx6fa7e3bab7e15415".equals(mVar.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoStorage", "update appinfo: %s, %s, %s, %s, %s", mVar.field_appId, mVar.field_appName, Integer.valueOf(mVar.field_serviceShowFlag), Integer.valueOf(mVar.field_appInfoFlag), new com.tencent.mm.sdk.platformtools.c4());
        }
        String str = mVar.field_appId;
        if (!x8.K0(str)) {
            ((on0.f) this.f178929d).remove(str);
        }
        boolean zUpdateNotify = super.updateNotify(mVar, false, strArr);
        if (zUpdateNotify) {
            doNotify(mVar.field_appId + "", 3, mVar.field_appId);
        }
        return zUpdateNotify;
    }

    @Override // ht4.l0
    /* renamed from: x0 */
    public boolean delete(m mVar, String... strArr) {
        if (mVar == null || x8.K0(mVar.field_appId)) {
            return false;
        }
        ht4.e0 e0Var = m.Y1;
        if ("wxce6f23b478a3a2a2".equals(mVar.field_appId) || "wx6fa7e3bab7e15415".equals(mVar.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoStorage", "delete appinfo: %s, %s, %s, %s, %s", mVar.field_appId, mVar.field_appName, Integer.valueOf(mVar.field_serviceShowFlag), Integer.valueOf(mVar.field_appInfoFlag), new com.tencent.mm.sdk.platformtools.c4());
        }
        String str = mVar.field_appId;
        if (!x8.K0(str)) {
            ((on0.f) this.f178929d).remove(str);
        }
        boolean zDelete = super.delete((ht4.f0) mVar, false, strArr);
        if (zDelete) {
            doNotify(mVar.field_appId + "", 5, mVar.field_appId);
        }
        return zDelete;
    }
}
