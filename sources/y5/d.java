package y5;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import t5.a0;
import z5.e;
import z5.f;
import z5.g;
import z5.h;
import z5.i;

/* loaded from: classes11.dex */
public class d implements z5.c {

    /* renamed from: d */
    public static final String f429981d = a0.e("WorkConstraintsTracker");

    /* renamed from: a */
    public final c f429982a;

    /* renamed from: b */
    public final z5.d[] f429983b;

    /* renamed from: c */
    public final Object f429984c;

    public d(Context context, f6.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f429982a = cVar;
        this.f429983b = new z5.d[]{new z5.a(applicationContext, aVar), new z5.b(applicationContext, aVar), new i(applicationContext, aVar), new e(applicationContext, aVar), new h(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar)};
        this.f429984c = new Object();
    }

    public boolean a(String str) {
        synchronized (this.f429984c) {
            for (z5.d dVar : this.f429983b) {
                Object obj = dVar.f441931b;
                if (obj != null && dVar.b(obj) && ((ArrayList) dVar.f441930a).contains(str)) {
                    a0.c().a(f429981d, String.format("Work %s constrained by %s", str, dVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    public void b(Iterable iterable) {
        synchronized (this.f429984c) {
            for (z5.d dVar : this.f429983b) {
                if (dVar.f441933d != null) {
                    dVar.f441933d = null;
                    dVar.d(null, dVar.f441931b);
                }
            }
            for (z5.d dVar2 : this.f429983b) {
                dVar2.c(iterable);
            }
            for (z5.d dVar3 : this.f429983b) {
                if (dVar3.f441933d != this) {
                    dVar3.f441933d = this;
                    dVar3.d(this, dVar3.f441931b);
                }
            }
        }
    }

    public void c() {
        synchronized (this.f429984c) {
            for (z5.d dVar : this.f429983b) {
                List list = dVar.f441930a;
                if (!((ArrayList) list).isEmpty()) {
                    ((ArrayList) list).clear();
                    a6.f fVar = dVar.f441932c;
                    synchronized (fVar.f1343c) {
                        if (fVar.f1344d.remove(dVar) && fVar.f1344d.isEmpty()) {
                            fVar.d();
                        }
                    }
                }
            }
        }
    }
}
