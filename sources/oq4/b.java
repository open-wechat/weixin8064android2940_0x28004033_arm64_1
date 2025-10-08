package oq4;

import av2.j0;
import com.tencent.mm.plugin.base.stub.t;
import com.tencent.mm.plugin.biz.y;
import com.tencent.mm.plugin.game.luggage.b0;
import f82.o0;
import fq3.h0;
import java.util.Iterator;
import tp3.v;
import ya0.x;
import zb0.e2;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f321454d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f321454d < 11;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f321454d;
        this.f321454d = i16 + 1;
        switch (i16) {
            case 0:
                return tb3.l.INSTANCE;
            case 1:
                return b0.INSTANCE;
            case 2:
                return x.INSTANCE;
            case 3:
                return t.INSTANCE;
            case 4:
                return j0.INSTANCE;
            case 5:
                return v.INSTANCE;
            case 6:
                return y.INSTANCE;
            case 7:
                return o0.INSTANCE;
            case 8:
                return e2.INSTANCE;
            case 9:
                return h0.INSTANCE;
            case 10:
                return nr4.f.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 11");
        }
    }
}
