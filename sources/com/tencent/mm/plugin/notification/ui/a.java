package com.tencent.mm.plugin.notification.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import nt0.n8;
import nt0.w7;
import s3.j0;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: b */
    public j0 f143630b;

    /* renamed from: c */
    public final Context f143631c;

    /* renamed from: d */
    public final int f143632d;

    /* renamed from: i */
    public String f143637i;

    /* renamed from: l */
    public boolean f143640l;

    /* renamed from: n */
    public boolean f143642n;

    /* renamed from: a */
    public Notification f143629a = null;

    /* renamed from: e */
    public b f143633e = null;

    /* renamed from: f */
    public c f143634f = null;

    /* renamed from: g */
    public d f143635g = null;

    /* renamed from: h */
    public String f143636h = null;

    /* renamed from: j */
    public PendingIntent f143638j = null;

    /* renamed from: k */
    public PendingIntent f143639k = null;

    /* renamed from: m */
    public boolean f143641m = false;

    public a(int i16) {
        this.f143630b = null;
        this.f143637i = null;
        this.f143640l = false;
        this.f143642n = false;
        this.f143632d = i16;
        Context context = a3.f181960a;
        this.f143631c = context;
        this.f143630b = new j0(context, po4.a.b());
        this.f143637i = "";
        try {
            b();
            c();
            this.f143642n = true;
        } catch (Exception e16) {
            m2.e("MicroMsg.FailSendMsgNotification", "init FailSendMsgNotification error, e:%s", e16.getMessage());
            this.f143642n = false;
        }
        this.f143640l = false;
    }

    public void a() {
        x xVar = (x) n8.f();
        int i16 = this.f143632d;
        xVar.f(i16);
        Intent intent = new Intent();
        Context context = this.f143631c;
        if (i16 == 1) {
            intent.setClass(context, FailSendMsgNotification$FailSendNormalMsgNotificationService.class);
            context.stopService(intent);
        } else if (i16 == 2) {
            intent.setClass(context, FailSendMsgNotification$FailSendSnsMsgNotificationService.class);
            context.stopService(intent);
        }
        this.f143641m = false;
        this.f143640l = false;
    }

    public final void b() {
        this.f143630b.f351607q = true;
        Intent intent = new Intent();
        int i16 = this.f143632d;
        Context context = this.f143631c;
        if (i16 == 1) {
            intent.setAction("com.tencent.failnotification.omit_msg");
            intent.setClass(context, FailSendMsgNotification$FailSendNormalMsgNotificationService.class);
        } else if (i16 == 2) {
            intent.setAction("com.tencent.failnotification.omit_sns");
            intent.setClass(context, FailSendMsgNotification$FailSendSnsMsgNotificationService.class);
        }
        intent.putExtra("notification_type", i16);
        this.f143638j = PendingIntent.getService(context, i16, intent, g0.a(134217728));
        this.f143630b.a(R.drawable.ccb, context.getString(R.string.hay), this.f143638j);
        Intent intent2 = new Intent();
        if (i16 == 1) {
            intent2.setAction("com.tencent.failnotificaiton.resend_msg");
            intent2.setClass(context, FailSendMsgNotification$FailSendNormalMsgNotificationService.class);
        } else if (i16 == 2) {
            intent2.setAction("com.tencent.failnotificaiton.resend_sns");
            intent2.setClass(context, FailSendMsgNotification$FailSendSnsMsgNotificationService.class);
        }
        intent2.putExtra("notification_type", i16);
        intent2.addFlags(268435456);
        this.f143639k = PendingIntent.getService(context, i16, intent2, g0.a(134217728));
        this.f143630b.a(R.drawable.ccc, context.getString(R.string.haz), this.f143639k);
    }

    public final void c() {
        Intent intent = new Intent();
        Context context = this.f143631c;
        int i16 = this.f143632d;
        if (i16 == 1) {
            intent.setAction("com.tencent.failnotification.click_msg");
            intent.setClass(context, FailSendMsgNotification$FailSendNormalMsgNotificationService.class);
        } else if (i16 == 2) {
            intent.setAction("com.tencent.failnotification.click_sns");
            intent.setClass(context, FailSendMsgNotification$FailSendSnsMsgNotificationService.class);
        }
        intent.putExtra("notification_type", i16);
        this.f143630b.f351597g = PendingIntent.getService(context, i16, intent, g0.a(134217728));
        Intent intent2 = new Intent();
        if (i16 == 1) {
            intent2.setAction("com.tencent.failnotification.dismiss_msg");
            intent2.setClass(context, FailSendMsgNotification$FailSendNormalMsgNotificationService.class);
        } else if (i16 == 2) {
            intent2.setAction("com.tencent.failnotification.dismiss_sns");
            intent2.setClass(context, FailSendMsgNotification$FailSendSnsMsgNotificationService.class);
        }
        intent2.putExtra("notification_type", i16);
        this.f143630b.B.deleteIntent = PendingIntent.getService(context, i16, intent2, g0.a(134217728));
    }

    public void d() {
        if (!this.f143642n) {
            m2.e("MicroMsg.FailSendMsgNotification", "when show notification, is not init yet", null);
            return;
        }
        this.f143630b.m(this.f143637i);
        this.f143630b.g(this.f143631c.getText(R.string.wp));
        j0 j0Var = this.f143630b;
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f(this.f143636h);
        this.f143630b.e(false);
        Notification notificationC = this.f143630b.c();
        this.f143629a = notificationC;
        if (!this.f143641m) {
            notificationC.priority = 2;
        }
        w7 w7VarF = n8.f();
        ((x) w7VarF).m(this.f143632d, this.f143629a, false);
        this.f143640l = true;
    }

    public void e(String str) {
        this.f143636h = str;
        d();
    }
}
