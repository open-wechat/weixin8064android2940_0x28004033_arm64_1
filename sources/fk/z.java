package fk;

import android.os.Looper;
import com.eclipsesource.mmv8.V8ScriptException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class z implements r {

    /* renamed from: b, reason: collision with root package name */
    public final Looper f230180b;

    /* renamed from: c, reason: collision with root package name */
    public final y f230181c;

    /* renamed from: a, reason: collision with root package name */
    public q f230179a = null;

    /* renamed from: d, reason: collision with root package name */
    public final o0 f230182d = new o0();

    /* renamed from: e, reason: collision with root package name */
    public Runnable f230183e = null;

    public z(Looper looper) {
        this.f230180b = looper;
        this.f230181c = new y(this, looper);
    }

    @Override // fk.r
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("resumeLoopTasks", "should not to be here", null);
    }

    @Override // fk.r
    public void b(Runnable runnable) {
        this.f230183e = runnable;
    }

    @Override // fk.r
    public void c(q qVar) {
        this.f230179a = qVar;
    }

    @Override // fk.r
    public boolean d() {
        com.tencent.mm.sdk.platformtools.m2.e("doInnerLoopTask", "should not to be here", null);
        return true;
    }

    @Override // fk.r
    public String e() {
        return (String) ((LinkedBlockingDeque) this.f230182d.f230056b).peek();
    }

    @Override // fk.r
    public boolean f() {
        return this.f230180b.getThread().getId() == Thread.currentThread().getId();
    }

    @Override // fk.r
    public void g(Runnable runnable, long j16, boolean z16) {
        this.f230181c.post(runnable);
    }

    @Override // fk.r
    public void h() {
        Looper.loop();
        Runnable runnable = this.f230183e;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // fk.r
    public void i(boolean z16) {
        this.f230182d.f230055a = z16;
    }

    @Override // fk.r
    public void j(Runnable runnable, boolean z16) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() != this.f230180b.getThread().getId()) {
            this.f230181c.post(runnable);
            return;
        }
        try {
            runnable.run();
        } catch (V8ScriptException e16) {
            q qVar = this.f230179a;
            if (qVar != null) {
                a aVar = ((f) qVar).f229973a.f229965e;
                AtomicInteger atomicInteger = a.f229913x;
                aVar.f(e16);
            }
        }
        if (this.f230182d.f230055a) {
            ((LinkedBlockingDeque) this.f230182d.f230056b).remove(null);
        }
    }

    @Override // fk.r
    public void pause() {
    }

    @Override // fk.r
    public void quit() {
        this.f230180b.quitSafely();
    }

    @Override // fk.r
    public void resume() {
    }
}
