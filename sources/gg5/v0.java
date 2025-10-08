package gg5;

import android.os.Looper;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public abstract class v0 {

    /* renamed from: a */
    public final z0 f247078a;

    /* renamed from: b */
    public final FutureTask f247079b;

    /* renamed from: c */
    public volatile int f247080c = 0;

    /* renamed from: d */
    public final AtomicBoolean f247081d = new AtomicBoolean();

    /* renamed from: e */
    public final AtomicBoolean f247082e = new AtomicBoolean();

    public v0() {
        w0 w0Var = new w0(this);
        this.f247078a = w0Var;
        this.f247079b = new x0(this, w0Var);
    }

    public abstract Object d(Object... objArr);

    public final void e(Object... objArr) {
        if (this.f247080c != 0) {
            int i16 = this.f247080c;
            if (i16 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i16 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f247080c = 1;
        Runnable runnable = new Runnable() { // from class: gg5.v0$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f247085d.h();
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            fe5.c.b(runnable);
        }
        this.f247078a.f247098d = objArr;
        fe5.b.f228424a.b(this.f247079b, "xweb_serial_async_task");
    }

    public void f(Object obj) {
    }

    public abstract void g(Object obj);

    public void h() {
    }

    public void i(Object... objArr) {
    }

    public final void j(Object... objArr) {
        y0 y0Var = new y0(this, objArr);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            fe5.c.b(y0Var);
        } else {
            y0Var.run();
        }
    }
}
