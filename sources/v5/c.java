package v5;

import android.content.Context;
import android.text.TextUtils;
import d6.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t5.a0;
import t5.o0;
import t5.q0;
import u5.f;
import u5.w;
import y5.d;

/* loaded from: classes11.dex */
public class c implements f, y5.c, u5.b {

    /* renamed from: o, reason: collision with root package name */
    public static final String f378358o = a0.e("GreedyScheduler");

    /* renamed from: d, reason: collision with root package name */
    public final Context f378359d;

    /* renamed from: e, reason: collision with root package name */
    public final w f378360e;

    /* renamed from: f, reason: collision with root package name */
    public final d f378361f;

    /* renamed from: h, reason: collision with root package name */
    public final b f378363h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f378364i;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f378366n;

    /* renamed from: g, reason: collision with root package name */
    public final Set f378362g = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    public final Object f378365m = new Object();

    public c(Context context, t5.d dVar, f6.a aVar, w wVar) {
        this.f378359d = context;
        this.f378360e = wVar;
        this.f378361f = new d(context, aVar, this);
        this.f378363h = new b(this, dVar.f361469e);
    }

    @Override // y5.c
    public void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            a0.c().a(f378358o, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f378360e.h(str);
        }
    }

    @Override // u5.f
    public void b(String str) {
        Runnable runnable;
        Boolean bool = this.f378366n;
        w wVar = this.f378360e;
        if (bool == null) {
            this.f378366n = Boolean.valueOf(j.a(this.f378359d, wVar.f369965b));
        }
        boolean zBooleanValue = this.f378366n.booleanValue();
        String str2 = f378358o;
        if (!zBooleanValue) {
            a0.c().d(str2, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        if (!this.f378364i) {
            wVar.f369969f.a(this);
            this.f378364i = true;
        }
        a0.c().a(str2, String.format("Cancelling work ID %s", str), new Throwable[0]);
        b bVar = this.f378363h;
        if (bVar != null && (runnable = (Runnable) ((HashMap) bVar.f378357c).remove(str)) != null) {
            ((u5.a) bVar.f378356b).f369900a.removeCallbacks(runnable);
        }
        wVar.h(str);
    }

    @Override // u5.f
    public boolean c() {
        return false;
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        synchronized (this.f378365m) {
            Iterator it = ((HashSet) this.f378362g).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c6.w wVar = (c6.w) it.next();
                if (wVar.f19742a.equals(str)) {
                    a0.c().a(f378358o, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    ((HashSet) this.f378362g).remove(wVar);
                    this.f378361f.b(this.f378362g);
                    break;
                }
            }
        }
    }

    @Override // u5.f
    public void e(c6.w... wVarArr) {
        if (this.f378366n == null) {
            this.f378366n = Boolean.valueOf(j.a(this.f378359d, this.f378360e.f369965b));
        }
        if (!this.f378366n.booleanValue()) {
            a0.c().d(f378358o, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        if (!this.f378364i) {
            this.f378360e.f369969f.a(this);
            this.f378364i = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (c6.w wVar : wVarArr) {
            long jA = wVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (wVar.f19743b == q0.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    b bVar = this.f378363h;
                    if (bVar != null) {
                        HashMap map = (HashMap) bVar.f378357c;
                        Runnable runnable = (Runnable) map.remove(wVar.f19742a);
                        o0 o0Var = bVar.f378356b;
                        if (runnable != null) {
                            ((u5.a) o0Var).f369900a.removeCallbacks(runnable);
                        }
                        a aVar = new a(bVar, wVar);
                        map.put(wVar.f19742a, aVar);
                        ((u5.a) o0Var).f369900a.postDelayed(aVar, wVar.a() - System.currentTimeMillis());
                    }
                } else if (wVar.b()) {
                    t5.f fVar = wVar.f19751j;
                    if (fVar.f361477c) {
                        a0.c().a(f378358o, String.format("Ignoring WorkSpec %s, Requires device idle.", wVar), new Throwable[0]);
                    } else if (((HashSet) fVar.f361482h.f361486a).size() > 0) {
                        a0.c().a(f378358o, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", wVar), new Throwable[0]);
                    } else {
                        hashSet.add(wVar);
                        hashSet2.add(wVar.f19742a);
                    }
                } else {
                    a0.c().a(f378358o, String.format("Starting work for %s", wVar.f19742a), new Throwable[0]);
                    this.f378360e.g(wVar.f19742a, null);
                }
            }
        }
        synchronized (this.f378365m) {
            if (!hashSet.isEmpty()) {
                a0.c().a(f378358o, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                this.f378362g.addAll(hashSet);
                this.f378361f.b(this.f378362g);
            }
        }
    }

    @Override // y5.c
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            a0.c().a(f378358o, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f378360e.g(str, null);
        }
    }
}
