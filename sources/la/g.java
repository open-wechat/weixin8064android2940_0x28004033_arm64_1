package la;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes14.dex */
public abstract class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f296937d;

    /* renamed from: e, reason: collision with root package name */
    public int f296938e = -1;

    /* renamed from: f, reason: collision with root package name */
    public m f296939f;

    /* renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray f296940g;

    /* renamed from: h, reason: collision with root package name */
    public h f296941h;

    /* renamed from: i, reason: collision with root package name */
    public y f296942i;

    /* renamed from: m, reason: collision with root package name */
    public y f296943m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f296944n;

    public g(z zVar) {
        this.f296944n = zVar;
        this.f296937d = zVar.f296966f.length - 1;
        a();
    }

    public final void a() {
        boolean z16;
        this.f296942i = null;
        h hVar = this.f296941h;
        if (hVar != null) {
            while (true) {
                h hVarB = hVar.b();
                this.f296941h = hVarB;
                if (hVarB == null) {
                    break;
                }
                if (b(hVarB)) {
                    z16 = true;
                    break;
                }
                hVar = this.f296941h;
            }
        } else {
            z16 = false;
        }
        if (z16 || d()) {
            return;
        }
        while (true) {
            int i16 = this.f296937d;
            if (i16 < 0) {
                return;
            }
            m[] mVarArr = this.f296944n.f296966f;
            this.f296937d = i16 - 1;
            m mVar = mVarArr[i16];
            this.f296939f = mVar;
            if (mVar.f296948e != 0) {
                this.f296940g = this.f296939f.f296951h;
                this.f296938e = r0.length() - 1;
                if (d()) {
                    return;
                }
            }
        }
    }

    public boolean b(h hVar) {
        z zVar = this.f296944n;
        try {
            Object key = hVar.getKey();
            zVar.getClass();
            Object value = hVar.getKey() == null ? null : hVar.getValue();
            if (value == null) {
                this.f296939f.f();
                return false;
            }
            this.f296942i = new y(zVar, key, value);
            this.f296939f.f();
            return true;
        } catch (Throwable th6) {
            this.f296939f.f();
            throw th6;
        }
    }

    public y c() {
        y yVar = this.f296942i;
        if (yVar == null) {
            throw new NoSuchElementException();
        }
        this.f296943m = yVar;
        a();
        return this.f296943m;
    }

    public boolean d() {
        while (true) {
            int i16 = this.f296938e;
            boolean z16 = false;
            if (i16 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f296940g;
            this.f296938e = i16 - 1;
            h hVar = (h) atomicReferenceArray.get(i16);
            this.f296941h = hVar;
            if (hVar != null) {
                if (b(hVar)) {
                    break;
                }
                h hVar2 = this.f296941h;
                if (hVar2 != null) {
                    while (true) {
                        h hVarB = hVar2.b();
                        this.f296941h = hVarB;
                        if (hVarB == null) {
                            break;
                        }
                        if (b(hVarB)) {
                            z16 = true;
                            break;
                        }
                        hVar2 = this.f296941h;
                    }
                }
                if (z16) {
                    break;
                }
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f296942i != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        y yVar = this.f296943m;
        if (!(yVar != null)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f296944n.remove(yVar.f296960d);
        this.f296943m = null;
    }
}
