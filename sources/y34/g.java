package y34;

import com.tencent.mm.plugin.finder.live.view.p8;
import da3.x1;
import java.util.Iterator;
import mw.n;
import zb0.l2;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d */
    public int f429407d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f429407d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f429407d;
        this.f429407d = i16 + 1;
        if (i16 == 0) {
            return x1.INSTANCE;
        }
        if (i16 == 1) {
            return l2.INSTANCE;
        }
        if (i16 == 2) {
            return com.tencent.mm.plugin.wenote.multitask.k.INSTANCE;
        }
        if (i16 == 3) {
            return p8.INSTANCE;
        }
        if (i16 == 4) {
            return n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
