package com.tencent.mm.plugin.cdndownloader.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dm.j;
import dm.l;
import ef0.a;
import ef0.c;
import java.util.HashMap;
import java.util.Iterator;
import on1.f;
import org.json.JSONException;
import org.json.JSONObject;
import un1.b;

/* loaded from: classes9.dex */
public class CDNDownloadService extends Service implements a {

    /* renamed from: d, reason: collision with root package name */
    public static f f90133d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f90134e = new b();

    public CDNDownloadService() {
        new un1.a(this);
    }

    public static void a(CDNDownloadService cDNDownloadService, l lVar, String str) {
        cDNDownloadService.getClass();
        if (x8.K0(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            lVar.f214946J = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                ((HashMap) lVar.f214946J).put(next, jSONObject.optString(next));
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.CDNDownloadService", "addVerifyHeaders: " + e16.getMessage(), null);
        }
    }

    public static void b(String str, int i16, int i17, String str2) {
        m2.j("MicroMsg.CDNDownloadService", "updateDownloadState, mediaId = %s, state = %d, errCode= %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        try {
            f90133d.v2(str, i16, i17, str2);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.CDNDownloadService", "updateDownloadState: " + e16, null);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j("MicroMsg.CDNDownloadService", "onBind", null);
        throw new RuntimeException("Access Error!");
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.CDNDownloadService", "onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.CDNDownloadService", "onDestroy", null);
        c.f220814a.c(this);
        g0.INSTANCE.idkeyStat(710L, 1L, 1L, false);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m2.j("MicroMsg.CDNDownloadService", "onUnbind", null);
        return super.onUnbind(intent);
    }
}
