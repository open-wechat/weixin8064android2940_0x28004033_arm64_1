package com.tencent.matrix.resource;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes11.dex */
public abstract class MatrixJobIntentService extends Service {

    /* renamed from: i */
    public static final Object f34339i = new Object();

    /* renamed from: m */
    public static final HashMap f34340m = new HashMap();

    /* renamed from: d */
    public d f34341d;

    /* renamed from: e */
    public k f34342e;

    /* renamed from: f */
    public c f34343f;

    /* renamed from: g */
    public boolean f34344g = false;

    /* renamed from: h */
    public final ArrayList f34345h;

    public MatrixJobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f34345h = null;
        } else {
            this.f34345h = new ArrayList();
        }
    }

    public static void a(Context context, Class cls, int i16, Intent intent) {
        ComponentName componentName = new ComponentName(context, (Class<?>) cls);
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f34339i) {
            k kVarC = c(context, componentName, true, i16);
            kVarC.b(i16);
            kVarC.a(intent);
        }
    }

    public static k c(Context context, ComponentName componentName, boolean z16, int i16) {
        k eVar;
        HashMap map = f34340m;
        k kVar = (k) map.get(componentName);
        if (kVar != null) {
            return kVar;
        }
        if (Build.VERSION.SDK_INT < 26) {
            eVar = new e(context, componentName);
        } else {
            if (!z16) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            eVar = new j(context, componentName, i16);
        }
        k kVar2 = eVar;
        map.put(componentName, kVar2);
        return kVar2;
    }

    public void b(boolean z16) {
        if (this.f34343f == null) {
            this.f34343f = new c(this);
            k kVar = this.f34342e;
            if (kVar != null && z16) {
                kVar.d();
            }
            this.f34343f.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void d(Intent intent);

    public void e() {
        ArrayList arrayList = this.f34345h;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f34343f = null;
                ArrayList arrayList2 = this.f34345h;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    b(false);
                } else if (!this.f34344g) {
                    this.f34342e.c();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        d dVar = this.f34341d;
        if (dVar != null) {
            return ((i) dVar).getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f34341d = new i(this);
            this.f34342e = null;
        } else {
            this.f34341d = null;
            this.f34342e = c(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f34345h;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f34344g = true;
                this.f34342e.c();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        if (this.f34345h == null) {
            return 2;
        }
        this.f34342e.e();
        synchronized (this.f34345h) {
            ArrayList arrayList = this.f34345h;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new f(this, intent, i17));
            b(true);
        }
        return 3;
    }
}
