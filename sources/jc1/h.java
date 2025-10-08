package jc1;

import com.luggage.trace.ProfileInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class h implements b, fb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fb.b f279085a = new fb.a();

    public h() {
        init();
    }

    @Override // fb.b
    public void a(long j16, long j17, double d16) {
        ((fb.a) this.f279085a).a(j16, j17, d16);
    }

    @Override // fb.b
    public void b(String data, double d16) {
        o.g(data, "data");
        ((fb.a) this.f279085a).b(data, d16);
    }

    @Override // fb.b
    public void c(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        this.f279085a.c(category, name);
    }

    @Override // fb.b
    public void d(long j16, long j17) {
        ((fb.a) this.f279085a).d(j16, j17);
    }

    @Override // fb.b
    public void e(String filePath) {
        o.g(filePath, "filePath");
        ((fb.a) this.f279085a).e(filePath);
    }

    @Override // fb.b
    public void f(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
        ((fb.a) this.f279085a).f(category, name, d16, d17);
    }

    @Override // jc1.b
    public void flush() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // fb.b
    public void g() {
        this.f279085a.g();
    }

    @Override // fb.b
    public ProfileInfo h() {
        return ((fb.a) this.f279085a).h();
    }

    @Override // fb.b
    public void i() {
        ((fb.a) this.f279085a).i();
    }

    @Override // fb.b
    public void init() {
        this.f279085a.init();
    }

    @Override // fb.b
    /* renamed from: isTracing */
    public boolean getF27432a() {
        ((fb.a) this.f279085a).getClass();
        return true;
    }

    @Override // fb.b
    public void j(int i16) {
        ((fb.a) this.f279085a).j(i16);
    }

    @Override // fb.b
    public int k(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        return this.f279085a.k(category, name);
    }

    @Override // fb.b
    public void release() {
        this.f279085a.release();
    }
}
