package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.autogen.mmdata.rpt.WxaRecentTaskPanelReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class b1 {
    public static void a(String str, String str2, int i16, String str3, String str4, String str5) {
        Object[] objArr = {str, str2, Integer.valueOf(i16), str3, str4, str5};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.AppBrandTaskReport", "reportTaskAction appId:%s, taskSessionId:%s, action:%d, actionNode:%s, ActionScene:%s, extraData:%s", objArr);
        WxaRecentTaskPanelReportStruct wxaRecentTaskPanelReportStruct = new WxaRecentTaskPanelReportStruct();
        wxaRecentTaskPanelReportStruct.f60137d = wxaRecentTaskPanelReportStruct.b("AppId", str, true);
        wxaRecentTaskPanelReportStruct.f60138e = wxaRecentTaskPanelReportStruct.b("TaskSessionId", str2, true);
        wxaRecentTaskPanelReportStruct.f60139f = i16;
        wxaRecentTaskPanelReportStruct.f60140g = wxaRecentTaskPanelReportStruct.b("ActionNote", str3, true);
        wxaRecentTaskPanelReportStruct.f60141h = wxaRecentTaskPanelReportStruct.b("ActionScene", str4, true);
        wxaRecentTaskPanelReportStruct.f60142i = System.currentTimeMillis();
        wxaRecentTaskPanelReportStruct.f60143j = wxaRecentTaskPanelReportStruct.b("ExtraData", str5, true);
        wxaRecentTaskPanelReportStruct.k();
    }
}
