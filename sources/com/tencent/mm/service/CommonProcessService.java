package com.tencent.mm.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import gu4.a;
import gu4.h0;
import gu4.j;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import wd5.f;
import wd5.i;

/* loaded from: classes11.dex */
public class CommonProcessService extends Service {

    /* renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f182714g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public static WeakReference f182715h;

    /* renamed from: d, reason: collision with root package name */
    public Handler f182716d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f182717e;

    /* renamed from: f, reason: collision with root package name */
    public final j f182718f = new a(this);

    public static void a(CommonProcessService commonProcessService, Boolean bool, Runnable runnable) {
        commonProcessService.getClass();
        if (!bool.booleanValue()) {
            commonProcessService.f182716d.post(runnable);
            return;
        }
        if (commonProcessService.f182717e == null) {
            synchronized (commonProcessService) {
                if (commonProcessService.f182717e == null) {
                    int i16 = i.f391268b;
                    HandlerThread handlerThreadA = f.a("push-worker", 5);
                    handlerThreadA.start();
                    commonProcessService.f182717e = new Handler(handlerThreadA.getLooper());
                }
            }
        }
        commonProcessService.f182717e.post(runnable);
    }

    public static MMService b(CommonProcessService commonProcessService, String str) {
        commonProcessService.getClass();
        ConcurrentHashMap concurrentHashMap = f182714g;
        MMService mMService = (MMService) concurrentHashMap.get(str);
        if (mMService != null) {
            return mMService;
        }
        MMService mMService2 = (MMService) Class.forName(str).newInstance();
        mMService2.f182721e = concurrentHashMap;
        mMService2.f182722f = commonProcessService;
        concurrentHashMap.put(str, mMService2);
        return mMService2;
    }

    public String c() {
        return "MicroMsg.MMProcessService";
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j(c(), "onBind()", null);
        h0.a(intent);
        return this.f182718f;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j(c(), "onCreate()", null);
        System.currentTimeMillis();
        this.f182716d = new Handler();
        super.onCreate();
        f182715h = new WeakReference(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j(c(), "onDestroy()", null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m2.j(c(), "onRebind()", null);
        h0.a(intent);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i16) {
        m2.j(c(), "onStart()", null);
        h0.a(intent);
        super.onStart(intent, i16);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j(c(), "onStartCommand()", null);
        h0.a(intent);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m2.j(c(), "onUnbind()", null);
        return super.onUnbind(intent);
    }
}
