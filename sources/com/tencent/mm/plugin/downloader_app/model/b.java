package com.tencent.mm.plugin.downloader_app.model;

import android.app.PendingIntent;
import android.content.Intent;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f91892a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f91893b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f91894c = new Object();

    public static void a(String str) {
        synchronized (f91894c) {
            Map map = f91893b;
            Integer num = (Integer) ((HashMap) map).get(str);
            if (num == null) {
                m2.j("MicroMsg.DownloadNotificationManager", "No notification id found", null);
                return;
            }
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(num.intValue());
            m2.j("MicroMsg.DownloadNotificationManager", "cancelNotification, id = " + num, null);
            ((HashMap) map).remove(str);
            ((HashMap) f91892a).remove(str);
        }
    }

    public static PendingIntent b(String str) {
        Intent intent = new Intent(a3.f181960a, (Class<?>) DownloadMainUI.class);
        intent.putExtra("appId", str);
        intent.putExtra("view_task", true);
        intent.putExtra("from_scene", 1);
        return PendingIntent.getActivity(a3.f181960a, (int) System.currentTimeMillis(), intent, eo.g0.a(0));
    }
}
