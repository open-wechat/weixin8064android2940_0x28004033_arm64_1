package n1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public abstract class e implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final v[] f308071d;

    /* renamed from: e, reason: collision with root package name */
    public int f308072e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f308073f;

    public e(u node, v[] path) {
        kotlin.jvm.internal.o.g(node, "node");
        kotlin.jvm.internal.o.g(path, "path");
        this.f308071d = path;
        this.f308073f = true;
        v vVar = path[0];
        Object[] buffer = node.f308097d;
        int iBitCount = Integer.bitCount(node.f308094a) * 2;
        vVar.getClass();
        kotlin.jvm.internal.o.g(buffer, "buffer");
        vVar.f308098d = buffer;
        vVar.f308099e = iBitCount;
        vVar.f308100f = 0;
        this.f308072e = 0;
        b();
    }

    public final void b() {
        int i16 = this.f308072e;
        v[] vVarArr = this.f308071d;
        v vVar = vVarArr[i16];
        if (vVar.f308100f < vVar.f308099e) {
            return;
        }
        while (-1 < i16) {
            int iC = c(i16);
            if (iC == -1) {
                v vVar2 = vVarArr[i16];
                int i17 = vVar2.f308100f;
                Object[] objArr = vVar2.f308098d;
                if (i17 < objArr.length) {
                    int length = objArr.length;
                    vVar2.f308100f = i17 + 1;
                    iC = c(i16);
                }
            }
            if (iC != -1) {
                this.f308072e = iC;
                return;
            }
            if (i16 > 0) {
                v vVar3 = vVarArr[i16 - 1];
                int i18 = vVar3.f308100f;
                int length2 = vVar3.f308098d.length;
                vVar3.f308100f = i18 + 1;
            }
            v vVar4 = vVarArr[i16];
            Object[] buffer = u.f308093e.f308097d;
            vVar4.getClass();
            kotlin.jvm.internal.o.g(buffer, "buffer");
            vVar4.f308098d = buffer;
            vVar4.f308099e = 0;
            vVar4.f308100f = 0;
            i16--;
        }
        this.f308073f = false;
    }

    public final int c(int i16) {
        v[] vVarArr = this.f308071d;
        v vVar = vVarArr[i16];
        int i17 = vVar.f308100f;
        if (i17 < vVar.f308099e) {
            return i16;
        }
        Object[] objArr = vVar.f308098d;
        if (!(i17 < objArr.length)) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i17];
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        }
        u uVar = (u) obj;
        if (i16 == 6) {
            v vVar2 = vVarArr[i16 + 1];
            Object[] objArr2 = uVar.f308097d;
            int length2 = objArr2.length;
            vVar2.getClass();
            vVar2.f308098d = objArr2;
            vVar2.f308099e = length2;
            vVar2.f308100f = 0;
        } else {
            v vVar3 = vVarArr[i16 + 1];
            Object[] buffer = uVar.f308097d;
            int iBitCount = Integer.bitCount(uVar.f308094a) * 2;
            vVar3.getClass();
            kotlin.jvm.internal.o.g(buffer, "buffer");
            vVar3.f308098d = buffer;
            vVar3.f308099e = iBitCount;
            vVar3.f308100f = 0;
        }
        return c(i16 + 1);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f308073f;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f308073f) {
            throw new NoSuchElementException();
        }
        Object next = this.f308071d[this.f308072e].next();
        b();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
