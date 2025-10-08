package n1;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m0;

/* loaded from: classes12.dex */
public class g extends e {

    /* renamed from: g */
    public final f f308080g;

    /* renamed from: h */
    public Object f308081h;

    /* renamed from: i */
    public boolean f308082i;

    /* renamed from: m */
    public int f308083m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f builder, v[] path) {
        super(builder.f308076f, path);
        kotlin.jvm.internal.o.g(builder, "builder");
        kotlin.jvm.internal.o.g(path, "path");
        this.f308080g = builder;
        this.f308083m = builder.f308078h;
    }

    public final void d(int i16, u uVar, Object obj, int i17) {
        int i18 = i17 * 5;
        v[] vVarArr = this.f308071d;
        if (i18 <= 30) {
            int i19 = 1 << ((i16 >> i18) & 31);
            if (uVar.h(i19)) {
                int iF = uVar.f(i19);
                v vVar = vVarArr[i17];
                Object[] buffer = uVar.f308097d;
                int iBitCount = Integer.bitCount(uVar.f308094a) * 2;
                vVar.getClass();
                kotlin.jvm.internal.o.g(buffer, "buffer");
                vVar.f308098d = buffer;
                vVar.f308099e = iBitCount;
                vVar.f308100f = iF;
                this.f308072e = i17;
                return;
            }
            int iT = uVar.t(i19);
            u uVarS = uVar.s(iT);
            v vVar2 = vVarArr[i17];
            Object[] buffer2 = uVar.f308097d;
            int iBitCount2 = Integer.bitCount(uVar.f308094a) * 2;
            vVar2.getClass();
            kotlin.jvm.internal.o.g(buffer2, "buffer");
            vVar2.f308098d = buffer2;
            vVar2.f308099e = iBitCount2;
            vVar2.f308100f = iT;
            d(i16, uVarS, obj, i17 + 1);
            return;
        }
        v vVar3 = vVarArr[i17];
        Object[] objArr = uVar.f308097d;
        int length = objArr.length;
        vVar3.getClass();
        vVar3.f308098d = objArr;
        vVar3.f308099e = length;
        vVar3.f308100f = 0;
        while (true) {
            v vVar4 = vVarArr[i17];
            if (kotlin.jvm.internal.o.b(vVar4.f308098d[vVar4.f308100f], obj)) {
                this.f308072e = i17;
                return;
            } else {
                vVarArr[i17].f308100f += 2;
            }
        }
    }

    @Override // n1.e, java.util.Iterator
    public Object next() {
        if (this.f308080g.f308078h != this.f308083m) {
            throw new ConcurrentModificationException();
        }
        if (!this.f308073f) {
            throw new NoSuchElementException();
        }
        v vVar = this.f308071d[this.f308072e];
        this.f308081h = vVar.f308098d[vVar.f308100f];
        this.f308082i = true;
        return super.next();
    }

    @Override // n1.e, java.util.Iterator
    public void remove() {
        if (!this.f308082i) {
            throw new IllegalStateException();
        }
        boolean z16 = this.f308073f;
        f fVar = this.f308080g;
        if (!z16) {
            m0.c(fVar).remove(this.f308081h);
        } else {
            if (!z16) {
                throw new NoSuchElementException();
            }
            v vVar = this.f308071d[this.f308072e];
            Object obj = vVar.f308098d[vVar.f308100f];
            m0.c(fVar).remove(this.f308081h);
            d(obj != null ? obj.hashCode() : 0, fVar.f308076f, obj, 0);
        }
        this.f308081h = null;
        this.f308082i = false;
        this.f308083m = fVar.f308078h;
    }
}
