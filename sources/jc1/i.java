package jc1;

import com.luggage.trace.PerfettoTrace;
import com.luggage.trace.ProfileInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i implements b, fb.b {

    /* renamed from: b, reason: collision with root package name */
    public static final i f279086b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fb.b f279087a = new PerfettoTrace();

    static {
        i iVar = new i();
        f279086b = iVar;
        iVar.init();
        iVar.i();
    }

    @Override // fb.b
    public void a(long j16, long j17, double d16) {
        this.f279087a.getClass();
    }

    @Override // fb.b
    public void b(String data, double d16) {
        o.g(data, "data");
        ((PerfettoTrace) this.f279087a).getClass();
    }

    @Override // fb.b
    public void c(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        ((PerfettoTrace) this.f279087a).c(category, name);
    }

    @Override // fb.b
    public void d(long j16, long j17) {
        ((PerfettoTrace) this.f279087a).d(j16, j17);
    }

    @Override // fb.b
    public void e(String filePath) {
        o.g(filePath, "filePath");
        ((PerfettoTrace) this.f279087a).e(filePath);
    }

    @Override // fb.b
    public void f(String category, String name, double d16, double d17) {
        o.g(category, "category");
        o.g(name, "name");
        ((PerfettoTrace) this.f279087a).f(category, name, d16, d17);
    }

    @Override // jc1.b
    public void flush() {
    }

    @Override // fb.b
    public void g() {
        ((PerfettoTrace) this.f279087a).g();
    }

    @Override // fb.b
    public ProfileInfo h() {
        ((PerfettoTrace) this.f279087a).getClass();
        return null;
    }

    @Override // fb.b
    public void i() {
        ((PerfettoTrace) this.f279087a).i();
    }

    @Override // fb.b
    public void init() {
        ((PerfettoTrace) this.f279087a).init();
    }

    @Override // fb.b
    /* renamed from: isTracing */
    public boolean getF27432a() {
        return ((PerfettoTrace) this.f279087a).f27432a;
    }

    @Override // fb.b
    public void j(int i16) {
        this.f279087a.getClass();
    }

    @Override // fb.b
    public int k(String category, String name) {
        o.g(category, "category");
        o.g(name, "name");
        return this.f279087a.k(category, name);
    }

    @Override // fb.b
    public void release() {
        this.f279087a.release();
    }
}
