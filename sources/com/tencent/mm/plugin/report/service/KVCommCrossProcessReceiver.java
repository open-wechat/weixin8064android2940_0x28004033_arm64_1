package com.tencent.mm.plugin.report.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mars.smc.SmcLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.Queue;
import rg0.j1;

/* loaded from: classes11.dex */
public class KVCommCrossProcessReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f148792a;

    /* renamed from: b, reason: collision with root package name */
    public static String f148793b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile long f148794c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile int f148795d;

    /* renamed from: e, reason: collision with root package name */
    public static final BroadCastData f148796e;

    /* renamed from: f, reason: collision with root package name */
    public static final Queue f148797f;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f148798g;

    static {
        r rVar = new r("kv_report");
        f148792a = rVar;
        rVar.setLogging(false);
        f148793b = "";
        f148794c = 10000;
        f148795d = -1;
        f148796e = new BroadCastData();
        f148797f = new LinkedList();
        f148798g = new Object();
    }

    public static boolean a(long j16) {
        long j17;
        try {
            if (f148795d > 0) {
                BroadCastData broadCastData = f148796e;
                if (broadCastData.f148786e.size() + broadCastData.f148787f.size() + broadCastData.f148785d.size() >= f148795d) {
                    return true;
                }
            }
            BroadCastData broadCastData2 = f148796e;
            synchronized (broadCastData2.f148788g) {
                j17 = broadCastData2.f148788g[0];
            }
            if (j17 + j16 >= 307200) {
                m2.j("MicroMsg.KVCommCrossProcessReceiver", "KV data size > 300K.", null);
                return true;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.KVCommCrossProcessReceiver", "checkExceedCacheItemCountLimit e = %s", e16);
        }
        return false;
    }

    public static void b() {
        boolean z16;
        synchronized (f148798g) {
            z16 = ((LinkedList) f148797f).size() > 0;
        }
        if (z16) {
            q3 q3Var = f148792a;
            q3Var.sendMessageDelayed(q3Var.obtainMessage(1), 0L);
            return;
        }
        q3 q3Var2 = f148792a;
        if (q3Var2.hasMessages(1) || a3.f181967h) {
            return;
        }
        q3Var2.sendMessageDelayed(q3Var2.obtainMessage(1), f148794c);
    }

    public static void c() {
        BroadCastData broadCastData = f148796e;
        if (broadCastData.f148785d.isEmpty() && broadCastData.f148786e.isEmpty() && broadCastData.f148787f.isEmpty()) {
            return;
        }
        ((LinkedList) f148797f).offer(new BroadCastData(broadCastData));
        broadCastData.f148785d.clear();
        broadCastData.f148786e.clear();
        broadCastData.f148787f.clear();
        synchronized (broadCastData.f148788g) {
            broadCastData.f148788g[0] = 0;
        }
    }

    public static void d() {
        q3 q3Var = f148792a;
        if (q3Var == null || a3.f181967h) {
            return;
        }
        q3Var.sendMessageDelayed(q3Var.obtainMessage(1), 0L);
    }

    public static void e(KVReportDataInfo kVReportDataInfo) {
        long j16 = kVReportDataInfo.f148799d;
        synchronized (f148798g) {
            String str = kVReportDataInfo.f148801f;
            long length = (str != null ? ((str.length() * 2) + 2 + 3 + 4) & (-4) : 4) + 12 + 16;
            String str2 = kVReportDataInfo.f148801f;
            if (str2 != null && str2.getBytes(StandardCharsets.UTF_8).length > 7168) {
                m2.n("MicroMsg.KVCommCrossProcessReceiver", new Throwable(), "kv data too large: %s", Long.valueOf(length));
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (length >= 102400) {
                m2.n("MicroMsg.KVCommCrossProcessReceiver", new Throwable(), "kv data too large: %s, invalid data = %s", Long.valueOf(length), kVReportDataInfo.f148801f);
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (length >= 307200) {
                m2.e("MicroMsg.KVCommCrossProcessReceiver", "kv data too large: %s, invalid data = %s", Long.valueOf(length), kVReportDataInfo.f148801f);
                throw new OutOfMemoryError("kv data too large: " + length);
            }
            if (f148794c == 0 || a(length)) {
                c();
            }
            BroadCastData broadCastData = f148796e;
            broadCastData.f148785d.add(kVReportDataInfo);
            String str5 = kVReportDataInfo.f148801f;
            broadCastData.a((str5 != null ? ((str5.length() * 2) + 2 + 3 + 4) & (-4) : 4) + 12 + 16 + 4);
        }
        b();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.KVCommCrossProcessReceiver", "onReceive intent == null", null);
            return;
        }
        s sVar = new s(this, intent);
        if (j1.i().f345513a.f345603d || SmcLogic.sInitiated) {
            f148792a.post(sVar);
        } else {
            j1.i().c(new t(this, sVar));
        }
    }
}
