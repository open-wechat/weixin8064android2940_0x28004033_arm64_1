package d90;

import com.tencent.mm.ui.chatting.cc;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class p0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f209171d = 0;

    public p0(q0 q0Var, o0 o0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f209171d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f209171d;
        this.f209171d = i16 + 1;
        if (i16 == 0) {
            return cc.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
