package com.tencent.mm.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class MMService {

    /* renamed from: f */
    public Service f182722f;

    /* renamed from: d */
    public int f182720d = 0;

    /* renamed from: e */
    public ConcurrentHashMap f182721e = new ConcurrentHashMap();

    /* renamed from: g */
    public final Vector f182723g = new Vector();

    /* renamed from: h */
    public byte f182724h = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.IBinder a(android.content.Intent r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.service.MMService.a(android.content.Intent, java.lang.String):android.os.IBinder");
    }

    public String b() {
        return "MicroMsg.MMService";
    }

    public IBinder c(Intent intent) {
        m2.j(b(), "%s onBind()", "MicroMsg.MMService");
        return null;
    }

    public void d() {
        m2.j(b(), "%s onCreate()", "MicroMsg.MMService");
    }

    public void e() {
        m2.j(b(), "%s onDestroy()", "MicroMsg.MMService");
    }

    public void f(Intent intent, int i16) {
        m2.j(b(), "%s onStart()", "MicroMsg.MMService");
    }

    public int g(Intent intent, int i16, int i17) {
        m2.j(b(), "%s onStartCommand()", "MicroMsg.MMService");
        f(intent, i17);
        return 0;
    }

    public boolean h(Intent intent) {
        m2.j(b(), "%s onUnbind()", "MicroMsg.MMService");
        return false;
    }

    public void i(Intent intent) {
        Service service = this.f182722f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(service, arrayList.toArray(), "com/tencent/mm/service/MMService", "startActivity", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        service.startActivity((Intent) arrayList.get(0));
        a.f(service, "com/tencent/mm/service/MMService", "startActivity", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void stopSelf() {
        m2.j(b(), "%s stopSelf()", "MicroMsg.MMService");
        a(new Intent(), "stop");
    }
}
