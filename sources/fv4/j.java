package fv4;

import android.os.Build;
import android.util.LongSparseArray;

/* loaded from: classes11.dex */
public class j extends LongSparseArray {

    /* renamed from: d, reason: collision with root package name */
    public LongSparseArray f233879d = null;

    @Override // android.util.LongSparseArray
    public void clear() {
        super.clear();
        gv4.d.a("MicroMsg.SVGLongSparseArray", "Found u! clear.", new Object[0]);
    }

    @Override // android.util.LongSparseArray
    public void delete(long j16) {
        super.delete(j16);
        gv4.d.a("MicroMsg.SVGLongSparseArray", "Found u! delete key %s", Long.valueOf(j16));
    }

    @Override // android.util.LongSparseArray
    public Object get(long j16, Object obj) {
        g gVarA;
        ThreadLocal threadLocal = k.f233893n;
        if (threadLocal.get() == null || !((Boolean) threadLocal.get()).booleanValue()) {
            synchronized (this.f233879d) {
                if (this.f233879d.indexOfKey(j16) >= 0) {
                    Object obj2 = this.f233879d.get(j16, obj);
                    if ((Build.VERSION.SDK_INT >= 28 && k.f233894o) && (gVarA = k.a(j16, (i) obj2)) != null) {
                        obj2 = !gVarA.f233870b ? gVarA.f233869a : null;
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                }
            }
        }
        return super.get(j16, obj);
    }

    @Override // android.util.LongSparseArray
    public void remove(long j16) {
        super.remove(j16);
        gv4.d.a("MicroMsg.SVGLongSparseArray", "Found u! remove key %s", Long.valueOf(j16));
    }
}
