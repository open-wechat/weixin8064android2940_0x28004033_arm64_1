package d6;

import android.content.Context;
import c6.g0;
import java.util.UUID;
import t5.q0;

/* loaded from: classes11.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6.m f208273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ UUID f208274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t5.o f208275f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f208276g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f208277h;

    public s(t tVar, e6.m mVar, UUID uuid, t5.o oVar, Context context) {
        this.f208277h = tVar;
        this.f208273d = mVar;
        this.f208274e = uuid;
        this.f208275f = oVar;
        this.f208276g = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!(this.f208273d.f218953d instanceof e6.c)) {
                String string = this.f208274e.toString();
                q0 q0VarF = ((g0) this.f208277h.f208280c).f(string);
                if (q0VarF == null || q0VarF.h()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                ((u5.e) this.f208277h.f208279b).e(string, this.f208275f);
                this.f208276g.startService(b6.d.b(this.f208276g, string, this.f208275f));
            }
            this.f208273d.i(null);
        } catch (Throwable th6) {
            this.f208273d.j(th6);
        }
    }
}
