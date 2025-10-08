package com.tencent.xweb.pinus.sdk.process;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import bg5.a;
import dg5.e;
import gg5.w3;

/* loaded from: classes6.dex */
public class ContentChildProcessService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public a f204455d;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (this.f204455d == null) {
            a aVar = new a(intent, this, getApplicationContext());
            this.f204455d = aVar;
            try {
                w3.f("ChildProcessServiceWrapper", "onCreate, call");
                aVar.d().getMethod("onCreate", new Class[0]).invoke(aVar.f15734e, new Object[0]);
            } catch (Throwable th6) {
                String stackTraceString = Log.getStackTraceString(th6);
                w3.d("ChildProcessServiceWrapper", "onCreate, error", th6);
                e.a(aVar.b(), aVar.f15733d, aVar.f15732c, 1, aVar.e(), stackTraceString);
            }
        }
        a aVar2 = this.f204455d;
        aVar2.getClass();
        try {
            w3.f("ChildProcessServiceWrapper", "onBind, call");
            return (IBinder) aVar2.d().getMethod("onBind", Intent.class).invoke(aVar2.f15734e, intent);
        } catch (Throwable th7) {
            String stackTraceString2 = Log.getStackTraceString(th7);
            w3.d("ChildProcessServiceWrapper", "onBind, error", th7);
            e.a(aVar2.b(), aVar2.f15733d, aVar2.f15732c, 2, aVar2.e(), stackTraceString2);
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f204455d;
        aVar.getClass();
        try {
            w3.f("ChildProcessServiceWrapper", "onDestroy, call");
            aVar.d().getMethod("onDestroy", new Class[0]).invoke(aVar.f15734e, new Object[0]);
        } catch (Throwable th6) {
            String stackTraceString = Log.getStackTraceString(th6);
            w3.d("ChildProcessServiceWrapper", "onDestroy, error", th6);
            e.a(aVar.b(), aVar.f15733d, aVar.f15732c, 3, aVar.e(), stackTraceString);
        }
        this.f204455d = null;
    }
}
