package uj5;

import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public class e0 implements e {

    /* renamed from: d */
    public int f373442d = 0;

    /* renamed from: e */
    public final int f373443e;

    /* renamed from: f */
    public final /* synthetic */ f0 f373444f;

    public e0(f0 f0Var, d0 d0Var) {
        this.f373444f = f0Var;
        this.f373443e = f0Var.size();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373442d < this.f373443e;
    }

    @Override // java.util.Iterator
    public Object next() {
        return Byte.valueOf(nextByte());
    }

    @Override // uj5.e
    public byte nextByte() {
        try {
            byte[] bArr = this.f373444f.f373451e;
            int i16 = this.f373442d;
            this.f373442d = i16 + 1;
            return bArr[i16];
        } catch (ArrayIndexOutOfBoundsException e16) {
            throw new NoSuchElementException(e16.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
