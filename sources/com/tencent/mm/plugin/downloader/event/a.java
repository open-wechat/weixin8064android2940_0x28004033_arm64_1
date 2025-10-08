package com.tencent.mm.plugin.downloader.event;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.game.luggage.jsevent.i;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.r1;
import hx.h1;
import hx.t1;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import rg0.m;
import z30.k;
import zq.g;
import zq.n;
import zq.o;

/* loaded from: classes9.dex */
public class a extends BroadcastReceiver {
    public a(DownloadEventBus$1 downloadEventBus$1) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        final String strSubstring;
        LinkedList linkedList;
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        os1.a aVar = null;
        m2.j("MicroMsg.DownloadEventBus", action, null);
        if (x8.K0(action)) {
            m2.e("MicroMsg.DownloadEventBus", "action is null or nill, ignore", null);
            return;
        }
        if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
            try {
                strSubstring = intent.getDataString();
            } catch (Exception e16) {
                m2.e("MicroMsg.DownloadEventBus", "%s", c4.c(e16));
                strSubstring = "";
            }
            m2.j("MicroMsg.DownloadEventBus", "get added package name : %s", strSubstring);
            if (x8.K0(strSubstring)) {
                m2.e("MicroMsg.DownloadEventBus", "get installed broadcast, while the package name is null or nil", null);
                return;
            }
            if (strSubstring.startsWith("package:")) {
                strSubstring = strSubstring.substring(8);
            }
            if (!j1.a() || m.s()) {
                m2.e("MicroMsg.DownloadEventBus", "no user login", null);
                return;
            }
            if (action.equals("android.intent.action.PACKAGE_REPLACED")) {
                g.b(h1.class, new o() { // from class: com.tencent.mm.plugin.downloader.event.a$$a
                    @Override // zq.o
                    public final boolean a(n nVar) throws JSONException {
                        ((i) ((h1) nVar)).getClass();
                        String str = strSubstring;
                        if (x8.K0(str)) {
                            return false;
                        }
                        m2.j("MicroMsg.JsApkChannelDispatch", "gamelog. jsapi . onApkReplaced prepare dispatch to web", null);
                        dv2.b bVarD = ((dv2.a) n0.c(dv2.a.class)).d(str);
                        if (bVarD == null) {
                            return false;
                        }
                        ((dv2.a) n0.c(dv2.a.class)).e(str);
                        ns1.c cVar = new ns1.c();
                        cVar.f314004a = bVarD.field_appId;
                        cVar.f314005b = bVarD.field_scene;
                        cVar.f314021r = bVarD.field_ssid;
                        cVar.f314019p = bVarD.field_uiarea;
                        cVar.f314020q = bVarD.field_noticeId;
                        cVar.f314016m = bVarD.field_extInfo;
                        cVar.f314023t = bVarD.field_userSessionId;
                        if (System.currentTimeMillis() - bVarD.field_startTime <= 600000) {
                            ((r1) ((t1) n0.c(t1.class))).getClass();
                            ns1.b.c(5, cVar);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("pkgName", bVarD.field_pkgName);
                            jSONObject.put("state", "task_install_succ");
                            Bundle bundle = new Bundle();
                            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                            bundle.putString("data", jSONObject.toString());
                            ((k) ((j0) n0.c(j0.class))).getClass();
                            ToolsProcessIPCService.a(bundle, mj4.a.class, null);
                            com.tencent.mm.plugin.game.luggage.jsevent.o.f131383a.a(bundle);
                            m2.j("MicroMsg.JsApkChannelDispatch", "gamelog. jsapi . onApkReplaced dispatch to web", null);
                            return false;
                        } catch (JSONException unused) {
                            return false;
                        }
                    }
                });
            }
            os1.b bVarF = m0.f();
            if (bVarF == null) {
                linkedList = null;
            } else if (x8.K0(strSubstring)) {
                m2.e("MicroMsg.FileDownloadInfoStorage", "Null or nil PakcageName", null);
                linkedList = null;
            } else {
                Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where packageName=? order by downloadId desc", strSubstring);
                linkedList = new LinkedList();
                if (cursorRawQuery != null) {
                    if (cursorRawQuery.moveToFirst()) {
                        do {
                            os1.a aVar2 = new os1.a();
                            aVar2.convertFrom(cursorRawQuery);
                            linkedList.add(aVar2);
                        } while (cursorRawQuery.moveToNext());
                    }
                    cursorRawQuery.close();
                }
            }
            if (x8.L0(linkedList)) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                os1.a aVar3 = (os1.a) it.next();
                if (aVar3.field_fileType == 1) {
                    aVar = aVar3;
                    break;
                }
            }
            if (aVar != null) {
                c.a(9, aVar.field_downloadId);
            }
        }
    }
}
