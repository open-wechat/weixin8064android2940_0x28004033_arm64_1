package com.tencent.mm.plugin.notification.ui;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NotificationSendFailMsgFinishEvent;
import com.tencent.mm.plugin.notification.base.e;
import com.tencent.mm.plugin.notification.base.j;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import hd3.p;
import s3.j0;

/* loaded from: classes13.dex */
public abstract class FailSendMsgNotification$FailSendMsgNotificationService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public final IListener f143626d = new IListener<NotificationSendFailMsgFinishEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.notification.ui.FailSendMsgNotification$FailSendMsgNotificationService.1
        {
            this.__eventId = -1445026585;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((NotificationSendFailMsgFinishEvent) iEvent).f51882g.f213044a;
            FailSendMsgNotification$FailSendMsgNotificationService failSendMsgNotification$FailSendMsgNotificationService = FailSendMsgNotification$FailSendMsgNotificationService.this;
            if (i16 != failSendMsgNotification$FailSendMsgNotificationService.a()) {
                failSendMsgNotification$FailSendMsgNotificationService.a();
            } else {
                failSendMsgNotification$FailSendMsgNotificationService.stopForeground(true);
                a aVar = failSendMsgNotification$FailSendMsgNotificationService.f143627e;
                if (aVar != null) {
                    aVar.f143641m = false;
                    aVar.d();
                }
                failSendMsgNotification$FailSendMsgNotificationService.stopSelf();
            }
            return false;
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public a f143627e = null;

    public abstract int a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f143626d.alive();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f143626d.dead();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) throws Throwable {
        if (intent != null && intent.getExtras() != null) {
            String action = intent.getAction();
            if (x8.K0(action)) {
                return 2;
            }
            int i18 = intent.getExtras().getInt("notification_type", -1);
            if (p.da(i18) == null) {
                return 2;
            }
            this.f143627e = p.da(i18);
            if (action.startsWith("com.tencent.failnotification.omit")) {
                if (this.f143627e.f143633e != null) {
                    com.tencent.mm.plugin.notification.base.c cVar = (com.tencent.mm.plugin.notification.base.c) this.f143627e.f143633e;
                    cVar.getClass();
                    x3.h(new com.tencent.mm.plugin.notification.base.b(cVar));
                    return 2;
                }
            } else if (action.startsWith("com.tencent.failnotificaiton.resend")) {
                if (this.f143627e.f143633e != null) {
                    Notification notification = this.f143627e.f143629a;
                    j0 j0Var = this.f143627e.f143630b;
                    a aVar = this.f143627e;
                    if (aVar != null) {
                        aVar.f143641m = true;
                    }
                    Notification notification2 = aVar.f143629a;
                    if (notification2 != null) {
                        notification2.priority = 0;
                    }
                    if (notification2 == null) {
                        aVar.d();
                    }
                    com.tencent.mm.plugin.notification.base.c cVar2 = (com.tencent.mm.plugin.notification.base.c) this.f143627e.f143633e;
                    cVar2.getClass();
                    x3.h(new com.tencent.mm.plugin.notification.base.a(cVar2));
                    return 2;
                }
            } else if (action.startsWith("com.tencent.failnotification.click")) {
                if (this.f143627e.f143634f != null) {
                    com.tencent.mm.plugin.notification.base.d dVar = (com.tencent.mm.plugin.notification.base.d) this.f143627e.f143634f;
                    dVar.getClass();
                    g0 g0Var = g0.INSTANCE;
                    j jVar = dVar.f143606a;
                    g0Var.c(11425, Integer.valueOf(jVar.l()), 1, 0, 0);
                    jVar.a();
                    jVar.p();
                    if (!jVar.f143616c) {
                        jVar.f143615b.a();
                    }
                    return 2;
                }
            } else if (action.startsWith("com.tencent.failnotification.dismiss")) {
                a aVar2 = this.f143627e;
                aVar2.f143640l = false;
                aVar2.f143641m = false;
                d dVar2 = aVar2.f143635g;
                if (dVar2 != null) {
                    ((e) dVar2).f143607a.w();
                }
                stopSelf();
            }
        }
        return 2;
    }
}
