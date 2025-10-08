package com.tencent.mm.plugin.appbrand.launching;

import android.util.ArrayMap;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes8.dex */
public final class e8 {

    /* renamed from: a */
    public static final e8 f79710a = new e8();

    public final boolean a(String appId, int i16, int i17) {
        com.tencent.mm.plugin.appbrand.appcache.k kVar;
        kotlin.jvm.internal.o.g(appId, "appId");
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(i16)) {
            return true;
        }
        com.tencent.mm.plugin.appbrand.appcache.l lVar = (com.tencent.mm.plugin.appbrand.appcache.l) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appcache.l.class);
        lVar.getClass();
        com.tencent.mm.plugin.appbrand.appcache.i iVar = new com.tencent.mm.plugin.appbrand.appcache.i();
        iVar.field_appId = appId;
        iVar.field_appVersion = i17;
        if (!lVar.get(iVar, new String[0])) {
            com.tencent.mm.plugin.appbrand.appcache.j jVar = com.tencent.mm.plugin.appbrand.appcache.k.f71232e;
            iVar.field_isSeparatedPluginsUsed = -1;
        }
        com.tencent.mm.plugin.appbrand.appcache.j jVar2 = com.tencent.mm.plugin.appbrand.appcache.k.f71232e;
        int i18 = iVar.field_isSeparatedPluginsUsed;
        jVar2.getClass();
        com.tencent.mm.plugin.appbrand.appcache.k[] kVarArrValues = com.tencent.mm.plugin.appbrand.appcache.k.values();
        int length = kVarArrValues.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length) {
                kVar = null;
                break;
            }
            kVar = kVarArrValues[i19];
            if (kVar.f71235d == i18) {
                break;
            }
            i19++;
        }
        if (kVar == null) {
            kVar = com.tencent.mm.plugin.appbrand.appcache.k.f71233f;
        }
        int iOrdinal = kVar.ordinal();
        return iOrdinal == 0 || iOrdinal == 2;
    }

    public final Map b(WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, String appId, boolean z16) {
        kotlin.jvm.internal.o.g(wxaAttributes$WxaVersionInfo, "<this>");
        kotlin.jvm.internal.o.g(appId, "appId");
        List list = wxaAttributes$WxaVersionInfo.f73031o;
        boolean z17 = true;
        if (!(list == null || list.isEmpty())) {
            ArrayMap arrayMap = new ArrayMap(wxaAttributes$WxaVersionInfo.f73031o.size());
            for (WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo : wxaAttributes$WxaVersionInfo.f73031o) {
                if (z16) {
                    List list2 = wxaAttributes$WxaVersionModuleInfo.f73050n;
                    if (!(list2 == null || list2.isEmpty())) {
                        List wxaWidgetInfoList = wxaAttributes$WxaVersionModuleInfo.f73050n;
                        kotlin.jvm.internal.o.f(wxaWidgetInfoList, "wxaWidgetInfoList");
                        for (WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo : ph5.n0.D0(wxaWidgetInfoList, new d8())) {
                            if (wxaAttributes$WxaWidgetInfo.f73053d <= 23) {
                                break;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    List list3 = wxaAttributes$WxaVersionModuleInfo.f73048i;
                    if (list3 == null || list3.isEmpty()) {
                        wxaAttributes$WxaWidgetInfo = new WxaAttributes$WxaWidgetInfo();
                        wxaAttributes$WxaWidgetInfo.f73053d = 4;
                        wxaAttributes$WxaWidgetInfo.f73054e = wxaAttributes$WxaVersionModuleInfo.f73044e;
                    } else {
                        wxaAttributes$WxaWidgetInfo = new WxaAttributes$WxaWidgetInfo();
                        wxaAttributes$WxaWidgetInfo.f73054e = wxaAttributes$WxaVersionModuleInfo.f73049m;
                        wxaAttributes$WxaWidgetInfo.f73053d = 13;
                        wxaAttributes$WxaWidgetInfo.f73055f = new LinkedList(wxaAttributes$WxaVersionModuleInfo.f73048i);
                    }
                } else {
                    wxaAttributes$WxaWidgetInfo = new WxaAttributes$WxaWidgetInfo();
                    wxaAttributes$WxaWidgetInfo.f73053d = 4;
                    wxaAttributes$WxaWidgetInfo.f73054e = wxaAttributes$WxaVersionModuleInfo.f73044e;
                }
                arrayMap.put(wxaAttributes$WxaVersionModuleInfo.f73043d, wxaAttributes$WxaWidgetInfo);
            }
            return arrayMap;
        }
        if (!z16) {
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo2 = new WxaAttributes$WxaWidgetInfo();
            wxaAttributes$WxaWidgetInfo2.f73053d = 0;
            wxaAttributes$WxaWidgetInfo2.f73054e = wxaAttributes$WxaVersionInfo.f73026g;
            ArrayMap arrayMap2 = new ArrayMap();
            arrayMap2.put(ModulePkgInfo.MAIN_MODULE_NAME, wxaAttributes$WxaWidgetInfo2);
            return arrayMap2;
        }
        List list4 = wxaAttributes$WxaVersionInfo.f73036t;
        if (list4 == null || list4.isEmpty()) {
            List list5 = wxaAttributes$WxaVersionInfo.f73029m;
            if (list5 != null && !list5.isEmpty()) {
                z17 = false;
            }
            if (z17) {
                WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo3 = new WxaAttributes$WxaWidgetInfo();
                wxaAttributes$WxaWidgetInfo3.f73053d = 0;
                wxaAttributes$WxaWidgetInfo3.f73054e = wxaAttributes$WxaVersionInfo.f73026g;
                ArrayMap arrayMap3 = new ArrayMap();
                arrayMap3.put(ModulePkgInfo.MAIN_MODULE_NAME, wxaAttributes$WxaWidgetInfo3);
                return arrayMap3;
            }
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo4 = new WxaAttributes$WxaWidgetInfo();
            wxaAttributes$WxaWidgetInfo4.f73054e = wxaAttributes$WxaVersionInfo.f73035s;
            wxaAttributes$WxaWidgetInfo4.f73053d = 12;
            wxaAttributes$WxaWidgetInfo4.f73055f = new LinkedList(wxaAttributes$WxaVersionInfo.f73029m);
            ArrayMap arrayMap4 = new ArrayMap();
            arrayMap4.put(ModulePkgInfo.MAIN_MODULE_NAME, wxaAttributes$WxaWidgetInfo4);
            return arrayMap4;
        }
        List widgetInfoList = wxaAttributes$WxaVersionInfo.f73036t;
        kotlin.jvm.internal.o.f(widgetInfoList, "widgetInfoList");
        for (Object obj : ph5.n0.D0(widgetInfoList, new c8())) {
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo5 = (WxaAttributes$WxaWidgetInfo) obj;
            if (wxaAttributes$WxaWidgetInfo5.f73053d <= 23) {
                List list6 = wxaAttributes$WxaWidgetInfo5.f73055f;
                if (list6 != null && !list6.isEmpty()) {
                    z17 = false;
                }
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils", "WxaVersionInfo.pickAppropriateWidgetInfoList appId(" + appId + ") module(FALSE) split_plugin(TRUE) widgetInfo.wxaPluginCodeInfo isNullOrEmpty", null);
                    wxaAttributes$WxaWidgetInfo5.f73055f = wxaAttributes$WxaVersionInfo.f73029m;
                }
                ArrayMap arrayMap5 = new ArrayMap();
                arrayMap5.put(ModulePkgInfo.MAIN_MODULE_NAME, obj);
                return arrayMap5;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
