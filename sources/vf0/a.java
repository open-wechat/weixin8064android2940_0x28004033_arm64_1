package vf0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import rd5.t0;
import rd5.u0;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f381303d;

    public a(b bVar) {
        this.f381303d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f381303d.a()) {
            Object[] objArr = new Object[1];
            objArr[0] = this.f381303d.c() != null ? this.f381303d.c() : "";
            m2.e("Kara.BaseCollector", "%s no working", objArr);
            return;
        }
        Object[] objArr2 = new Object[1];
        objArr2[0] = this.f381303d.c() != null ? this.f381303d.c() : "";
        m2.j("Kara.BaseCollector", "%s finish working", objArr2);
        u0 u0Var = t0.f344539d;
        b bVar = this.f381303d;
        Runnable runnable = bVar.f381304a;
        long jB = bVar.b() == 0 ? 1800000L : this.f381303d.b();
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        Objects.requireNonNull(runnable);
        t0Var.t(runnable, jB, null);
    }
}
