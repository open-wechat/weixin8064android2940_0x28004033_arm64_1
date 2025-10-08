package xl1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public class f implements Iterator {

    /* renamed from: d */
    public Boolean f424665d = null;

    /* renamed from: e */
    public final /* synthetic */ g f424666e;

    public f(g gVar, e eVar) {
        this.f424666e = gVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f424665d == null) {
            g gVar = this.f424666e;
            boolean zMoveToNext = gVar.f424667d.moveToNext();
            if (!zMoveToNext) {
                gVar.f424667d.close();
            }
            this.f424665d = Boolean.valueOf(zMoveToNext);
        }
        return this.f424665d.booleanValue();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        g gVar = this.f424666e;
        Object objJ = gVar.j(gVar.f424667d);
        this.f424665d = null;
        return objJ;
    }
}
