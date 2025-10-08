package nh;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f311203d;

    public b0(v vVar) {
        this.f311203d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var;
        m2.j("Matrix.battery.LifeCycle", "excessive cpu inspect", null);
        synchronized (this.f311203d.f311399b) {
            v vVar = this.f311203d;
            if (vVar.f311400c && (q0Var = vVar.f311405h) != null) {
                q0Var.a();
            }
            this.f311203d.f311405h = null;
        }
    }
}
