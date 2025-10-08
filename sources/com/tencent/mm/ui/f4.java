package com.tencent.mm.ui;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f4 implements Iterator {

    /* renamed from: d */
    public int f195458d = 0;

    public f4(g4 g4Var, e4 e4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f195458d < 7;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f195458d;
        this.f195458d = i16 + 1;
        switch (i16) {
            case 0:
                return fn.i.INSTANCE;
            case 1:
                return ya0.x.INSTANCE;
            case 2:
                return com.tencent.mm.plugin.base.stub.t.INSTANCE;
            case 3:
                return y53.k.INSTANCE;
            case 4:
                return k42.s.INSTANCE;
            case 5:
                return f82.o0.INSTANCE;
            case 6:
                return k42.p0.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 7");
        }
    }
}
