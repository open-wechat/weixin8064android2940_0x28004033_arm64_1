package com.tencent.mm.plugin.fcm;

import android.content.Intent;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import oq4.l;
import ql3.f;
import rg0.j1;
import rg0.m;

/* loaded from: classes10.dex */
public class WCFirebaseMessagingService extends FirebaseMessagingService {

    /* renamed from: n, reason: collision with root package name */
    public static final List f95982n = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public WakerLock f95983m;

    public static void i() {
        Intent intent = new Intent(a3.f181960a, (Class<?>) NotifyReceiver.NotifyService.class);
        intent.putExtra("notify_option_type", 2);
        intent.putExtra("notify_uin", m.i());
        intent.putExtra("notify_respType", 2147480001);
        intent.putExtra("notify_respBuf", new byte[0]);
        boolean z16 = x8.f182599a;
        intent.putExtra("notfiy_recv_time", System.currentTimeMillis());
        j1.i();
        intent.putExtra("notify_skey", j1.n().c(1));
        l.A(intent);
        m2.j("MicroMsg.FCM.WCFirebaseMessagingService", "summerauths tryDoSync end!", null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void e() {
        m2.j("MicroMsg.FCM.WCFirebaseMessagingService", "Deleted messages on server.", null);
        g0.INSTANCE.kvStat(11250, "1," + String.valueOf(1));
        f.INSTANCE.idkeyStat(901L, 31L, 1L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0177 A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x019b A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a7 A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3 A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01db A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fd A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021f A[Catch: Exception -> 0x02bb, TryCatch #1 {Exception -> 0x02bb, blocks: (B:22:0x0119, B:24:0x011f, B:26:0x0131, B:28:0x0137, B:29:0x0143, B:33:0x017b, B:37:0x019f, B:41:0x01ab, B:45:0x01b7, B:47:0x01bf, B:50:0x01cf, B:51:0x01d5, B:53:0x01db, B:55:0x01ed, B:60:0x01fd, B:62:0x021f, B:64:0x023e, B:44:0x01b3, B:40:0x01a7, B:36:0x019b, B:32:0x0177), top: B:85:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fa A[SYNTHETIC] */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(com.google.firebase.messaging.RemoteMessage r31) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fcm.WCFirebaseMessagingService.f(com.google.firebase.messaging.RemoteMessage):void");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void g(String str, Exception exc) {
        g0.INSTANCE.kvStat(11250, "1," + String.valueOf(1));
        f.INSTANCE.idkeyStat(901L, 30L, 1L, false);
    }
}
