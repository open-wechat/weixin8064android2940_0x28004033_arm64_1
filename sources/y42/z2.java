package y42;

/* loaded from: classes2.dex */
public final class z2 extends androidx.lifecycle.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final Object f429737d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public Object f429738e;

    @Override // androidx.lifecycle.g0
    public Object getValue() {
        Object obj = this.f429738e;
        return obj == null ? super.getValue() : obj;
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.g0
    public void postValue(Object obj) {
        super.postValue(obj);
        synchronized (this.f429737d) {
            this.f429738e = obj;
        }
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.g0
    public void setValue(Object obj) {
        super.setValue(obj);
        synchronized (this.f429737d) {
            this.f429738e = null;
        }
    }
}
