package com.tencent.mm.plugin.wepkg.model;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class o0 {
    public static void a(int i16, String str, String str2, String str3, long j16, String str4, String str5, int i17, a aVar) {
        WepkgDownloadProcessTask wepkgDownloadProcessTask = new WepkgDownloadProcessTask();
        wepkgDownloadProcessTask.f178135h = i16;
        wepkgDownloadProcessTask.f178136i = str;
        wepkgDownloadProcessTask.f178138n = str3;
        wepkgDownloadProcessTask.f178139o = j16;
        wepkgDownloadProcessTask.f178140p = str4;
        wepkgDownloadProcessTask.f178141q = str5;
        wepkgDownloadProcessTask.f178142r = i17;
        if (a3.q()) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new c0(wepkgDownloadProcessTask, aVar, i16, str, str2, str3, j16, str4, str5, i17));
        } else {
            wepkgDownloadProcessTask.f178145u = new d0(aVar, wepkgDownloadProcessTask);
            wepkgDownloadProcessTask.d();
        }
    }

    public static List b(String str) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 4001;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        return wepkgCrossProcessTask.f178132p;
    }

    public static List c(String str) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = WearableStatusCodes.DATA_ITEM_TOO_LARGE;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        return wepkgCrossProcessTask.f178132p;
    }

    public static WepkgVersion d(String str) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3001;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        if (wepkgVersion == null) {
            return null;
        }
        return wepkgVersion;
    }

    public static WepkgVersion e(String str) {
        m2.o("MicroMsg.Wepkg.WepkgProcessTaskPerformer", "getWepkgVersionRecordWithAble", new Object[0]);
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3002;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        if (wepkgVersion == null) {
            return null;
        }
        return wepkgVersion;
    }

    public static void f(String str, a aVar) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 2004;
        wepkgCrossProcessTask.f178128i.f178158d = str;
        if (a3.q()) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new h0(wepkgCrossProcessTask, aVar));
        } else {
            wepkgCrossProcessTask.f178134r = new i0(aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }

    public static void g(String str, String str2, String str3, boolean z16, a aVar) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 4002;
        WepkgPreloadFile wepkgPreloadFile = wepkgCrossProcessTask.f178131o;
        wepkgPreloadFile.f178147e = str;
        wepkgPreloadFile.f178150h = str2;
        wepkgPreloadFile.f178149g = str3;
        wepkgPreloadFile.f178156q = z16;
        if (a3.q()) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new e0(wepkgCrossProcessTask, aVar));
        } else {
            wepkgCrossProcessTask.f178134r = new f0(aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }

    public static void h(String str, String str2, boolean z16, a aVar) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3005;
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        wepkgVersion.f178158d = str;
        wepkgVersion.f178161g = str2;
        wepkgVersion.f178174w = z16;
        if (a3.q()) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new k0(wepkgCrossProcessTask, aVar));
        } else {
            wepkgCrossProcessTask.f178134r = new l0(aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }

    public static void i(String str, boolean z16, long j16, long j17) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3004;
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        wepkgVersion.f178158d = str;
        wepkgVersion.f178162h = z16;
        wepkgVersion.f178163i = j16;
        wepkgVersion.f178164m = j17;
        if (a3.q()) {
            wepkgCrossProcessTask.w();
        } else {
            wepkgCrossProcessTask.e();
        }
    }
}
