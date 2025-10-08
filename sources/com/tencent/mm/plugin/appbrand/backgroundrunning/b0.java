package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class b0 implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f72536a = new LinkedList();

    public final void a(ArrayList arrayList, Class cls) {
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, cls);
        intent.putParcelableArrayListExtra("key_apps", arrayList);
        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, start foreground service:%s", cls);
        try {
            a3.f181960a.startService(intent);
        } catch (IllegalStateException e16) {
            m2.n("MicroMsg.AppBrandForegroundNotificationManager", e16, "", new Object[0]);
        }
    }

    public final void b(ArrayList arrayList, Class cls) {
        Intent intent = new Intent();
        intent.setClass(a3.f181960a, cls);
        intent.putParcelableArrayListExtra("key_apps", arrayList);
        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, stop foreground service:%s", cls);
        a3.f181960a.stopService(intent);
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.w0
    public synchronized void y(List list, AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel, int i16) {
        boolean z16 = false;
        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, operation:%s, change:%s", appBrandBackgroundRunningOperationParcel, Integer.valueOf(i16));
        if (i16 == 0) {
            return;
        }
        if (list == null || list.isEmpty()) {
            m2.j("MicroMsg.AppBrandForegroundNotificationManager", "needForegroundNotify, apps is empty", null);
        } else {
            z16 = true;
        }
        if (i16 != 2 && i16 != 4) {
            if ((i16 == 1 || i16 == 3) && appBrandBackgroundRunningOperationParcel.f72519h != null && appBrandBackgroundRunningOperationParcel.f72524p != -1) {
                Class cls = ((com.tencent.mm.plugin.appbrand.task.j) com.tencent.mm.plugin.appbrand.task.s0.B().e(appBrandBackgroundRunningOperationParcel.f72524p)).f83865j;
                if (appBrandBackgroundRunningOperationParcel.f72518g == 1) {
                    a((ArrayList) list, cls);
                    this.f72536a.remove(cls);
                    this.f72536a.addFirst(cls);
                } else {
                    b((ArrayList) list, cls);
                    this.f72536a.remove(cls);
                }
            }
            if (z16) {
                m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, update notification by app changes", null);
                Class cls2 = !this.f72536a.isEmpty() ? (Class) this.f72536a.getFirst() : null;
                if (cls2 != null) {
                    a((ArrayList) list, cls2);
                } else {
                    m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, update notification but foregroundServiceClass is null, ignored", null);
                }
            } else {
                m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, cancel notification when no apps", null);
                Iterator it = this.f72536a.iterator();
                while (it.hasNext()) {
                    Class cls3 = (Class) it.next();
                    if (cls3 != null) {
                        b((ArrayList) list, cls3);
                    } else {
                        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, cancel notification but foregroundServiceClass is null, ignored", null);
                    }
                }
                this.f72536a.clear();
            }
            return;
        }
        if (z16) {
            m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, update notification by usage changes", null);
            Class cls4 = !this.f72536a.isEmpty() ? (Class) this.f72536a.getFirst() : null;
            if (cls4 != null) {
                a((ArrayList) list, cls4);
            } else {
                m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, update notification but foregroundServiceClass is null, ignored", null);
            }
        } else {
            m2.j("MicroMsg.AppBrandForegroundNotificationManager", "onBackgroundRunningAppChanged, update notification but notification is null, ignored", null);
        }
    }
}
