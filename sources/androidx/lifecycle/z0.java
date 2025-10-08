package androidx.lifecycle;

import android.os.Handler;

/* loaded from: classes11.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f7345a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f7346b = new Handler();

    /* renamed from: c, reason: collision with root package name */
    public y0 f7347c;

    public z0(y yVar) {
        this.f7345a = new b0(yVar);
    }

    public final void a(m mVar) {
        y0 y0Var = this.f7347c;
        if (y0Var != null) {
            y0Var.run();
        }
        y0 y0Var2 = new y0(this.f7345a, mVar);
        this.f7347c = y0Var2;
        this.f7346b.postAtFrontOfQueue(y0Var2);
    }
}
