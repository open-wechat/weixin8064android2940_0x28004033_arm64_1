package nh;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f311201d;

    public a0(v vVar) {
        this.f311201d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Matrix.battery.LifeCycle", "excessive cpu start", null);
        synchronized (this.f311201d.f311399b) {
            v vVar = this.f311201d;
            if (vVar.f311400c) {
                q0 q0Var = new q0("ExcessiveCpu");
                vVar.f311405h = q0Var;
                q0Var.b();
                v vVar2 = this.f311201d;
                vVar2.f311412o.f391888h.f423266f.postDelayed(vVar2.f311411n, 900000L);
            }
        }
    }
}
