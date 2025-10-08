package uj5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* loaded from: classes14.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Stack f373491d = new Stack();

    /* renamed from: e, reason: collision with root package name */
    public f0 f373492e;

    public m0(g gVar, k0 k0Var) {
        while (gVar instanceof o0) {
            o0 o0Var = (o0) gVar;
            this.f373491d.push(o0Var);
            gVar = o0Var.f373502f;
        }
        this.f373492e = (f0) gVar;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public f0 next() {
        f0 f0Var;
        f0 f0Var2 = this.f373492e;
        if (f0Var2 == null) {
            throw new NoSuchElementException();
        }
        while (true) {
            Stack stack = this.f373491d;
            if (stack.isEmpty()) {
                f0Var = null;
                break;
            }
            Object obj = ((o0) stack.pop()).f373503g;
            while (obj instanceof o0) {
                o0 o0Var = (o0) obj;
                stack.push(o0Var);
                obj = o0Var.f373502f;
            }
            f0Var = (f0) obj;
            if (!(f0Var.f373451e.length == 0)) {
                break;
            }
        }
        this.f373492e = f0Var;
        return f0Var2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373492e != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
