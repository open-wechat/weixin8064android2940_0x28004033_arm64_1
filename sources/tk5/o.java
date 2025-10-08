package tk5;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;

/* loaded from: classes14.dex */
public class o extends p {

    /* renamed from: e */
    public final int f365338e;

    /* renamed from: f */
    public final /* synthetic */ q f365339f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar) {
        super(null);
        this.f365339f = qVar;
        this.f365338e = ((AbstractList) qVar).modCount;
    }

    @Override // tk5.p
    public void a() {
        q qVar = this.f365339f;
        int i16 = ((AbstractList) qVar).modCount;
        int i17 = this.f365338e;
        if (i16 == i17) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) qVar).modCount + "; expected: " + i17);
    }

    @Override // java.util.Iterator
    public void remove() {
        a();
        this.f365339f.clear();
    }
}
