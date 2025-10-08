package com.tencent.mm.plugin.appbrand.task.checkdemo;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.kc;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class d extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f83805d = {l0.getCreateSQLs(c.f83804r, "WxaCheckDemoInfo")};

    public d(i0 i0Var) {
        super(i0Var, c.f83804r, "WxaCheckDemoInfo", kc.f250639h);
    }

    public boolean G0(String str, boolean z16) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", "setWxaCheckDemoInfoData,invalid input %s", str);
            return false;
        }
        c cVar = new c();
        cVar.field_appId = str;
        boolean z17 = get(cVar, new String[0]);
        cVar.field_permissionDemo = z16;
        cVar.field_versiontime = x8.i1();
        if (!(z17 ? update(cVar, new String[0]) : insert(cVar))) {
            return false;
        }
        m2.j("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", "setWxaCheckDemoInfoData appId:%s ok", str);
        return true;
    }

    public void x0() {
        try {
            m2.j("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", "deleteAll", null);
            super.execSQL("WxaCheckDemoInfo", "delete from WxaCheckDemoInfo");
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", e16, " deleteAll Exception", new Object[0]);
        }
    }
}
