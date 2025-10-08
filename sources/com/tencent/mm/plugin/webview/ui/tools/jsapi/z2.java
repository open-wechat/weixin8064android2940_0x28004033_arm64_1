package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Map;
import org.json.JSONArray;
import wq4.ad2;
import wq4.jp1;
import wq4.ls1;
import wq4.ns1;
import wq4.ps1;
import wq4.th1;
import wq4.vq0;

/* loaded from: classes.dex */
public class z2 implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f175498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175501g;

    public z2(y0 y0Var, Map map, String str, gj4.y2 y2Var) {
        this.f175501g = y0Var;
        this.f175498d = map;
        this.f175499e = str;
        this.f175500f = y2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.webview.ui.tools.jsapi.z2] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [gj4.y2] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.tencent.mm.plugin.webview.ui.tools.jsapi.y0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ?? IntValue;
        gj4.y2 y2Var;
        String str;
        y0 y0Var;
        ad2 ad2Var;
        ?? r06 = this;
        Integer num = (Integer) obj;
        ?? r26 = (Integer) obj2;
        vq0 vq0Var = (vq0) obj4;
        gj4.y2 y2Var2 = r06.f175500f;
        y0 y0Var2 = r06.f175501g;
        Map map = r06.f175498d;
        try {
            IntValue = num.intValue();
            String str2 = r06.f175499e;
            try {
                if (IntValue != 0 || r26.intValue() != 0 || vq0Var == null || vq0Var.getList(1).isEmpty()) {
                    String str3 = "onGetFinderLivePreviewMicCover:ok";
                    gj4.y2 y2Var3 = y2Var2;
                    y0 y0Var3 = y0Var2;
                    map.put("ret", -1);
                    map.put("err_msg", "Invalid input parameters:$errType, $errCode");
                    map.put("requestId", str2);
                    y0Var3.j5(y2Var3, str3, map);
                    r06 = str3;
                    IntValue = y2Var3;
                    r26 = y0Var3;
                } else {
                    JSONArray jSONArray = new JSONArray();
                    ad2 ad2Var2 = (ad2) vq0Var.getList(1).get(0);
                    if (com.tencent.mm.sdk.platformtools.x8.L0(((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6)) && ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)) == null) {
                        map.put("ret", 0);
                        map.put("err_msg", "live mic info is empty!");
                        map.put("requestId", str2);
                        str = "onGetFinderLivePreviewMicCover:ok";
                        y2Var = y2Var2;
                    } else {
                        try {
                            if (com.tencent.mm.sdk.platformtools.x8.L0(((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6))) {
                                try {
                                    lf0.d dVar = new lf0.d();
                                    str = "onGetFinderLivePreviewMicCover:ok";
                                    try {
                                        y2Var = y2Var2;
                                        dVar.e("headurl", ((FinderContact) ((th1) ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)).getCustom(3)).getCustom(0)).getHeadUrl());
                                        dVar.e("nickname", ((FinderContact) ((th1) ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)).getCustom(3)).getCustom(0)).getNickname());
                                        dVar.e("mictype", 2);
                                        jSONArray.put(dVar);
                                        map.put("micInfos", jSONArray);
                                        map.put("ret", 0);
                                        map.put("err_msg", "");
                                        map.put("requestId", str2);
                                    } catch (Exception unused) {
                                        y2Var = y2Var2;
                                        r26 = y0Var2;
                                        r06 = str;
                                        IntValue = y2Var;
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getFinderLivePreviewMicCover ex:${ex.message}", null);
                                        map.put("ret", -1);
                                        map.put("err_msg", "Invalid input parameters:${ex.message}");
                                        map.put("requestId", "");
                                        r26.j5(IntValue, r06, map);
                                        return null;
                                    }
                                } catch (Exception unused2) {
                                    str = "onGetFinderLivePreviewMicCover:ok";
                                }
                            } else {
                                str = "onGetFinderLivePreviewMicCover:ok";
                                y2Var = y2Var2;
                                int i16 = 1;
                                int i17 = 0;
                                while (i17 < ((ns1) ((jp1) ad2Var2.getCustom(i16)).getCustom(30)).getList(6).size()) {
                                    try {
                                        ls1 ls1Var = (ls1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6).get(i17);
                                        if (ls1Var == null || ((th1) ls1Var.getCustom(0)) == null) {
                                            ad2Var = ad2Var2;
                                        } else {
                                            ad2Var = ad2Var2;
                                            if (((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)) != null) {
                                                lf0.d dVar2 = new lf0.d();
                                                y0Var = y0Var2;
                                                try {
                                                    dVar2.e("headurl", ((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)).getHeadUrl());
                                                    dVar2.e("nickname", ((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)).getNickname());
                                                    i16 = 1;
                                                    dVar2.e("mictype", Integer.valueOf(ls1Var.getInteger(1)));
                                                    jSONArray.put(dVar2);
                                                } catch (Exception unused3) {
                                                    r26 = y0Var;
                                                    r06 = str;
                                                    IntValue = y2Var;
                                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getFinderLivePreviewMicCover ex:${ex.message}", null);
                                                    map.put("ret", -1);
                                                    map.put("err_msg", "Invalid input parameters:${ex.message}");
                                                    map.put("requestId", "");
                                                    r26.j5(IntValue, r06, map);
                                                    return null;
                                                }
                                            }
                                            i17++;
                                            y0Var2 = y0Var;
                                            ad2Var2 = ad2Var;
                                        }
                                        y0Var = y0Var2;
                                        i16 = 1;
                                        i17++;
                                        y0Var2 = y0Var;
                                        ad2Var2 = ad2Var;
                                    } catch (Exception unused4) {
                                        y0Var = y0Var2;
                                        r26 = y0Var;
                                        r06 = str;
                                        IntValue = y2Var;
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getFinderLivePreviewMicCover ex:${ex.message}", null);
                                        map.put("ret", -1);
                                        map.put("err_msg", "Invalid input parameters:${ex.message}");
                                        map.put("requestId", "");
                                        r26.j5(IntValue, r06, map);
                                        return null;
                                    }
                                }
                                y0Var = y0Var2;
                                map.put("micInfos", jSONArray);
                                map.put("ret", 0);
                                map.put("err_msg", "");
                                map.put("requestId", str2);
                                y0 y0Var4 = y0Var;
                                String str4 = str;
                                gj4.y2 y2Var4 = y2Var;
                                y0Var4.j5(y2Var4, str4, map);
                                r06 = str4;
                                IntValue = y2Var4;
                                r26 = y0Var4;
                            }
                        } catch (Exception unused5) {
                        }
                    }
                    y0Var = y0Var2;
                    y0 y0Var42 = y0Var;
                    String str42 = str;
                    gj4.y2 y2Var42 = y2Var;
                    y0Var42.j5(y2Var42, str42, map);
                    r06 = str42;
                    IntValue = y2Var42;
                    r26 = y0Var42;
                }
                return null;
            } catch (Exception unused6) {
            }
        } catch (Exception unused7) {
            r06 = "onGetFinderLivePreviewMicCover:ok";
            IntValue = y2Var2;
            r26 = y0Var2;
        }
    }
}
