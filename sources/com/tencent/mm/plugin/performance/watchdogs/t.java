package com.tencent.mm.plugin.performance.watchdogs;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f144325d;

    /* renamed from: e */
    public final /* synthetic */ int f144326e;

    /* renamed from: f */
    public final /* synthetic */ long f144327f;

    /* renamed from: g */
    public final /* synthetic */ Intent f144328g;

    public t(Context context, int i16, long j16, Intent intent) {
        this.f144325d = context;
        this.f144326e = i16;
        this.f144327f = j16;
        this.f144328g = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Notification.Builder builder;
        Context context = this.f144325d;
        kotlin.jvm.internal.o.f(context, "$context");
        StringBuilder sb6 = new StringBuilder("\u5f53\u524d Java Runtime \u5185\u5b58 ");
        w wVar = w.f144338a;
        sb6.append(w.a(wVar, this.f144327f));
        sb6.append("MB \u8d85\u8fc7\u9608\u503c ");
        sb6.append(w.a(wVar, w.f144342e - 52428800));
        sb6.append("MB");
        String string = sb6.toString();
        PendingIntent activity = PendingIntent.getActivity(context, 0, this.f144328g, 201326592);
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel("com.tencent.matrix.resource.processor.ManualDumpProcessor") == null) {
                vi.j.e("MicroMsg.MemoryLimitPublisher", "create channel", new Object[0]);
                notificationManager.createNotificationChannel(new NotificationChannel("com.tencent.matrix.resource.processor.ManualDumpProcessor", "com.tencent.matrix.resource.processor.ManualDumpProcessor", 4));
            }
            builder = new Notification.Builder(context, "com.tencent.matrix.resource.processor.ManualDumpProcessor");
        } else {
            builder = new Notification.Builder(context);
        }
        builder.setContentTitle(string).setStyle(new Notification.BigTextStyle().bigText("\u70b9\u51fb\u8f6c\u53d1 HPROF \u6587\u4ef6\uff0c\u5982\u6709\u7591\u95ee\u8bf7\u8054\u7cfb @aurorani")).setSmallIcon(R.drawable.btt).setAutoCancel(true).setContentIntent(activity).setWhen(System.currentTimeMillis());
        Object systemService2 = context.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService2).notify(this.f144326e, builder.build());
    }
}
