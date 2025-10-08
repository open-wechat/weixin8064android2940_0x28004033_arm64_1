package k21;

import android.content.res.Configuration;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public class m implements db1.j, db1.c {

    /* renamed from: a, reason: collision with root package name */
    public final ld.d f285787a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f285788b = false;

    public m(p5 p5Var) {
        this.f285787a = new ld.d(p5Var);
        g gVar = ((k6) p5Var.getRuntime()).f79178z2;
        Runnable runnable = new Runnable() { // from class: k21.m$$a
            @Override // java.lang.Runnable
            public final void run() {
                m mVar = this.f285789d;
                mVar.f285788b = true;
                mVar.b();
            }
        };
        if (gVar.f285773c.ordinal() >= 3) {
            runnable.run();
        } else {
            gVar.f285774d.add(runnable);
        }
    }

    @Override // db1.j
    public void a() {
        if (this.f285788b) {
            this.f285787a.a();
        }
    }

    @Override // db1.c
    public void b() {
        if (this.f285788b) {
            this.f285787a.b();
        }
    }

    @Override // db1.c
    public void c() {
        if (this.f285788b) {
            this.f285787a.c();
        }
    }

    @Override // db1.j
    public void d() {
        if (this.f285788b) {
            this.f285787a.d();
        }
    }

    @Override // db1.j
    public boolean e() {
        if (this.f285788b) {
            return this.f285787a.e();
        }
        return false;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration configuration) {
        if (this.f285788b) {
            this.f285787a.getClass();
        }
    }

    @Override // db1.c
    public void onDestroy() {
        if (this.f285788b) {
            this.f285787a.getClass();
        }
    }
}
