package rk;

/* loaded from: classes13.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public Object f346715a;

    public i(Object obj) {
        this.f346715a = obj;
    }

    public synchronized boolean a(Object... objArr) {
        for (Object obj : objArr) {
            if (this.f346715a.equals(obj)) {
                return true;
            }
        }
        return false;
    }
}
