package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes4.dex */
public final class ua extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f80367d = {ht4.l0.getCreateSQLs(ta.f80329s, "PluginDevLaunchInfo")};

    public ua(ht4.i0 i0Var) {
        super(i0Var, ta.f80329s, "PluginDevLaunchInfo", gl.b9.f248543h);
    }

    public long G0(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("PluginDevLaunchInfoStorage", "getDevKey appId null", null);
            return 0L;
        }
        ta taVar = new ta();
        taVar.field_appId = str;
        taVar.field_versionDesc = str2;
        if (super.get(taVar, ta.f80328r)) {
            com.tencent.mm.sdk.platformtools.m2.j("PluginDevLaunchInfoStorage", "getDevKey appId:%s,versionDesc:%s success devKey:%d", str, str2, Long.valueOf(taVar.field_devKey));
            return taVar.field_devKey;
        }
        com.tencent.mm.sdk.platformtools.m2.j("PluginDevLaunchInfoStorage", "getDevKey appId:%s,versionDesc:%s fail", str, str2);
        return 0L;
    }

    public boolean O0(String str, String str2, long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        ta taVar = new ta();
        taVar.field_appId = str;
        taVar.field_versionDesc = str2;
        taVar.field_devKey = j16;
        if (!super.get(taVar, ta.f80328r)) {
            boolean zInsert = super.insert(taVar);
            com.tencent.mm.sdk.platformtools.m2.j("PluginDevLaunchInfoStorage", "setPluginInfo insert appId:%s,versionDesc:%s,devUin:%d ret:%b", str, str2, Long.valueOf(j16), Boolean.valueOf(zInsert));
            return zInsert;
        }
        taVar.field_devKey = j16;
        boolean zUpdate = super.update(taVar, new String[0]);
        com.tencent.mm.sdk.platformtools.m2.j("PluginDevLaunchInfoStorage", "setPluginInfo update appId:%s,versionDesc:%s,devUin:%d ret:%b", str, str2, Long.valueOf(j16), Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean x0(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        ta taVar = new ta();
        taVar.field_appId = str;
        taVar.field_versionDesc = str2;
        return super.delete(taVar, ta.f80328r);
    }
}
