package bo5;

import java.util.concurrent.atomic.AtomicReference;
import rn5.i;
import rn5.r;
import un5.j;

/* loaded from: classes14.dex */
public final class g extends AtomicReference implements i {

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f17269d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17270e;

    /* renamed from: f, reason: collision with root package name */
    public final tn5.b f17271f;

    /* renamed from: g, reason: collision with root package name */
    public final tn5.b f17272g;

    /* renamed from: h, reason: collision with root package name */
    public tn5.b f17273h;

    /* renamed from: i, reason: collision with root package name */
    public final j f17274i;

    public g() {
        super(e.f17261e);
        this.f17270e = true;
        tn5.c cVar = tn5.d.f366045a;
        this.f17271f = cVar;
        this.f17272g = cVar;
        this.f17273h = cVar;
        this.f17274i = j.f374470a;
    }

    public void a(f fVar) {
        e eVar;
        e eVar2;
        do {
            eVar = (e) get();
            if (eVar.f17262a) {
                return;
            }
            f[] fVarArr = eVar.f17263b;
            int length = fVarArr.length;
            eVar2 = e.f17261e;
            if (length != 1 || fVarArr[0] != fVar) {
                if (length == 0) {
                    eVar2 = eVar;
                    break;
                }
                int i16 = length - 1;
                f[] fVarArr2 = new f[i16];
                int i17 = 0;
                for (f fVar2 : fVarArr) {
                    if (fVar2 != fVar) {
                        if (i17 == i16) {
                            eVar2 = eVar;
                            break;
                        } else {
                            fVarArr2[i17] = fVar2;
                            i17++;
                        }
                    }
                }
                if (i17 != 0) {
                    if (i17 < i16) {
                        f[] fVarArr3 = new f[i17];
                        System.arraycopy(fVarArr2, 0, fVarArr3, 0, i17);
                        fVarArr2 = fVarArr3;
                    }
                    eVar2 = new e(eVar.f17262a, fVarArr2);
                }
            }
            if (eVar2 == eVar) {
                return;
            }
        } while (!compareAndSet(eVar, eVar2));
    }

    public f[] b(Object obj) {
        this.f17269d = obj;
        this.f17270e = false;
        return ((e) get()).f17262a ? e.f17259c : ((e) getAndSet(e.f17260d)).f17263b;
    }

    @Override // tn5.b
    public void call(Object obj) {
        boolean z16;
        r rVar = (r) obj;
        f fVar = new f(rVar);
        rVar.e(new co5.b(new d(this, fVar)));
        this.f17271f.getClass();
        if (rVar.f347602d.f394052e) {
            return;
        }
        while (true) {
            e eVar = (e) get();
            z16 = false;
            if (eVar.f17262a) {
                this.f17273h.call(fVar);
                break;
            }
            f[] fVarArr = eVar.f17263b;
            int length = fVarArr.length;
            f[] fVarArr2 = new f[length + 1];
            System.arraycopy(fVarArr, 0, fVarArr2, 0, length);
            fVarArr2[length] = fVar;
            if (compareAndSet(eVar, new e(eVar.f17262a, fVarArr2))) {
                this.f17272g.getClass();
                z16 = true;
                break;
            }
        }
        if (z16 && rVar.f347602d.f394052e) {
            a(fVar);
        }
    }
}
