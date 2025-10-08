package com.tencent.mm.plugin.lite.logic;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteapp.gen.DownloadAction;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.OtherAction;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.Mars;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.plugin.lite.storage.LiteAppConfigInfo;
import com.tencent.mm.plugin.lite.utils.LiteAppReporterDependencyImpl;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class LiteAppUDRCheckService implements wv4.h {
    private static final String TAG = "MicroMsg.LiteApp.LiteAppUDRCheckService";
    private List<String> liteAppProjectIdList;

    public static HashMap<String, Object> configCheckParameters() {
        HashMap<String, Object> map = new HashMap<>();
        try {
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0.r().s(null);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "configCheckParameters baselibInfo: %s", wxaLiteAppBaselibInfoS);
            String[] strArrSplit = LiteAppCenter.getBaseLibVersionByPath(wxaLiteAppBaselibInfoS.path).split("\\.");
            long j16 = 0;
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                j16 += Long.parseLong(strArrSplit[i16]) << (((strArrSplit.length - i16) - 1) * 10);
            }
            map.put("baselib_version", Long.valueOf(j16));
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "getParameter: %s", map);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, e16.toString(), null);
        }
        return map;
    }

    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public HashMap<String, Object> getParameter() {
        return configCheckParameters();
    }

    @Override // wv4.h
    public String getProjectId() {
        return null;
    }

    @Override // wv4.h
    public List<String> getProjectIdList() {
        if (!a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "not in main process.", null);
            return new ArrayList();
        }
        if (this.liteAppProjectIdList == null) {
            z0 z0VarR = z0.r();
            z0VarR.getClass();
            this.liteAppProjectIdList = new ArrayList(new CopyOnWriteArraySet(z0VarR.f135459f));
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "getProjectIdList: " + this.liteAppProjectIdList, null);
        return this.liteAppProjectIdList;
    }

    @Override // wv4.h
    public void haveSpecifiedResource(String str, String str2, int i16, int i17, int i18) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "haveSpecifiedResource projectId: %s, name: %s, version: %d", str, str2, Integer.valueOf(i16));
        if (i17 == 1002) {
            WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, str2);
            if (wxUdrResourceMa == null) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "haveSpecifiedResource hava no local resource.", null);
                return;
            }
            int i19 = wxUdrResourceMa.version;
            if (i19 != i16) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "haveSpecifiedResource local resource version: %d, specified resource version: %d", Integer.valueOf(i19), Integer.valueOf(i16));
            } else {
                postProcess(wxUdrResourceMa);
            }
        }
    }

    @Override // wv4.h
    public void onCallBackCheckSuccess(String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onCallBackCheckSuccess projectId: %s, name: %s, version: %d, type: %s", str, str2, Integer.valueOf(i16), uDRConstants$UDRResourceScene.toString());
        z0 z0VarR = z0.r();
        z0VarR.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check success. resource name: %s. version: %d. type: %s.", str, str2, Integer.valueOf(i16), uDRConstants$UDRResourceScene.name());
        if (uDRConstants$UDRResourceScene == UDRConstants$UDRResourceScene.Check) {
            c2 c2Var = (c2) ((ConcurrentHashMap) z0VarR.f135458e).get(str);
            LiteAppReporter liteAppReporter = (LiteAppReporter) ((ConcurrentHashMap) z0VarR.f135460g).get(str);
            if (str.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                if (str2.equals(FlattProperty.PROC_MM)) {
                    if (c2Var != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c2Var.f135300e = jCurrentTimeMillis;
                        c2Var.f135301f = jCurrentTimeMillis;
                    }
                    if (liteAppReporter != null) {
                        liteAppReporter.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_SUCCESS, "Ilink");
                        return;
                    }
                    return;
                }
                return;
            }
            if (str2.equals(FlattProperty.PROC_MM)) {
                if (c2Var != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    c2Var.f135300e = jCurrentTimeMillis2;
                    c2Var.f135301f = jCurrentTimeMillis2;
                }
                if (liteAppReporter != null) {
                    liteAppReporter.logStart(StartAction.CHECK_PACKAGE_UPDATE_SUCCESS, "Ilink");
                }
            }
        }
    }

    @Override // wv4.h
    public void onCallBackFail(int i16, int i17, String str, String str2, int i18, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) throws JSONException {
        String str3;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onCallBackFail projectId: %s, name: %s, version: %d, errNo: %d, errCode: %d, type: %s", str, str2, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17), uDRConstants$UDRResourceScene.toString());
        z0 z0VarR = z0.r();
        z0VarR.getClass();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check fail. resource name: %s, version: %d, errNo: %d, errCode: %d. type: %s", str, str2, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17), uDRConstants$UDRResourceScene.name());
        if (uDRConstants$UDRResourceScene != UDRConstants$UDRResourceScene.Check) {
            if (uDRConstants$UDRResourceScene == UDRConstants$UDRResourceScene.PeriodCheck) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) z0VarR.f135461h;
                LiteAppReporter liteAppReporter = (LiteAppReporter) concurrentHashMap.get(str);
                if (liteAppReporter != null) {
                    concurrentHashMap.remove(str);
                    HashMap<String, String> map = new HashMap<>();
                    str3 = "liteapp: %s udr resource exists, but liteapp global config resource not exists, need update. resource version: %d, item version: %d";
                    map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str2);
                    map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(i18));
                    map.put("errNo", String.valueOf(i16));
                    map.put("errCode", String.valueOf(i17));
                    liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE_FAILED, "Ilink", map);
                } else {
                    str3 = "liteapp: %s udr resource exists, but liteapp global config resource not exists, need update. resource version: %d, item version: %d";
                }
                y20.k kVar = y20.k.f428762d;
                if (i16 == 1) {
                    if (str.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS = z0VarR.s(null);
                        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, FlattProperty.PROC_MM);
                        if (wxUdrResourceMa != null) {
                            if (wxaLiteAppBaselibInfoS == null || wxaLiteAppBaselibInfoS.iLinkVersion != wxUdrResourceMa.version) {
                                Object[] objArr = new Object[3];
                                objArr[0] = str;
                                objArr[1] = Integer.valueOf(wxUdrResourceMa.version);
                                objArr[2] = Integer.valueOf(wxaLiteAppBaselibInfoS != null ? wxaLiteAppBaselibInfoS.iLinkVersion : 0);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp resource not exists, need update. resource version: %d, item version: %d", objArr);
                                z0VarR.H(wxUdrResourceMa);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (str.equals(LiteAppConfigMgr.LITE_APP_GLOBAL_CONFIG)) {
                        LiteAppConfigInfo liteAppEngineConfigInfo = LiteAppConfigMgr.getInstance().getLiteAppEngineConfigInfo();
                        WxUdrResource wxUdrResourceMa2 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "engineConfig");
                        if (wxUdrResourceMa2 != null && (liteAppEngineConfigInfo == null || liteAppEngineConfigInfo.field_iLinkVersion != wxUdrResourceMa2.version)) {
                            Object[] objArr2 = new Object[3];
                            objArr2[0] = str;
                            objArr2[1] = Integer.valueOf(wxUdrResourceMa2.version);
                            objArr2[2] = Integer.valueOf(liteAppEngineConfigInfo == null ? 0 : liteAppEngineConfigInfo.field_iLinkVersion);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp engine config resource not exists, need update. resource version: %d, item version: %d", objArr2);
                            z0VarR.H(wxUdrResourceMa2);
                        }
                        LiteAppConfigInfo liteAppGlobalConfigInfo = LiteAppConfigMgr.getInstance().getLiteAppGlobalConfigInfo();
                        WxUdrResource wxUdrResourceMa3 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "config");
                        if (wxUdrResourceMa3 != null) {
                            if (liteAppGlobalConfigInfo == null || liteAppGlobalConfigInfo.field_iLinkVersion != wxUdrResourceMa3.version) {
                                Object[] objArr3 = new Object[3];
                                objArr3[0] = str;
                                objArr3[1] = Integer.valueOf(wxUdrResourceMa3.version);
                                objArr3[2] = Integer.valueOf(liteAppGlobalConfigInfo != null ? liteAppEngineConfigInfo.field_iLinkVersion : 0);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", str3, objArr3);
                                z0VarR.H(wxUdrResourceMa3);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LiteAppConfigInfo liteAppConfigInfo = LiteAppConfigMgr.getInstance().getLiteAppConfigInfo(str);
                    WxUdrResource wxUdrResourceMa4 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "config");
                    if (wxUdrResourceMa4 != null && (liteAppConfigInfo == null || liteAppConfigInfo.field_iLinkVersion != wxUdrResourceMa4.version)) {
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = str;
                        objArr4[1] = Integer.valueOf(wxUdrResourceMa4.version);
                        objArr4[2] = Integer.valueOf(liteAppConfigInfo == null ? 0 : liteAppConfigInfo.field_iLinkVersion);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp config resource not exists, need update. resource version: %d, item version: %d", objArr4);
                        z0VarR.H(wxUdrResourceMa4);
                    }
                    WxaLiteAppInfo wxaLiteAppInfoX = z0VarR.x(str, null);
                    WxUdrResource wxUdrResourceMa5 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, FlattProperty.PROC_MM);
                    if (wxUdrResourceMa5 != null) {
                        if (wxaLiteAppInfoX == null || wxaLiteAppInfoX.iLinkVersion != wxUdrResourceMa5.version) {
                            Object[] objArr5 = new Object[3];
                            objArr5[0] = str;
                            objArr5[1] = Integer.valueOf(wxUdrResourceMa5.version);
                            objArr5[2] = Integer.valueOf(wxaLiteAppInfoX != null ? wxaLiteAppInfoX.iLinkVersion : 0);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp resource not exists, need update. resource version: %d, item version: %d", objArr5);
                            z0VarR.H(wxUdrResourceMa5);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        c2 c2Var = (c2) ((ConcurrentHashMap) z0VarR.f135458e).get(str);
        LiteAppReporter liteAppReporter2 = (LiteAppReporter) ((ConcurrentHashMap) z0VarR.f135460g).get(str);
        if (str.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
            com.tencent.mm.plugin.lite.api.f fVar = (com.tencent.mm.plugin.lite.api.f) ((ConcurrentHashMap) z0VarR.f135462i).get(LiteAppCenter.LITE_APP_BASE_LIB);
            WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS2 = z0.r().s(null);
            if (str2 == null || str2.equals(FlattProperty.PROC_MM)) {
                y20.k kVar2 = y20.k.f428762d;
                if (i16 == 1) {
                    WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoS3 = z0VarR.s(null);
                    WxUdrResource wxUdrResourceMa6 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, FlattProperty.PROC_MM);
                    if (wxUdrResourceMa6 == null || (wxaLiteAppBaselibInfoS3 != null && wxaLiteAppBaselibInfoS3.iLinkVersion == wxUdrResourceMa6.version)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check success, url is null, no need update", str);
                        if (liteAppReporter2 != null) {
                            liteAppReporter2.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_NO_NEED, "Ilink");
                        }
                        if (fVar != null) {
                            if (wxaLiteAppBaselibInfoS2 != null) {
                                fVar.b(wxaLiteAppBaselibInfoS2, 1);
                                return;
                            } else {
                                fVar.a(2);
                                return;
                            }
                        }
                        return;
                    }
                    Object[] objArr6 = new Object[3];
                    objArr6[0] = str;
                    objArr6[1] = Integer.valueOf(wxUdrResourceMa6.version);
                    objArr6[2] = Integer.valueOf(wxaLiteAppBaselibInfoS3 != null ? wxaLiteAppBaselibInfoS3.iLinkVersion : 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp resource not exists, need update. resource version: %d, item version: %d", objArr6);
                    if (c2Var != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c2Var.f135300e = jCurrentTimeMillis;
                        c2Var.f135301f = jCurrentTimeMillis;
                    }
                    if (liteAppReporter2 != null) {
                        liteAppReporter2.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_SUCCESS, "Ilink");
                    }
                    z0VarR.H(wxUdrResourceMa6);
                    return;
                }
                if (i16 == 2 || i16 == 4 || i16 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check fail, url is null, errorType:%d, errorCode:%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
                    if (liteAppReporter2 != null) {
                        liteAppReporter2.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_FAILED, "Ilink", i16);
                    }
                    if (fVar != null) {
                        fVar.a(2);
                        return;
                    }
                    return;
                }
                switch (i16) {
                    case 1000:
                    case 1001:
                    case 1002:
                    case 1003:
                    case 1004:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check fail, url is null, errorType:%d, errorCode:%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
                        if (liteAppReporter2 != null) {
                            liteAppReporter2.logOther(OtherAction.CHECK_BASE_LIBRARY_UPDATE_FAILED, "Ilink", i16);
                        }
                        if (fVar != null) {
                            fVar.a(2);
                            break;
                        }
                        break;
                    default:
                        switch (i16) {
                            case 2000:
                            case 2001:
                            case 2002:
                            case 2003:
                            case 2004:
                            case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                            case TXLiveConstants.PLAY_EVT_PLAY_END /* 2006 */:
                            case TXLiveConstants.PLAY_EVT_PLAY_LOADING /* 2007 */:
                            case 2008:
                            case TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION /* 2009 */:
                            case TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC /* 2010 */:
                            case TXLiveConstants.PLAY_EVT_CHANGE_ROTATION /* 2011 */:
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                g0Var.e(20752, "0", true, true);
                                g0Var.B(1293L, 95L, 1L);
                                if (liteAppReporter2 != null) {
                                    liteAppReporter2.logDownload(DownloadAction.DOWNLOAD_BASE_LIBRARY_FAILED, i18);
                                }
                                if (fVar != null) {
                                    fVar.a(5);
                                    break;
                                }
                                break;
                        }
                }
                return;
            }
            return;
        }
        if (str.equals(LiteAppConfigMgr.LITE_APP_GLOBAL_CONFIG)) {
            if (str2 == null || str2.equals(FlattProperty.PROC_MM)) {
                y20.k kVar3 = y20.k.f428762d;
                if (i16 == 1) {
                    LiteAppConfigInfo liteAppEngineConfigInfo2 = LiteAppConfigMgr.getInstance().getLiteAppEngineConfigInfo();
                    WxUdrResource wxUdrResourceMa7 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "engineConfig");
                    if (wxUdrResourceMa7 != null && (liteAppEngineConfigInfo2 == null || liteAppEngineConfigInfo2.field_iLinkVersion != wxUdrResourceMa7.version)) {
                        Object[] objArr7 = new Object[3];
                        objArr7[0] = str;
                        objArr7[1] = Integer.valueOf(wxUdrResourceMa7.version);
                        objArr7[2] = Integer.valueOf(liteAppEngineConfigInfo2 == null ? 0 : liteAppEngineConfigInfo2.field_iLinkVersion);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp engine config resource not exists, need update. resource version: %d, item version: %d", objArr7);
                        z0VarR.H(wxUdrResourceMa7);
                    }
                    LiteAppConfigInfo liteAppGlobalConfigInfo2 = LiteAppConfigMgr.getInstance().getLiteAppGlobalConfigInfo();
                    WxUdrResource wxUdrResourceMa8 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "config");
                    if (wxUdrResourceMa8 != null) {
                        if (liteAppGlobalConfigInfo2 == null || liteAppGlobalConfigInfo2.field_iLinkVersion != wxUdrResourceMa8.version) {
                            Object[] objArr8 = new Object[3];
                            objArr8[0] = str;
                            objArr8[1] = Integer.valueOf(wxUdrResourceMa8.version);
                            objArr8[2] = Integer.valueOf(liteAppGlobalConfigInfo2 != null ? liteAppEngineConfigInfo2.field_iLinkVersion : 0);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp global config resource not exists, need update. resource version: %d, item version: %d", objArr8);
                            z0VarR.H(wxUdrResourceMa8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        WxaLiteAppInfo wxaLiteAppInfoX2 = z0VarR.x(str, null);
        if (str2 == null || str2.equals(FlattProperty.PROC_MM)) {
            y20.k kVar4 = y20.k.f428762d;
            if (i16 != 1) {
                if (i16 == 2 || i16 == 4 || i16 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check fail, url is null, errorType:%d, errorCode:%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
                    if (c2Var != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        c2Var.f135300e = jCurrentTimeMillis2;
                        c2Var.f135301f = jCurrentTimeMillis2;
                    }
                    if (liteAppReporter2 != null) {
                        liteAppReporter2.logStart(StartAction.CHECK_PACKAGE_UPDATE_FAILED, "Ilink", i16);
                    }
                    com.tencent.mm.plugin.lite.api.h hVar = z0VarR.f135456c;
                    if (hVar != null) {
                        ((v1) hVar).fail(str, 2);
                        return;
                    }
                    return;
                }
                switch (i16) {
                    case 1000:
                    case 1001:
                    case 1002:
                    case 1003:
                    case 1004:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check fail, url is null, errorType:%d, errorCode:%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
                        if (c2Var != null) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            c2Var.f135300e = jCurrentTimeMillis3;
                            c2Var.f135301f = jCurrentTimeMillis3;
                        }
                        if (liteAppReporter2 != null) {
                            liteAppReporter2.logStart(StartAction.CHECK_PACKAGE_UPDATE_FAILED, "Ilink", i16);
                        }
                        com.tencent.mm.plugin.lite.api.h hVar2 = z0VarR.f135456c;
                        if (hVar2 != null) {
                            ((v1) hVar2).fail(str, 2);
                            break;
                        }
                        break;
                    default:
                        switch (i16) {
                            case 2000:
                            case 2001:
                            case 2002:
                            case 2003:
                            case 2004:
                            case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                            case TXLiveConstants.PLAY_EVT_PLAY_END /* 2006 */:
                            case TXLiveConstants.PLAY_EVT_PLAY_LOADING /* 2007 */:
                            case 2008:
                            case TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION /* 2009 */:
                            case TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC /* 2010 */:
                            case TXLiveConstants.PLAY_EVT_CHANGE_ROTATION /* 2011 */:
                                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                g0Var2.e(20752, "0", true, true);
                                g0Var2.B(1293L, 95L, 1L);
                                if (liteAppReporter2 != null) {
                                    liteAppReporter2.logDownload(DownloadAction.DOWNLOAD_PACKAGE_FAILED, i18);
                                }
                                com.tencent.mm.plugin.lite.api.h hVar3 = z0VarR.f135456c;
                                if (hVar3 != null) {
                                    ((v1) hVar3).fail(str, 2);
                                    break;
                                }
                                break;
                        }
                }
                return;
            }
            LiteAppConfigInfo liteAppConfigInfo2 = LiteAppConfigMgr.getInstance().getLiteAppConfigInfo(str);
            WxUdrResource wxUdrResourceMa9 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, "config");
            if (wxUdrResourceMa9 != null && (liteAppConfigInfo2 == null || liteAppConfigInfo2.field_iLinkVersion != wxUdrResourceMa9.version)) {
                Object[] objArr9 = new Object[3];
                objArr9[0] = str;
                objArr9[1] = Integer.valueOf(wxUdrResourceMa9.version);
                objArr9[2] = Integer.valueOf(liteAppConfigInfo2 == null ? 0 : liteAppConfigInfo2.field_iLinkVersion);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp config resource not exists, need update. resource version: %d, item version: %d", objArr9);
                z0VarR.H(wxUdrResourceMa9);
            }
            if (c2Var != null) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                c2Var.f135300e = jCurrentTimeMillis4;
                c2Var.f135301f = jCurrentTimeMillis4;
            }
            WxaLiteAppInfo wxaLiteAppInfoX3 = z0VarR.x(str, null);
            WxUdrResource wxUdrResourceMa10 = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(str, FlattProperty.PROC_MM);
            if (wxUdrResourceMa10 != null) {
                if (wxaLiteAppInfoX3 == null || wxaLiteAppInfoX3.iLinkVersion != wxUdrResourceMa10.version) {
                    Object[] objArr10 = new Object[3];
                    objArr10[0] = str;
                    objArr10[1] = Integer.valueOf(wxUdrResourceMa10.version);
                    objArr10[2] = Integer.valueOf(wxaLiteAppInfoX3 != null ? wxaLiteAppInfoX3.iLinkVersion : 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr resource exists, but liteapp resource not exists, need update. resource version: %d, item version: %d", objArr10);
                    if (liteAppReporter2 != null) {
                        liteAppReporter2.logStart(StartAction.CHECK_PACKAGE_UPDATE_SUCCESS, "Ilink");
                    }
                    z0VarR.H(wxUdrResourceMa10);
                    return;
                }
                List list = wxUdrResourceMa10.f184896y;
                if (list != null && !list.isEmpty()) {
                    z0VarR.j(str, wxUdrResourceMa10.f184896y);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check success, url is null, no need update", str);
            if (liteAppReporter2 != null) {
                liteAppReporter2.logStart(StartAction.CHECK_PACKAGE_UPDATE_NO_NEED, "Ilink");
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) z0VarR.f135464k;
            if (concurrentHashMap2.containsKey(str) && !((List) concurrentHashMap2.get(str)).isEmpty()) {
                ((ConcurrentHashMap) z0VarR.f135463j).put(str, wxaLiteAppInfoX3);
                return;
            }
            com.tencent.mm.plugin.lite.api.h hVar4 = z0VarR.f135456c;
            if (hVar4 != null) {
                if (wxaLiteAppInfoX2 == null) {
                    ((v1) hVar4).fail(str, 2);
                } else {
                    ((v1) hVar4).success(wxaLiteAppInfoX2, 1);
                    z0VarR.k(str);
                }
            }
        }
    }

    @Override // wv4.h
    public void onCallBackStartPeriod(String str) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onCallBackStartPeriod projectId: %s", str);
        z0 z0VarR = z0.r();
        z0VarR.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr start period.", str);
        LiteAppReporter liteAppReporter = LiteAppReporterDependencyImpl.INSTANCE.getLiteAppReporter(str);
        ((ConcurrentHashMap) z0VarR.f135461h).put(str, liteAppReporter);
        liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE, "Ilink");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        z0VarR.K(arrayList, Mars.CerName_Ilink, true);
    }

    @Override // wv4.h
    public void onCallBackSuccess(String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onCallBackSuccess projectId: %s, name: %s, version: %d, type: %s", str, str2, Integer.valueOf(i16), uDRConstants$UDRResourceScene.toString());
        z0 z0VarR = z0.r();
        z0VarR.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp: %s udr check and download success. resource name: %s. version: %d. type: %s", str, str2, Integer.valueOf(i16), uDRConstants$UDRResourceScene.name());
        if (uDRConstants$UDRResourceScene == UDRConstants$UDRResourceScene.PeriodCheck) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) z0VarR.f135461h;
            LiteAppReporter liteAppReporter = (LiteAppReporter) concurrentHashMap.get(str);
            if (liteAppReporter != null) {
                concurrentHashMap.remove(str);
                HashMap<String, String> map = new HashMap<>();
                map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str2);
                map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(i16));
                liteAppReporter.logOther(OtherAction.BATCH_CHECK_PACKAGE_UPDATE_SUCCESS, "Ilink", map);
            }
        }
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource wxUdrResource) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "postProcess projectId: %s, name: %s, version: %d", wxUdrResource.f184878d, wxUdrResource.f184879e, Integer.valueOf(wxUdrResource.version));
        z0.r().H(wxUdrResource);
    }
}
