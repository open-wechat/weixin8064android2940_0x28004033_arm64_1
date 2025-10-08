package j1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f275526a;

    /* renamed from: b, reason: collision with root package name */
    public final List f275527b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public Object f275528c;

    public a(Object obj) {
        this.f275526a = obj;
        this.f275528c = obj;
    }

    @Override // j1.e
    public Object a() {
        return this.f275528c;
    }

    @Override // j1.e
    public void c() {
    }

    @Override // j1.e
    public final void clear() {
        ((ArrayList) this.f275527b).clear();
        this.f275528c = this.f275526a;
        j();
    }

    @Override // j1.e
    public void d() {
    }

    @Override // j1.e
    public void h(Object obj) {
        ((ArrayList) this.f275527b).add(this.f275528c);
        this.f275528c = obj;
    }

    @Override // j1.e
    public void i() {
        List list = this.f275527b;
        if (!(!list.isEmpty())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f275528c = ((ArrayList) list).remove(((ArrayList) list).size() - 1);
    }

    public abstract void j();
}
