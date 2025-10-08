package n0;

import java.util.Iterator;

/* loaded from: classes11.dex */
public class e implements Iterator, g {

    /* renamed from: d, reason: collision with root package name */
    public d f307892d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f307893e = true;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f307894f;

    public e(h hVar) {
        this.f307894f = hVar;
    }

    @Override // n0.g
    public void a(d dVar) {
        d dVar2 = this.f307892d;
        if (dVar == dVar2) {
            d dVar3 = dVar2.f307891g;
            this.f307892d = dVar3;
            this.f307893e = dVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f307893e) {
            return this.f307894f.f307897d != null;
        }
        d dVar = this.f307892d;
        return (dVar == null || dVar.f307890f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f307893e) {
            this.f307893e = false;
            this.f307892d = this.f307894f.f307897d;
        } else {
            d dVar = this.f307892d;
            this.f307892d = dVar != null ? dVar.f307890f : null;
        }
        return this.f307892d;
    }
}
