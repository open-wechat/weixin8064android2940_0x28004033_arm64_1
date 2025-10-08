package ca5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public class d implements Iterator {

    /* renamed from: d */
    public boolean f21477d = false;

    /* renamed from: e */
    public boolean f21478e = false;

    /* renamed from: f */
    public final /* synthetic */ f f21479f;

    public d(f fVar, c cVar) {
        this.f21479f = fVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f21477d) {
            return false;
        }
        if (!this.f21478e) {
            f fVar = this.f21479f;
            fVar.f21482f.step();
            if (fVar.f21482f.isDone()) {
                fVar.close();
                this.f21477d = true;
                return false;
            }
            this.f21478e = true;
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f21477d || !(this.f21478e || hasNext())) {
            throw new NoSuchElementException();
        }
        f fVar = this.f21479f;
        Object objA = fVar.f21483g.a(fVar.f21482f);
        this.f21478e = false;
        return objA;
    }
}
