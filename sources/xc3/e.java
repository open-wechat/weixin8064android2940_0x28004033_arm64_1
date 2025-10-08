package xc3;

import com.tencent.mm.plugin.normsg.x;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f422340d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f422340d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f422340d;
        this.f422340d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
