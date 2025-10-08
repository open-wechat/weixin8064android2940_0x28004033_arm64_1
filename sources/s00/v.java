package s00;

import com.tencent.mm.feature.finder.live.x4;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f351301d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351301d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351301d;
        this.f351301d = i16 + 1;
        if (i16 == 0) {
            return x4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
