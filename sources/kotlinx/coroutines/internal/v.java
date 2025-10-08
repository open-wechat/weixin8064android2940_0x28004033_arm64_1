package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293182a = AtomicReferenceFieldUpdater.newUpdater(v.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public v(boolean z16) {
        this._cur = new y(8, z16);
    }

    public final boolean a(Object obj) {
        while (true) {
            y yVar = (y) this._cur;
            int iA = yVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293182a;
                y yVarE = yVar.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarE) && atomicReferenceFieldUpdater.get(this) == yVar) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            y yVar = (y) this._cur;
            if (yVar.b()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293182a;
            y yVarE = yVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarE) && atomicReferenceFieldUpdater.get(this) == yVar) {
            }
        }
    }

    public final int c() {
        return ((y) this._cur).c();
    }

    public final Object d() {
        while (true) {
            y yVar = (y) this._cur;
            Object objF = yVar.f();
            if (objF != y.f293186g) {
                return objF;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293182a;
            y yVarE = yVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yVar, yVarE) && atomicReferenceFieldUpdater.get(this) == yVar) {
            }
        }
    }
}
