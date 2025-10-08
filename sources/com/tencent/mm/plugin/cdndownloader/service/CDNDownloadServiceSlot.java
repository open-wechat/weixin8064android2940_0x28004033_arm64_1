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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import on1.b;
import on1.f;
import org.json.JSONException;
import org.json.JSONObject;
import un1.c;
import un1.d;
import un1.e;

/* loaded from: classes9.dex */
public class CDNDownloadServiceSlot extends Service implements a {

    /* renamed from: e, reason: collision with root package name */
    public static f f90135e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f90136f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final Map f90137g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public static final j f90138h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f90139i;

    /* renamed from: d, reason: collision with root package name */
    public final b f90140d = new c(this);

    static {
        d dVar = new d();
        f90138h = dVar;
        f90139i = new e(dVar);
    }

    public static void a(CDNDownloadServiceSlot cDNDownloadServiceSlot, l lVar, String str) {
        cDNDownloadServiceSlot.getClass();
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
            m2.e("MicroMsg.CDNDownloadServiceSlot", "addVerifyHeaders: " + e16.getMessage(), null);
        }
    }

    public static void b(String str, int i16, int i17, String str2) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "updateDownloadState, mediaId = %s, state = %d, errCode= %d, errMsg = %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
        try {
            f90135e.v2(str, i16, i17, str2);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.CDNDownloadServiceSlot", "updateDownloadState: " + e16, null);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "onBind", null);
        return this.f90140d;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.CDNDownloadServiceSlot", "onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.CDNDownloadServiceSlot", "onDestroy", null);
        ef0.c.f220814a.c(this);
        g0.INSTANCE.idkeyStat(710L, 1L, 1L, false);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m2.j("MicroMsg.CDNDownloadServiceSlot", "onUnbind", null);
        return super.onUnbind(intent);
    }
}
