package androidx.core.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import s3.r;
import s3.s;
import s3.t;
import s3.u;
import s3.x;
import s3.y;

@Deprecated
/* loaded from: classes11.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: i */
    public static final HashMap f6698i = new HashMap();

    /* renamed from: d */
    public s f6699d;

    /* renamed from: e */
    public y f6700e;

    /* renamed from: f */
    public r f6701f;

    /* renamed from: g */
    public boolean f6702g = false;

    /* renamed from: h */
    public final ArrayList f6703h;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f6703h = null;
        } else {
            this.f6703h = new ArrayList();
        }
    }

    public void a(boolean z16) {
        if (this.f6701f == null) {
            this.f6701f = new r(this);
            y yVar = this.f6700e;
            if (yVar != null && z16) {
                yVar.b();
            }
            this.f6701f.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void b(Intent intent);

    public void c() {
        ArrayList arrayList = this.f6703h;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f6701f = null;
                ArrayList arrayList2 = this.f6703h;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    a(false);
                } else if (!this.f6702g) {
                    this.f6700e.a();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        s sVar = this.f6699d;
        if (sVar != null) {
            return ((x) sVar).getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 26) {
            this.f6699d = new x(this);
            this.f6700e = null;
            return;
        }
        this.f6699d = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap map = f6698i;
        y tVar = (y) map.get(componentName);
        if (tVar == null) {
            if (i16 >= 26) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            tVar = new t(this, componentName);
            map.put(componentName, tVar);
        }
        this.f6700e = tVar;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f6703h;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f6702g = true;
                this.f6700e.a();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        if (this.f6703h == null) {
            return 2;
        }
        this.f6700e.c();
        synchronized (this.f6703h) {
            ArrayList arrayList = this.f6703h;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new u(this, intent, i17));
            a(true);
        }
        return 3;
    }
}
