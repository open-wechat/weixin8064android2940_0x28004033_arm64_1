package j23;

import com.tencent.mm.plugin.magicbrush.j6;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f276205d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f276205d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f276205d;
        this.f276205d = i16 + 1;
        if (i16 == 0) {
            return j6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
