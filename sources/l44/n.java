package l44;

import com.tencent.mm.plugin.teenmode.ui.c3;
import com.tencent.mm.plugin.teenmode.ui.o1;
import com.tencent.mm.plugin.teenmode.ui.r1;
import com.tencent.mm.plugin.teenmode.ui.u1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d */
    public int f295760d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f295760d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f295760d;
        this.f295760d = i16 + 1;
        if (i16 == 0) {
            return r1.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.teenmode.ui.d.INSTANCE;
        }
        if (i16 == 2) {
            return u1.INSTANCE;
        }
        if (i16 == 3) {
            return o1.INSTANCE;
        }
        if (i16 == 4) {
            return c3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
