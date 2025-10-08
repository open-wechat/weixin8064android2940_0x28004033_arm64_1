package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s1 implements Iterator {

    /* renamed from: d */
    public int f342433d = 0;

    public s1(t1 t1Var, r1 r1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342433d < 9;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342433d;
        this.f342433d = i16 + 1;
        switch (i16) {
            case 0:
                return com.tencent.mm.ui.conversation.h0.INSTANCE;
            case 1:
                return k13.s.INSTANCE;
            case 2:
                return tj1.e.INSTANCE;
            case 3:
                return zt.h.INSTANCE;
            case 4:
                return a54.z.INSTANCE;
            case 5:
                return om.j.INSTANCE;
            case 6:
                return sk3.s.INSTANCE;
            case 7:
                return t32.r0.INSTANCE;
            case 8:
                return iw2.a0.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 9");
        }
    }
}
