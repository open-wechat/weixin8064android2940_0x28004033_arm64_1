package tt;

import com.tencent.mm.plugin.backup.roambackup.q1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f366910d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f366910d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f366910d;
        this.f366910d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
