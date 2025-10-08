package com.tencent.mm.platformtools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import bv4.n0;
import com.tencent.mm.app.z;
import com.tencent.mm.booter.MMReceivers$ConnectionReceiver;
import com.tencent.mm.booter.k;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.base.stub.WXEntryActivity;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.QbCallBackBroadcast;
import eo.h;
import java.util.ArrayList;
import java.util.HashMap;
import kw.m;
import lw.i0;
import rd5.t0;
import yy0.j;

/* loaded from: classes9.dex */
public class BroadcastHelper implements k {
    private static final String TAG = "MicroMsg.BroadcastHelper";

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f68220a = 0;
    private static HashMap<String, BroadcastReceiver> broadcastReceiverHashMap = new HashMap<>();

    public static void registerBroadcast(BroadcastReceiver broadcastReceiver, String str) {
        registerBroadcast(broadcastReceiver, new String[]{str}, new String[0], 0);
    }

    public static void unRegisterBroadcast(BroadcastReceiver broadcastReceiver) {
        m2.j(TAG, "unRegisterBroadcast: ".concat(broadcastReceiver.getClass().getSimpleName()), null);
        a3.f181960a.unregisterReceiver(broadcastReceiver);
    }

    @Override // com.tencent.mm.booter.k
    public void registerBroadcasts() {
        m2.j(TAG, "registerBroadcasts(), process:%s", z.f51272c);
        if (a3.s()) {
            if (h.c(24)) {
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.tencent.mm.booter.MMReceivers$ConnectionReceiver
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        NetworkInfo activeNetworkInfo;
                        Process.myPid();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConnectionReceiver", "onReceive threadID: " + Thread.currentThread().getId(), null);
                        if (context == null) {
                            return;
                        }
                        if (!n.a(context, "connection", true)) {
                            MMReceivers$AlarmReceiver.c(context);
                            com.tencent.mm.sdk.platformtools.m2.b();
                            return;
                        }
                        if (((ArrayList) com.tencent.mm.network.u2.k().f68020e).isEmpty()) {
                            return;
                        }
                        try {
                            activeNetworkInfo = ((ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConnectionReceiver", "getActiveNetworkInfo failed. exception: %s", e16.getMessage());
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo != null && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConnectionReceiver", "NetworkAvailable: true", null);
                            com.tencent.mm.network.u2.l(context, true, activeNetworkInfo.getTypeName(), activeNetworkInfo.getSubtypeName());
                            return;
                        }
                        Object[] objArr = new Object[1];
                        objArr[0] = activeNetworkInfo == null ? "null" : activeNetworkInfo.getState();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConnectionReceiver", "NetworkAvailable: false, state:%s", objArr);
                        String subtypeName = LiteAppCenter.FRAMEWORK_TYPE_NONE;
                        String typeName = activeNetworkInfo == null ? LiteAppCenter.FRAMEWORK_TYPE_NONE : activeNetworkInfo.getTypeName();
                        if (activeNetworkInfo != null) {
                            subtypeName = activeNetworkInfo.getSubtypeName();
                        }
                        com.tencent.mm.network.u2.l(context, false, typeName, subtypeName);
                    }
                };
                broadcastReceiverHashMap.put(MMReceivers$ConnectionReceiver.class.getSimpleName(), broadcastReceiver);
                registerBroadcast(broadcastReceiver, "android.net.conn.CONNECTIVITY_CHANGE");
            }
            v0.f182545a.l();
        }
        if (a3.q()) {
            v0.f182545a.l();
            if (h.c(26)) {
                WXEntryActivity.EntryReceiver entryReceiver = new WXEntryActivity.EntryReceiver();
                broadcastReceiverHashMap.put(WXEntryActivity.EntryReceiver.class.getSimpleName(), entryReceiver);
                if (h.a(33)) {
                    registerBroadcast(entryReceiver, new String[]{ConstantsAPI.ACTION_HANDLE_APP_REGISTER, ConstantsAPI.ACTION_HANDLE_APP_UNREGISTER});
                } else {
                    registerBroadcast(entryReceiver, new String[]{ConstantsAPI.ACTION_HANDLE_APP_REGISTER, ConstantsAPI.ACTION_HANDLE_APP_UNREGISTER}, 2);
                }
                ((m) ((i0) n0.c(i0.class))).getClass();
                QbCallBackBroadcast qbCallBackBroadcast = new QbCallBackBroadcast();
                broadcastReceiverHashMap.put("com.tencent.mm.ui.tools.QbCallBackBroadcast", qbCallBackBroadcast);
                if (h.a(33)) {
                    registerBroadcast(qbCallBackBroadcast, "com.tencent.mm.qb");
                } else {
                    registerBroadcast(qbCallBackBroadcast, "com.tencent.mm.qb", 2);
                }
            }
        }
        ((t0) t0.f344539d).g(new j(this));
    }

    @Override // com.tencent.mm.booter.k
    public void unRegisterBroadcasts() {
        m2.j(TAG, "unRegisterBroadcasts()", null);
        try {
            if (a3.s()) {
                if (h.c(24)) {
                    unRegisterBroadcast((MMReceivers$ConnectionReceiver) broadcastReceiverHashMap.get(MMReceivers$ConnectionReceiver.class.getSimpleName()));
                }
                v0.f182545a.m();
            }
            if (a3.q()) {
                v0.f182545a.m();
                if (h.c(26)) {
                    unRegisterBroadcast((WXEntryActivity.EntryReceiver) broadcastReceiverHashMap.get(WXEntryActivity.EntryReceiver.class.getSimpleName()));
                    unRegisterBroadcast(broadcastReceiverHashMap.get("com.tencent.mm.ui.tools.QbCallBackBroadcast"));
                }
            }
        } catch (Exception e16) {
            m2.e(TAG, "unRegisterBroadcasts() Exception = %s ", e16.getMessage());
        }
    }

    public static void registerBroadcast(BroadcastReceiver broadcastReceiver, String str, int i16) {
        registerBroadcast(broadcastReceiver, new String[]{str}, new String[0], i16);
    }

    public static void registerBroadcast(BroadcastReceiver broadcastReceiver, String[] strArr) {
        registerBroadcast(broadcastReceiver, strArr, new String[0], 0);
    }

    public static void registerBroadcast(BroadcastReceiver broadcastReceiver, String[] strArr, int i16) {
        registerBroadcast(broadcastReceiver, strArr, new String[0], i16);
    }

    public static void registerBroadcast(BroadcastReceiver broadcastReceiver, String[] strArr, String[] strArr2, int i16) {
        m2.j(TAG, "registerBroadcast: ".concat(broadcastReceiver.getClass().getSimpleName()), null);
        IntentFilter intentFilter = new IntentFilter();
        if (!x8.N0(strArr)) {
            for (String str : strArr) {
                intentFilter.addAction(str);
            }
        }
        if (!x8.N0(strArr2)) {
            for (String str2 : strArr2) {
                intentFilter.addCategory(str2);
            }
        }
        if (!h.a(33) && i16 != 0) {
            a3.f181960a.registerReceiver(broadcastReceiver, intentFilter, i16);
        } else {
            a3.f181960a.registerReceiver(broadcastReceiver, intentFilter);
        }
    }
}
