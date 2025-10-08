package mj0;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes15.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f305592a;

    /* renamed from: b, reason: collision with root package name */
    public final sj0.a f305593b;

    /* renamed from: c, reason: collision with root package name */
    public final int f305594c;

    public n(Object obj) {
        this.f305593b = new sj0.a("");
        this.f305592a = new WeakReference(obj);
        if (obj != null) {
            this.f305594c = obj.hashCode();
        } else {
            this.f305594c = hashCode();
        }
    }

    public Object a() {
        WeakReference weakReference = this.f305592a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public View b() {
        Object obj;
        WeakReference weakReference = this.f305592a;
        if (weakReference == null || (obj = weakReference.get()) == null || !(obj instanceof View)) {
            return null;
        }
        return (View) obj;
    }

    public n(Object obj, sj0.a aVar) {
        this.f305593b = new sj0.a("");
        this.f305592a = new WeakReference(obj);
        if (obj != null) {
            this.f305594c = obj.hashCode();
        } else {
            this.f305594c = hashCode();
        }
        this.f305593b = aVar;
    }
}
