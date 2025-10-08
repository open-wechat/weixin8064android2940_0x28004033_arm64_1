package ld;

import android.content.res.Configuration;
import com.tencent.mm.plugin.appbrand.page.p5;
import db1.j;

/* loaded from: classes8.dex */
public class d implements j, db1.c {

    /* renamed from: a, reason: collision with root package name */
    public final a f297484a;

    /* renamed from: b, reason: collision with root package name */
    public final p5 f297485b;

    public d(p5 p5Var) {
        this.f297484a = new a(p5Var);
        this.f297485b = p5Var;
    }

    @Override // db1.j
    public void a() {
        this.f297485b.v0(new c(this));
    }

    @Override // db1.c
    public void b() {
        this.f297484a.c();
    }

    @Override // db1.c
    public void c() {
        this.f297484a.getClass();
    }

    @Override // db1.j
    public void d() {
        this.f297485b.v0(new b(this));
    }

    @Override // db1.j
    public boolean e() {
        return this.f297484a.f297481b == fb1.d.HIDDEN;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // db1.c
    public void onDestroy() {
    }
}
