package xm2;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.mm.ConnectRecord;
import com.tencent.mars.mm.ConnectRecordSerializer;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderNetworkStatusStatistic$ScreenLockBroadcastReceiver;
import com.tencent.mm.plugin.finder.video.FinderNetworkStatusStatistic$WifiBroadcastReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import oh5.l;
import ph5.b1;
import tq4.lf;
import wq4.cs0;
import wq4.ds0;
import wq4.dw0;
import wq4.hs0;
import wq4.is0;
import wq4.wb0;

/* loaded from: classes9.dex */
public final class i4 {

    /* renamed from: h, reason: collision with root package name */
    public static is0 f424956h;

    /* renamed from: i, reason: collision with root package name */
    public static Runnable f424957i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f424958j;

    /* renamed from: m, reason: collision with root package name */
    public static int f424961m;

    /* renamed from: a, reason: collision with root package name */
    public static final i4 f424949a = new i4();

    /* renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424950b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424951c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424952d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424953e = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424954f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public static final CopyOnWriteArrayList f424955g = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    public static final c4 f424959k = new c4();

    /* renamed from: l, reason: collision with root package name */
    public static boolean f424960l = true;

    /* renamed from: n, reason: collision with root package name */
    public static final FinderNetworkStatusStatistic$WifiBroadcastReceiver f424962n = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.video.FinderNetworkStatusStatistic$WifiBroadcastReceiver
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            NetworkInfo networkInfo;
            o.g(context, "context");
            o.g(intent, "intent");
            if (o.b("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction()) && (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) != null && networkInfo.getType() == 1) {
                if (networkInfo.isConnected()) {
                    ((a) ((v) n0.c(v.class))).lc("wifi_connect", b1.d(new l("view_id", "finder_version_psm_base_report")), 32016);
                } else {
                    ((a) ((v) n0.c(v.class))).lc("wifi_disconnect", b1.d(new l("view_id", "finder_version_psm_base_report")), 32016);
                }
            }
        }
    };

    /* renamed from: o, reason: collision with root package name */
    public static final FinderNetworkStatusStatistic$ScreenLockBroadcastReceiver f424963o = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.finder.video.FinderNetworkStatusStatistic$ScreenLockBroadcastReceiver
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            o.g(context, "context");
            o.g(intent, "intent");
            String action = intent.getAction();
            if (o.b("android.intent.action.SCREEN_OFF", action)) {
                ((a) ((v) n0.c(v.class))).lc("lock_screen", b1.d(new l("view_id", "finder_version_psm_base_report")), 32016);
            } else if (o.b("android.intent.action.SCREEN_ON", action)) {
                ((a) ((v) n0.c(v.class))).lc("unlock_screen", b1.d(new l("view_id", "finder_version_psm_base_report")), 32016);
            }
        }
    };

    public static final void a(i4 i4Var) {
        synchronized (i4Var) {
            if (f424956h == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "cacheStatusToFile for generateClientStatus.", null);
                f424956h = i4Var.d();
            }
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                is0 is0Var = f424956h;
                if (is0Var != null) {
                    byte[] byteArray = is0Var.toByteArray();
                    com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(((ap.i) bv4.n0.c(ap.i.class)).ga(10));
                    if (!r6Var.w()) {
                        r6Var.l();
                    }
                    if (!r6Var.m()) {
                        r6Var.H();
                    }
                    String str = r6Var.o() + "/Finder.FinderNetworkStatusStatistic.ext";
                    com.tencent.mm.vfs.w6.S(str, byteArray);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "cacheStatusToFile " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms " + Integer.valueOf(byteArray.length) + ' ' + str + "  netType:" + is0Var.getInteger(0) + " bandwidthKbps:" + is0Var.getInteger(2) + " lastVideosDownloadInfo:" + is0Var.getList(3).size() + " last_preload_download_info:" + is0Var.getList(15).size() + " recent_finder_download_speed:" + is0Var.getList(13).size() + " recent_wechat_download_speed:" + is0Var.getList(14).size(), null);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderNetworkStatusStatistic", e16, "cacheStatusToFile Exception ", new Object[0]);
            }
        }
    }

    public final void b(dw0 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        StringBuilder sb6 = new StringBuilder("addDownloadNetworkInfo info:");
        sb6.append(info);
        sb6.append(" size:");
        CopyOnWriteArrayList copyOnWriteArrayList = f424950b;
        sb6.append(copyOnWriteArrayList.size());
        sb6.append(" maxLimitCount:");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", sb6.toString(), null);
        if (i16 != 0 && copyOnWriteArrayList.size() > i16) {
            copyOnWriteArrayList.remove(0);
        }
        copyOnWriteArrayList.add(info);
    }

    public final void c(dw0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        StringBuilder sb6 = new StringBuilder("addNetworkInfoToFinderState info:");
        sb6.append(info);
        sb6.append(" size:");
        CopyOnWriteArrayList copyOnWriteArrayList = f424951c;
        sb6.append(copyOnWriteArrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", sb6.toString(), null);
        copyOnWriteArrayList.add(info);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    public final is0 d() {
        ConnectRecord[] connectRecordArrDeserialize;
        Object next;
        Activity activity;
        i4 i4Var = f424949a;
        is0 is0Var = new is0();
        is0Var.set(6, lf.f366624e);
        is0Var.set(7, vn.q.f384897f);
        is0Var.set(5, lf.f366621b);
        is0Var.set(4, lf.f366622c);
        is0Var.set(1, com.tencent.mm.sdk.platformtools.w4.l(com.tencent.mm.sdk.platformtools.a3.f181960a));
        if (f424956h == null) {
            l();
        }
        try {
            is0Var.set(0, Integer.valueOf(((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Na()));
            cs0 cs0Var = new cs0();
            cs0Var.set(2, Float.valueOf(i4Var.i()));
            cs0Var.set(3, Float.valueOf(0.0f));
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK != null && (activity = (Activity) weakReferenceK.get()) != null) {
                cs0Var.set(1, Float.valueOf(i4Var.g(activity) / i4Var.i()));
                cs0Var.set(0, Float.valueOf(i4Var.g(activity)));
                LinkedList list = is0Var.getList(22);
                int[] supportedHdrTypes = activity.getWindowManager().getDefaultDisplay().getHdrCapabilities().getSupportedHdrTypes();
                kotlin.jvm.internal.o.f(supportedHdrTypes, "getSupportedHdrTypes(...)");
                list.addAll(ph5.z.s0(supportedHdrTypes));
            }
            is0Var.set(21, cs0Var);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderNetworkStatusStatistic", "generateClientStatus e:" + th6, null);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f424955g;
        wb0 wb0Var = (wb0) ph5.n0.i0(ph5.n0.Q0(copyOnWriteArrayList));
        int recentAverageSpeed2 = (wb0Var == null || wb0Var.getLong(1) <= 0) ? 0 : (int) ((wb0Var.getLong(0) / (wb0Var.getLong(1) / 1000.0d)) / 1024);
        if (recentAverageSpeed2 <= 0) {
            recentAverageSpeed2 = CdnLogic.getRecentAverageSpeed2(2, 10);
        }
        is0Var.set(2, Integer.valueOf(recentAverageSpeed2));
        LinkedList list2 = is0Var.getList(3);
        CopyOnWriteArrayList copyOnWriteArrayList2 = f424950b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArrayList2, 10));
        Iterator it = copyOnWriteArrayList2.iterator();
        while (it.hasNext()) {
            dw0 dw0Var = (dw0) it.next();
            kotlin.jvm.internal.o.d(dw0Var);
            i4Var.k(dw0Var);
            arrayList.add(dw0Var);
        }
        list2.addAll(arrayList);
        LinkedList list3 = is0Var.getList(15);
        CopyOnWriteArrayList copyOnWriteArrayList3 = f424952d;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(copyOnWriteArrayList3, 10));
        Iterator it5 = copyOnWriteArrayList3.iterator();
        while (it5.hasNext()) {
            dw0 dw0Var2 = (dw0) it5.next();
            kotlin.jvm.internal.o.d(dw0Var2);
            i4Var.k(dw0Var2);
            arrayList2.add(dw0Var2);
        }
        list3.addAll(arrayList2);
        Iterator it6 = f424953e.iterator();
        while (it6.hasNext()) {
            dw0 dw0Var3 = (dw0) it6.next();
            Iterator it7 = copyOnWriteArrayList3.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    next = null;
                    break;
                }
                next = it7.next();
                if ((((dw0) next).getLong(0) == dw0Var3.getLong(0)) != false) {
                    break;
                }
            }
            dw0 dw0Var4 = (dw0) next;
            if (dw0Var4 != null) {
                LinkedList list4 = is0Var.getList(18);
                i4Var.k(dw0Var4);
                list4.add(dw0Var4);
            } else {
                LinkedList list5 = is0Var.getList(18);
                kotlin.jvm.internal.o.d(dw0Var3);
                i4Var.k(dw0Var3);
                list5.add(dw0Var3);
            }
        }
        is0Var.getList(8).add("h264");
        ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
        boolean zGa = mu0.r.ga(4);
        f424960l = zGa;
        if (zGa) {
            is0Var.getList(8).add("h265");
        }
        if (e5.f424882a.e()) {
            is0Var.getList(8).add("h266");
        }
        LinkedList list6 = is0Var.getList(13);
        CopyOnWriteArrayList copyOnWriteArrayList4 = f424954f;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(copyOnWriteArrayList4, 10));
        Iterator it8 = copyOnWriteArrayList4.iterator();
        while (it8.hasNext()) {
            wb0 wb0Var2 = (wb0) it8.next();
            kotlin.jvm.internal.o.d(wb0Var2);
            i4Var.j(wb0Var2);
            arrayList3.add(wb0Var2);
        }
        list6.addAll(arrayList3);
        LinkedList list7 = is0Var.getList(14);
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(copyOnWriteArrayList, 10));
        Iterator it9 = copyOnWriteArrayList.iterator();
        while (it9.hasNext()) {
            wb0 wb0Var3 = (wb0) it9.next();
            kotlin.jvm.internal.o.d(wb0Var3);
            i4Var.j(wb0Var3);
            arrayList4.add(wb0Var3);
        }
        list7.addAll(arrayList4);
        if (is0Var.getInteger(0) == 0) {
            ah0.z.a(np2.b.f313277b, "finder_nettype_error", false, null, null, false, false, d4.f424862d, 60, null);
        }
        hs0 hs0Var = new hs0();
        hs0Var.set(0, Integer.valueOf(e5.f424889h));
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        hs0Var.set(1, Integer.valueOf(((PowerManager) systemService).isPowerSaveMode() ? 1 : 0));
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        hs0Var.set(2, Integer.valueOf(dh.m.l(context)));
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        hs0Var.set(3, Integer.valueOf(dh.m.i(context2)));
        hs0Var.set(4, Integer.valueOf(i4Var.e()));
        hs0Var.set(5, 0);
        hs0Var.set(6, Integer.valueOf(i4Var.f()));
        is0Var.set(19, hs0Var);
        int iFa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).fa();
        ?? r66 = (iFa == 3 || iFa == 4 || iFa == 5) ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "isFreeSimCard result :%b simType: %d", Boolean.valueOf((boolean) r66), Integer.valueOf(iFa));
        is0Var.set(20, Integer.valueOf((int) r66));
        LinkedList linkedList = new LinkedList();
        ConnectRecord[] recentConnectRecords = CdnLogic.getRecentConnectRecords(120, 30);
        if (recentConnectRecords != null) {
            for (ConnectRecord connectRecord : recentConnectRecords) {
                ds0 ds0Var = new ds0();
                ds0Var.set(3, Long.valueOf(connectRecord.costMs));
                ds0Var.set(1, Boolean.valueOf(connectRecord.connectSucceed));
                ds0Var.set(2, Long.valueOf(connectRecord.beginTimestampMs));
                ds0Var.set(0, Integer.valueOf(connectRecord.protoType));
                linkedList.add(ds0Var);
            }
        }
        is0Var.set(23, linkedList);
        LinkedList linkedList2 = new LinkedList();
        try {
            byte[] bArrH = rg0.j1.n().f345592b.f66669d.H(120, 30);
            if (bArrH != null && (connectRecordArrDeserialize = ConnectRecordSerializer.deserialize(bArrH)) != null) {
                Iterator it10 = ((ArrayList) ph5.v.v(connectRecordArrDeserialize, ConnectRecord.class)).iterator();
                while (it10.hasNext()) {
                    ConnectRecord connectRecord2 = (ConnectRecord) it10.next();
                    ds0 ds0Var2 = new ds0();
                    ds0Var2.set(3, Long.valueOf(connectRecord2.costMs));
                    ds0Var2.set(1, Boolean.valueOf(connectRecord2.connectSucceed));
                    ds0Var2.set(2, Long.valueOf(connectRecord2.beginTimestampMs));
                    ds0Var2.set(0, Integer.valueOf(connectRecord2.protoType));
                    linkedList2.add(ds0Var2);
                }
            }
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderNetworkStatusStatistic", "CGI.REC deserialize " + th7, null);
        }
        is0Var.set(24, linkedList2);
        f424956h = is0Var;
        StringBuilder sb6 = new StringBuilder("generateClientStatus netType: ");
        sb6.append(is0Var.getInteger(0));
        sb6.append(" bandwidthKbps:");
        sb6.append(is0Var.getInteger(2));
        sb6.append(" lastVideosDownloadInfo:");
        sb6.append(is0Var.getList(3).size());
        sb6.append(" last_preload_download_info:");
        sb6.append(is0Var.getList(15).size());
        sb6.append(" recent_finder_download_speed:");
        sb6.append(is0Var.getList(13).size());
        sb6.append(" recent_wechat_download_speed:");
        sb6.append(is0Var.getList(14).size());
        sb6.append(" gpu_score:");
        hs0 hs0Var2 = (hs0) is0Var.getCustom(19);
        sb6.append(hs0Var2 != null ? Integer.valueOf(hs0Var2.getInteger(0)) : null);
        sb6.append(", battery_info:");
        hs0 hs0Var3 = (hs0) is0Var.getCustom(19);
        sb6.append(hs0Var3 != null ? Integer.valueOf(hs0Var3.getInteger(3)) : null);
        sb6.append(", \u4eae\u5ea6\uff1a");
        cs0 cs0Var2 = (cs0) is0Var.getCustom(21);
        sb6.append(cs0Var2 != null ? Float.valueOf(cs0Var2.getFloat(0)) : null);
        sb6.append(' ');
        cs0 cs0Var3 = (cs0) is0Var.getCustom(21);
        sb6.append(cs0Var3 != null ? Float.valueOf(cs0Var3.getFloat(3)) : null);
        sb6.append(' ');
        cs0 cs0Var4 = (cs0) is0Var.getCustom(21);
        sb6.append(cs0Var4 != null ? Float.valueOf(cs0Var4.getFloat(2)) : null);
        sb6.append(' ');
        cs0 cs0Var5 = (cs0) is0Var.getCustom(21);
        sb6.append(cs0Var5 != null ? Float.valueOf(cs0Var5.getFloat(3)) : null);
        sb6.append(' ');
        cs0 cs0Var6 = (cs0) is0Var.getCustom(21);
        sb6.append(cs0Var6 != null ? Float.valueOf(cs0Var6.getFloat(1)) : null);
        sb6.append(" hdr:");
        LinkedList<Integer> list8 = is0Var.getList(22);
        kotlin.jvm.internal.o.f(list8, "getSupported_hdr_type(...)");
        ArrayList arrayList5 = new ArrayList(ph5.d0.q(list8, 10));
        for (Integer num : list8) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(num);
            sb7.append(' ');
            arrayList5.add(sb7.toString());
        }
        sb6.append(arrayList5);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", sb6.toString(), null);
        return is0Var;
    }

    public final int e() {
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        return tVar.c().d() ? 1 : 0;
    }

    public final int f() {
        try {
            int[] iArrP = dh.m.p();
            int[] iArrC = vn.r.c();
            float fD = 1.0f / vn.t.d();
            if (iArrP.length <= 0 || iArrC.length <= 0) {
                return 0;
            }
            float f16 = 0.0f;
            for (int i16 = 0; i16 < iArrP.length; i16++) {
                f16 += ((100 * fD) * iArrP[i16]) / iArrC[i16];
            }
            return (int) f16;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "get curCpuFreq fail", null);
            return 0;
        }
    }

    public final float g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoPlayerUtils", e16, "", new Object[0]);
            return 0.0f;
        }
    }

    public final CopyOnWriteArrayList h() {
        return f424950b;
    }

    public final int i() {
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", "integer", Platform.ANDROID);
            if (identifier != 0) {
                return system.getInteger(identifier);
            }
            return 255;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "get max brightness fail, fallback to 255", null);
            return 255;
        }
    }

    public final wb0 j(wb0 speed) {
        kotlin.jvm.internal.o.g(speed, "speed");
        if (!(gf5.z3.a(speed.getInteger(4)) != null)) {
            speed.set(4, 0);
        }
        return speed;
    }

    public final dw0 k(dw0 dw0Var) {
        wb0 wb0Var;
        wb0 wb0Var2 = (wb0) dw0Var.getCustom(23);
        if (!(gf5.z3.a(wb0Var2 != null ? wb0Var2.getInteger(4) : 0) != null) && (wb0Var = (wb0) dw0Var.getCustom(23)) != null) {
            wb0Var.set(4, 0);
        }
        return dw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d A[Catch: all -> 0x011e, Exception -> 0x0123, TryCatch #3 {all -> 0x011e, blocks: (B:9:0x000c, B:18:0x0059, B:20:0x005d, B:22:0x00ab, B:24:0x00b2, B:13:0x0046, B:17:0x004c, B:31:0x0124), top: B:43:0x000c, outer: #0, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void l() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.i4.l():void");
    }

    public final void m() {
        a20 a20Var = a20.f118939a;
        long jIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119231t7).getValue()).p()).intValue();
        if (f424957i != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "startRecordNetWorkStatus return for started.", null);
            return;
        }
        f424957i = new h4(jIntValue);
        if (jIntValue < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "startRecordNetWorkStatus return for delayMs:" + jIntValue, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "startRecordNetWorkStatus delayMs:" + jIntValue + " recordNetworkStatusRunnable:" + f424957i, null);
        Runnable runnable = f424957i;
        if (runnable != null) {
            ((rd5.t0) rd5.t0.f344539d).k(runnable, jIntValue, "Finder.FinderNetworkStatusStatistic");
        }
    }

    public final void n() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNetworkStatusStatistic", "stopRecordNetWorkStatus recordNetworkStatusRunnable:" + f424957i, null);
        f424957i = null;
        f424961m = 0;
        ((rd5.t0) rd5.t0.f344539d).A("Finder.FinderNetworkStatusStatistic");
    }
}
