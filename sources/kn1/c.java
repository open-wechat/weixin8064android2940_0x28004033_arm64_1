package kn1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import eo.g0;
import eo.h;
import kotlin.jvm.internal.o;
import s3.j0;

/* loaded from: classes8.dex */
public abstract class c {
    public static final Notification a(Intent intent, String title, String content, String tickerContent) {
        o.g(intent, "intent");
        o.g(title, "title");
        o.g(content, "content");
        o.g(tickerContent, "tickerContent");
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 47, intent, g0.a(134217728));
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(tickerContent);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(title);
        j0Var.f351597g = activity;
        j0Var.B.icon = R.drawable.c7v;
        j0Var.h(2, true);
        if (h.a(16)) {
            Notification notificationC = j0Var.c();
            o.f(notificationC, "build(...)");
            return notificationC;
        }
        Notification notificationC2 = j0Var.c();
        o.f(notificationC2, "build(...)");
        return notificationC2;
    }
}
