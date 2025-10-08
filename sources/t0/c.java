package t0;

import java.util.Map;

/* loaded from: classes12.dex */
public class c extends m {

    /* renamed from: d */
    public final /* synthetic */ d f360035d;

    public c(d dVar) {
        this.f360035d = dVar;
    }

    @Override // t0.m
    public void a() {
        this.f360035d.clear();
    }

    @Override // t0.m
    public Object b(int i16, int i17) {
        return this.f360035d.f360043e[i16];
    }

    @Override // t0.m
    public Map c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // t0.m
    public int d() {
        return this.f360035d.f360044f;
    }

    @Override // t0.m
    public int e(Object obj) {
        return this.f360035d.indexOf(obj);
    }

    @Override // t0.m
    public int f(Object obj) {
        return this.f360035d.indexOf(obj);
    }

    @Override // t0.m
    public void g(Object obj, Object obj2) {
        this.f360035d.add(obj);
    }

    @Override // t0.m
    public void h(int i16) {
        this.f360035d.j(i16);
    }

    @Override // t0.m
    public Object i(int i16, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
