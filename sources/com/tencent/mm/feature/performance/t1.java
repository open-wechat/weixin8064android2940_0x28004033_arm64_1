package com.tencent.mm.feature.performance;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Pair;
import com.tencent.matrix.mallctl.MallCtl;
import com.tencent.mm.matrix.report.DynamicMatrixReportBroadcast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@cv4.b(dependencies = {n80.o.class})
/* loaded from: classes11.dex */
public class t1 extends bv4.w implements c70.z2 {
    @Override // bv4.w
    public void onCreate(Context context) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            DynamicMatrixReportBroadcast dynamicMatrixReportBroadcast = DynamicMatrixReportBroadcast.f64834a;
            synchronized (DynamicMatrixReportBroadcast.class) {
                if (DynamicMatrixReportBroadcast.f64834a == null) {
                    DynamicMatrixReportBroadcast.f64834a = new DynamicMatrixReportBroadcast();
                    if (eo.h.a(33)) {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(DynamicMatrixReportBroadcast.f64834a, new IntentFilter("action.matrix.deprecated-report"));
                    } else {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(DynamicMatrixReportBroadcast.f64834a, new IntentFilter("action.matrix.deprecated-report"), 4);
                    }
                }
            }
        }
        Map map = yh.a.f436649a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("requestLocationUpdates", "(Ljava/lang/String;JFLandroid/location/LocationListener;)V"));
        arrayList.add(Pair.create("requestLocationUpdates", "(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V"));
        arrayList.add(Pair.create("requestLocationUpdates", "(Ljava/lang/String;JFLandroid/app/PendingIntent;)V"));
        arrayList.add(Pair.create("requestLocationUpdates", "(JFLandroid/location/Criteria;Landroid/app/PendingIntent;)V"));
        arrayList.add(Pair.create("requestLocationUpdates", "(JFLandroid/location/Criteria;Landroid/location/LocationListener;Landroid/os/Looper;)V"));
        Map map2 = yh.a.f436651c;
        ((HashMap) map2).put("android/location/LocationManager", arrayList);
        he0.a.h().j(map2, yh.a.f436652d);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("newWakeLock", "(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;"));
        arrayList2.add(Pair.create("acquire", "()V"));
        arrayList2.add(Pair.create("acquire", "(J)V"));
        arrayList2.add(Pair.create("release", "()V"));
        arrayList2.add(Pair.create("release", "(I)V"));
        Map map3 = yh.a.f436654f;
        ((HashMap) map3).put("android/os/PowerManager$WakeLock", arrayList2);
        he0.a.h().j(map3, yh.a.f436655g);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Pair.create("set", "(IJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("set", "(IJLjava/lang/String;Landroid/app/AlarmManager$OnAlarmListener;Landroid/os/Handler;)V"));
        arrayList3.add(Pair.create("setExact", "(IJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("setExact", "(IJLjava/lang/String;Landroid/app/AlarmManager$OnAlarmListener;Landroid/os/Handler;)V"));
        arrayList3.add(Pair.create("setExactAndAllowWhileIdle", "(IJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("setWindow", "(IJJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("setWindow", "(IJJLjava/lang/String;Landroid/app/AlarmManager$OnAlarmListener;Landroid/os/Handler;)V"));
        arrayList3.add(Pair.create("setRepeating", "(IJJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("setInexactRepeating", "(IJJLandroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("cancel", "(Landroid/app/PendingIntent;)V"));
        arrayList3.add(Pair.create("cancel", "(Landroid/app/AlarmManager$OnAlarmListener;)V"));
        Map map4 = yh.a.f436656h;
        ((HashMap) map4).put("android/app/AlarmManager", arrayList3);
        he0.a.h().j(map4, yh.a.f436657i);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Pair.create("playSoundEffect", "(I)V"));
        arrayList4.add(Pair.create("playSoundEffect", "(IF)V"));
        arrayList4.add(Pair.create("startBluetoothSco", "()V"));
        arrayList4.add(Pair.create("stopBluetoothSco", "()V"));
        Map map5 = yh.a.f436658j;
        ((HashMap) map5).put("android/media/AudioManager", arrayList4);
        he0.a.h().j(map5, yh.a.f436659k);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Pair.create("bindService", "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z"));
        arrayList5.add(Pair.create("bindService", "(Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z"));
        arrayList5.add(Pair.create("bindIsolatedService", "(Landroid/content/Intent;ILjava/lang/String;Ljava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z"));
        arrayList5.add(Pair.create("bindServiceAsUser", "(Landroid/content/Intent;Landroid/content/ServiceConnection;ILandroid/os/UserHandle;)Z"));
        arrayList5.add(Pair.create("unbindService", "(Landroid/content/ServiceConnection;)V"));
        Map map6 = yh.a.f436660l;
        ((HashMap) map6).put("android/content/Context", arrayList5);
        he0.a.h().j(map6, yh.a.f436661m);
        com.tencent.mm.matrix.l.a((Application) com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.matrix.o.INSTANCE);
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        kotlin.jvm.internal.o.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new u15.c());
        if (qj.b.f337579a == null) {
            qj.b.f337579a = new a();
        }
        if (com.tencent.mm.sdk.platformtools.z.f182626k || Build.VERSION.SDK_INT < 30 || !eo.q.b("xperf")) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q() || com.tencent.mm.sdk.platformtools.a3.v() || com.tencent.mm.sdk.platformtools.a3.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixService", "origin retain = %s", Boolean.valueOf(MallCtl.b(true)));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixService", "now retain = %s", Boolean.valueOf(MallCtl.b(true)));
        }
    }
}
