package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaPluginCodeInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.a5;
import com.tencent.mm.plugin.appbrand.launching.ua;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.d5;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r53.b4;

/* loaded from: classes8.dex */
public class w0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        String str2;
        if (rg0.j1.a() && map != null) {
            String str3 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.AppID");
            String str4 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.UserName");
            String str5 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.Path");
            String str6 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.URL");
            String str7 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.MD5");
            String str8 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.ExtInfo");
            String str9 = (String) map.get(".sysmsg.DebugAppCodeUpdated.OpenAppInfo.WsEndpoint");
            m2.j("MicroMsg.RemoteDebugCodeUpdateSysCmdMsgListener", "onNewXmlReceived appId %s, userName %s, path %s, url %s, md5 %s, extInfo %s, wsEndpoint:%s", str3, str4, str5, str6, str7, str8, str9);
            if (x8.K0(str3) || x8.K0(str4) || x8.K0(str6)) {
                m2.j("MicroMsg.RemoteDebugCodeUpdateSysCmdMsgListener", "appId = %s, username = %s, codeURL = %s, invalid, return", str3, str4, str6);
                return;
            }
            if (h9.ga().k(str3, 1, str6, str7, 0L, 7200 + x8.i1())) {
                com.tencent.mm.plugin.appbrand.task.s0.B().s(str3, 1);
            }
            LaunchParamsOptional launchParamsOptional = new LaunchParamsOptional();
            launchParamsOptional.f66311f = str8;
            launchParamsOptional.f66315m = str9;
            ((a5) h9.Ma(a5.class)).G0(str3, 1, str8);
            if (x8.K0(str8)) {
                str2 = str5;
            } else {
                WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoA = d5.a(str8);
                List<WxaAttributes$WxaPluginCodeInfo> list = wxaAttributes$WxaVersionInfoA.f73029m;
                List<WxaAttributes$WxaVersionModuleInfo> list2 = wxaAttributes$WxaVersionInfoA.f73031o;
                if (list2 == null || list2.size() <= 0) {
                    str2 = str5;
                    if (list != null && list.size() > 0) {
                        for (WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo : list) {
                            if (!x8.K0(wxaAttributes$WxaPluginCodeInfo.f73019n)) {
                                m2.j("MicroMsg.RemoteDebugCodeUpdateSysCmdMsgListener", "start: dev plugin provider:%s,versionDesc:%s,devUin:%d saveRet:%b", wxaAttributes$WxaPluginCodeInfo.f73012d, wxaAttributes$WxaPluginCodeInfo.f73019n, Integer.valueOf(new rj.v(wxaAttributes$WxaPluginCodeInfo.f73018m).f346451d), Boolean.valueOf(((ua) h9.Ma(ua.class)).O0(wxaAttributes$WxaPluginCodeInfo.f73012d, wxaAttributes$WxaPluginCodeInfo.f73019n, wxaAttributes$WxaPluginCodeInfo.f73018m)));
                            }
                        }
                    }
                } else {
                    for (WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo : list2) {
                        List list3 = wxaAttributes$WxaVersionModuleInfo.f73048i;
                        if (list3 != null && list3.size() > 0) {
                            Iterator it = wxaAttributes$WxaVersionModuleInfo.f73048i.iterator();
                            while (it.hasNext()) {
                                WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo2 = (WxaAttributes$WxaPluginCodeInfo) it.next();
                                if (!x8.K0(wxaAttributes$WxaPluginCodeInfo2.f73019n)) {
                                    m2.j("MicroMsg.RemoteDebugCodeUpdateSysCmdMsgListener", "start: module :%s dev plugin provider:%s,versionDesc:%s,devUin:%d saveRet:%b", wxaAttributes$WxaVersionModuleInfo.f73043d, wxaAttributes$WxaPluginCodeInfo2.f73012d, wxaAttributes$WxaPluginCodeInfo2.f73019n, Integer.valueOf(new rj.v(wxaAttributes$WxaPluginCodeInfo2.f73018m).f346451d), Boolean.valueOf(((ua) h9.Ma(ua.class)).O0(wxaAttributes$WxaPluginCodeInfo2.f73012d, wxaAttributes$WxaPluginCodeInfo2.f73019n, wxaAttributes$WxaPluginCodeInfo2.f73018m)));
                                    str5 = str5;
                                    it = it;
                                }
                            }
                        }
                    }
                    str2 = str5;
                }
            }
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = 1101;
            appBrandStatObject.f82714g = str3 + ":" + str4;
            AppBrandLaunchProxyUI.V6(a3.f181960a, str4, null, str2, 1, -1, appBrandStatObject, null, launchParamsOptional);
        }
    }
}
