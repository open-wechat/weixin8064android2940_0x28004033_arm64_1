package com.tencent.mm.plugin.appbrand.task.checkdemo;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ox;
import wq4.px;

@ve0.a
/* loaded from: classes8.dex */
class b implements com.tencent.mm.ipcinvoker.j {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        int i16;
        c cVar;
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback error invalid appid ", null);
            rVar.a(new IPCBoolean(false));
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask invoke appId:%s", iPCString.f64406d);
        d dVarDa = h9.da();
        if (dVarDa == null) {
            m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask invoke storage null!", null);
            rVar.a(new IPCBoolean(false));
            return;
        }
        String str = iPCString.f64406d;
        try {
            cVar = new c();
            cVar.field_appId = str;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", e16, "get with appId(%s)", str);
        }
        if (dVarDa.get(cVar, new String[0])) {
            m2.j("MicroMsg.AppBrandTaskWxaCheckDemoInfoStorage", "found info with appId(%s) versiontime(%d)", str, Long.valueOf(cVar.field_versiontime));
            i16 = x8.H1(cVar.field_versiontime) > 86400 ? 0 : cVar.field_permissionDemo ? 2 : 1;
        }
        m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask invoke permissionDemo:%d", Integer.valueOf(i16));
        if (i16 != 0) {
            if (i16 == 2) {
                rVar.a(new IPCBoolean(true));
                return;
            } else {
                rVar.a(new IPCBoolean(false));
                return;
            }
        }
        l lVar = new l();
        ox oxVar = new ox();
        oxVar.f406864d = iPCString.f64406d;
        oxVar.f406865e = null;
        oxVar.f406866f = null;
        lVar.f66574a = oxVar;
        lVar.f66575b = new px();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/checkdemoinfo";
        lVar.f66577d = 1124;
        m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask request", null);
        c3.d(lVar.a(), new a(this, rVar, iPCString), true);
    }
}
