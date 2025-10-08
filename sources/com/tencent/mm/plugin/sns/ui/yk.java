package com.tencent.mm.plugin.sns.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class yk {

    /* renamed from: a, reason: collision with root package name */
    public xk f161745a;

    /* renamed from: b, reason: collision with root package name */
    public int f161746b;

    /* renamed from: c, reason: collision with root package name */
    public final BroadcastReceiver f161747c;

    public yk() {
        wk wkVar = new wk(this);
        this.f161747c = wkVar;
        this.f161746b = b();
        SnsMethodCalculate.markStartTimeMs("registerBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        SnsMethodCalculate.markStartTimeMs("unregisterBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(wkVar);
        } catch (IllegalArgumentException unused) {
        }
        SnsMethodCalculate.markEndTimeMs("unregisterBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(wkVar, intentFilter);
        SnsMethodCalculate.markEndTimeMs("registerBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
    }

    public static /* synthetic */ int a(yk ykVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        int i16 = ykVar.f161746b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        return i16;
    }

    public final int b() {
        NetworkInfo networkInfoB;
        boolean zIsConnected;
        int i16;
        SnsMethodCalculate.markStartTimeMs("currentNetworkStatus", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (!nt4.d.f314665h) {
            networkInfoB = com.tencent.mm.sdk.platformtools.w4.b(context);
        } else if (nt4.d.f314660c == null) {
            networkInfoB = com.tencent.mm.sdk.platformtools.w4.b(context);
            nt4.d.f314660c = networkInfoB;
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            com.tencent.mm.sdk.platformtools.m2.j("NetWorkCache", "getActiveNetworkInfoFromCache", null);
            networkInfoB = nt4.d.f314660c;
        }
        try {
            zIsConnected = networkInfoB.isConnected();
        } catch (Exception unused) {
            zIsConnected = false;
        }
        if (!zIsConnected) {
            i16 = 1;
        } else if (com.tencent.mm.sdk.platformtools.w4.z(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            i16 = 5;
        } else if (com.tencent.mm.sdk.platformtools.w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            i16 = 2;
        } else if (com.tencent.mm.sdk.platformtools.w4.p(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            i16 = 3;
        } else {
            if (!com.tencent.mm.sdk.platformtools.w4.q(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsNetworkMgr", "failed and return 4g", null);
            }
            i16 = 4;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsNetworkMgr", "currentNetworkStatus:%s", Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("currentNetworkStatus", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        return i16;
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        SnsMethodCalculate.markStartTimeMs("unregisterBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f161747c);
        } catch (IllegalArgumentException unused) {
        }
        SnsMethodCalculate.markEndTimeMs("unregisterBroadcastReceiver", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        this.f161745a = null;
        this.f161746b = 1;
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
    }
}
