package y55;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class i implements c65.b {

    /* renamed from: e */
    public f f430123e;

    /* renamed from: f */
    public a65.b f430124f;

    /* renamed from: d */
    public final h f430122d = h.f430118d;

    /* renamed from: g */
    public final c65.c f430125g = new c65.c();

    public a65.b a(Activity activity, Class cls) {
        a65.b bVar;
        if (activity.isFinishing() || activity.isDestroyed()) {
            d65.b.a("Vending.Presenter", "Activity %s is finished! This is invalid!", activity);
            return null;
        }
        synchronized (this) {
            a65.b bVar2 = this.f430124f;
            if (bVar2 == null) {
                try {
                    a65.b bVar3 = (a65.b) cls.newInstance();
                    this.f430124f = bVar3;
                    if (this.f430123e == null) {
                        this.f430123e = (f) bVar3.a();
                    }
                    d();
                    bVar = this.f430124f;
                } catch (IllegalAccessException | InstantiationException unused) {
                    throw new InternalError("Could not create interactor api instance : " + cls.toString());
                }
            } else {
                if (!cls.isInstance(bVar2)) {
                    throw new IllegalAccessError("Only one interactor pair with one presenter! duplicate pairWith : " + cls.toString());
                }
                bVar = this.f430124f;
            }
        }
        return bVar;
    }

    public f b(Activity activity, Class cls) {
        f fVar;
        if (activity.isFinishing() || activity.isDestroyed()) {
            d65.b.a("Vending.Presenter", "Activity %s is finished! This is invalid!", activity);
            return null;
        }
        synchronized (this) {
            a65.b bVar = this.f430124f;
            if (bVar != null) {
                fVar = (f) bVar.a();
            } else {
                f fVar2 = this.f430123e;
                if (fVar2 == null) {
                    try {
                        this.f430123e = (f) cls.newInstance();
                        d();
                        fVar = this.f430123e;
                    } catch (IllegalAccessException | InstantiationException unused) {
                        throw new InternalError("Could not create interactor instance : " + cls.toString());
                    }
                } else {
                    if (!cls.isInstance(fVar2)) {
                        throw new IllegalAccessError("Only one interactor pair with one presenter! duplicate pairWith : " + cls.toString());
                    }
                    fVar = this.f430123e;
                }
            }
        }
        return fVar;
    }

    public void c(Intent intent, Context context) {
        synchronized (this) {
            nh5.a.d("You must pair this presenter with a interactor!", this.f430123e);
            f fVar = this.f430123e;
            fVar.f430117p = context;
            fVar.f430116o = new b65.a(intent);
        }
        e(1);
    }

    public final void d() {
        h hVar = this.f430122d;
        if (hVar != null) {
            f fVar = this.f430123e;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hVar.f430119a;
            if (concurrentHashMap.containsKey(this)) {
                d65.b.a("Vending.InteractorManager", "duplicate activity and interactor.", new Object[0]);
                return;
            }
            concurrentHashMap.put(this, fVar);
            d65.b.b("Vending.InteractorManager", "presenter %s hash %s interactor %s looper %s", this, Integer.valueOf(hashCode()), fVar, Looper.myLooper());
            int i16 = hVar.f430120b.get(hashCode(), 0);
            if (i16 <= 0 || i16 >= 4) {
                return;
            }
            Handler handler = hVar.f430121c;
            if (i16 >= 1) {
                handler.sendMessage(handler.obtainMessage(1, fVar));
            }
            if (i16 >= 2) {
                handler.sendMessage(handler.obtainMessage(2, fVar));
            }
            if (i16 >= 3) {
                handler.sendMessage(handler.obtainMessage(3, fVar));
            }
            if (i16 >= 4) {
                handler.sendMessage(handler.obtainMessage(4, fVar));
            }
        }
    }

    public final void e(int i16) {
        h hVar = this.f430122d;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hVar.f430119a;
        f fVar = (f) concurrentHashMap.get(this);
        if (fVar != null) {
            if (i16 == 1) {
                d65.b.b("Vending.InteractorManager", "onCreate interactor %s presenter %s %s %s", fVar, this, Integer.valueOf(hashCode()), Looper.myLooper());
            } else if (i16 != 2 && i16 != 3) {
                if (i16 != 4) {
                    d65.b.b("Vending.InteractorManager", "Unknow phase %s, interactor %s activity %s %s %s", Integer.valueOf(i16), fVar, this, Integer.valueOf(hashCode()), Looper.myLooper());
                    return;
                } else {
                    d65.b.b("Vending.InteractorManager", "onDestroy interactor %s activity %s %s %s", fVar, this, Integer.valueOf(hashCode()), Looper.myLooper());
                    concurrentHashMap.remove(this);
                }
            }
            Handler handler = hVar.f430121c;
            handler.sendMessage(handler.obtainMessage(i16, fVar));
        }
        hVar.f430120b.put(hashCode(), i16);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        nh5.a.g("target must be a ILifeCycle", aVar instanceof c65.a);
        this.f430125g.keep(aVar);
    }
}
