package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import r53.a4;

/* loaded from: classes8.dex */
public class v implements a4 {
    public static int b(String str, int i16) {
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("GlobalMsgNewXmlConsumer", "Failed to parse integer: ".concat(str), e16);
            }
        }
        return i16;
    }

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        String str2;
        StringBuilder sb6 = new StringBuilder("ServiceManager.getService(IPluginSensitive.class).getTopPage():");
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).getClass();
        LinkedList linkedList = BusinessStackRecorder.f182702i;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((zt4.c) it.next()).f447408b);
        }
        sb6.append(arrayList.toString());
        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", sb6.toString(), null);
        if (map.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "GlobalMsgNewXmlConsumer values is empty.", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "GlobalMsgNewXmlConsumer consumeNewXml.", null);
        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", map.toString(), null);
        if (rg0.j1.a() && (str2 = (String) map.get(".sysmsg.$type")) != null && str2.equals("globalmsg")) {
            i40.d0 d0Var = new i40.d0();
            d0Var.f266632m = new LiteAppHalfScreenConfig();
            String str3 = (String) map.get(".sysmsg.globalmsg.app_id");
            if (str3 != null && !str3.isEmpty()) {
                d0Var.f266620a = str3;
                String str4 = (String) map.get(".sysmsg.globalmsg.page");
                if (str4 != null) {
                    d0Var.f266621b = str4;
                }
                String str5 = (String) map.get(".sysmsg.globalmsg.query");
                if (str5 != null) {
                    d0Var.f266622c = str5;
                }
                String str6 = (String) map.get(".sysmsg.globalmsg.open_type");
                if (str6 != null) {
                    if (b(str6, 0) != 2) {
                        d0Var.f266628i = 0;
                    } else {
                        d0Var.f266628i = 1;
                    }
                }
                String str7 = (String) map.get(".sysmsg.globalmsg.is_transparent");
                if (str7 != null) {
                    d0Var.f266623d = Boolean.valueOf(str7.isEmpty() ? false : "true".equalsIgnoreCase(str7.trim()));
                }
                String str8 = (String) map.get(".sysmsg.globalmsg.is_forbid_rightgesture");
                if (str8 != null) {
                    d0Var.f266624e = str8.isEmpty() ? false : "true".equalsIgnoreCase(str8.trim());
                }
                String str9 = (String) map.get(".sysmsg.globalmsg.mini_version");
                if (str9 != null) {
                    d0Var.f266625f = str9;
                }
                if (((String) map.get(".sysmsg.globalmsg.height_percent")) != null) {
                    double dB = b(r2, 0) / 100.0d;
                    if (dB > 0.0d && dB <= 1.0d) {
                        d0Var.f266632m.f134917d = dB;
                    }
                }
                String str10 = (String) map.get(".sysmsg.globalmsg.device_type");
                if (str10 != null && !str10.isEmpty() && !str10.equals("0")) {
                    String[] strArrSplit = str10.split(";");
                    ArrayList arrayList2 = new ArrayList();
                    for (String str11 : strArrSplit) {
                        int iB = b(str11.trim(), 0);
                        if (iB <= 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "invalid xml device_type:".concat(str10), null);
                            return null;
                        }
                        arrayList2.add(Integer.valueOf(iB));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "Device type numbers: " + arrayList2.toString(), null);
                    if (!arrayList2.isEmpty() && !arrayList2.contains(2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "not support device_type:".concat(str10), null);
                        return null;
                    }
                }
                HashMap map2 = new HashMap();
                map2.put("chat", Arrays.asList(".ui.chatting.ChattingView", "com.tencent.mm.ui.chatting.variants.ChattingMainUI"));
                String str12 = (String) map.get(".sysmsg.globalmsg.not_show_scene");
                if (str12 != null && !str12.isEmpty() && !str12.equals("0")) {
                    String[] strArrSplit2 = str12.split(";");
                    ArrayList arrayList3 = new ArrayList();
                    for (int i16 = 0; i16 < strArrSplit2.length; i16++) {
                        if (map2.containsKey(strArrSplit2[i16]) && map2.get(strArrSplit2[i16]) != null) {
                            arrayList3.addAll((Collection) map2.get(strArrSplit2[i16]));
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "scenes: " + Arrays.toString(strArrSplit2), null);
                    com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "scenesClass: " + arrayList3.toString(), null);
                    ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).getClass();
                    zt4.b bVar = BusinessStackRecorder.f182699f;
                    zt4.c cVar = (zt4.c) ph5.n0.i0(BusinessStackRecorder.f182702i);
                    String str13 = cVar != null ? cVar.f447408b : null;
                    if (str13 == null) {
                        str13 = "";
                    }
                    if (!str13.isEmpty() && arrayList3.contains(str13)) {
                        com.tencent.mm.sdk.platformtools.m2.j("GlobalMsgNewXmlConsumer", "not support scene:" + arrayList3.toString(), null);
                        return null;
                    }
                }
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(a3.f181960a, d0Var, new u(this));
            }
        }
        return null;
    }
}
