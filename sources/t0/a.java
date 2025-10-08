package t0;

import java.util.Map;

/* loaded from: classes12.dex */
public class a extends m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f360033d;

    public a(b bVar) {
        this.f360033d = bVar;
    }

    @Override // t0.m
    public void a() {
        this.f360033d.clear();
    }

    @Override // t0.m
    public Object b(int i16, int i17) {
        return this.f360033d.f360073e[(i16 << 1) + i17];
    }

    @Override // t0.m
    public Map c() {
        return this.f360033d;
    }

    @Override // t0.m
    public int d() {
        return this.f360033d.f360074f;
    }

    @Override // t0.m
    public int e(Object obj) {
        return this.f360033d.e(obj);
    }

    @Override // t0.m
    public int f(Object obj) {
        return this.f360033d.g(obj);
    }

    @Override // t0.m
    public void g(Object obj, Object obj2) {
        this.f360033d.put(obj, obj2);
    }

    @Override // t0.m
    public void h(int i16) {
        this.f360033d.i(i16);
    }

    @Override // t0.m
    public Object i(int i16, Object obj) {
        int i17 = (i16 << 1) + 1;
        Object[] objArr = this.f360033d.f360073e;
        Object obj2 = objArr[i17];
        objArr[i17] = obj;
        return obj2;
    }
}
