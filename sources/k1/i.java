package k1;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.v;

/* loaded from: classes12.dex */
public final class i implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f285540d;

    /* renamed from: e, reason: collision with root package name */
    public List f285541e;

    /* renamed from: f, reason: collision with root package name */
    public int f285542f;

    public i(Object[] content, int i16) {
        o.g(content, "content");
        this.f285540d = content;
        this.f285542f = i16;
    }

    public final void a(int i16, Object obj) {
        g(this.f285542f + 1);
        Object[] objArr = this.f285540d;
        int i17 = this.f285542f;
        if (i16 != i17) {
            v.k(objArr, objArr, i16 + 1, i16, i17);
        }
        objArr[i16] = obj;
        this.f285542f++;
    }

    public final boolean b(Object obj) {
        g(this.f285542f + 1);
        Object[] objArr = this.f285540d;
        int i16 = this.f285542f;
        objArr[i16] = obj;
        this.f285542f = i16 + 1;
        return true;
    }

    public final boolean c(int i16, Collection elements) {
        o.g(elements, "elements");
        int i17 = 0;
        if (elements.isEmpty()) {
            return false;
        }
        g(this.f285542f + elements.size());
        Object[] objArr = this.f285540d;
        if (i16 != this.f285542f) {
            v.k(objArr, objArr, elements.size() + i16, i16, this.f285542f);
        }
        for (Object obj : elements) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            objArr[i17 + i16] = obj;
            i17 = i18;
        }
        this.f285542f += elements.size();
        return true;
    }

    public final boolean d(int i16, i elements) {
        o.g(elements, "elements");
        if (elements.i()) {
            return false;
        }
        g(this.f285542f + elements.f285542f);
        Object[] objArr = this.f285540d;
        int i17 = this.f285542f;
        if (i16 != i17) {
            v.k(objArr, objArr, elements.f285542f + i16, i16, i17);
        }
        v.k(elements.f285540d, objArr, i16, 0, elements.f285542f);
        this.f285542f += elements.f285542f;
        return true;
    }

    public final void e() {
        Object[] objArr = this.f285540d;
        int i16 = this.f285542f;
        while (true) {
            i16--;
            if (-1 >= i16) {
                this.f285542f = 0;
                return;
            }
            objArr[i16] = null;
        }
    }

    public final boolean f(Object obj) {
        int i16 = this.f285542f - 1;
        if (i16 >= 0) {
            for (int i17 = 0; !o.b(this.f285540d[i17], obj); i17++) {
                if (i17 != i16) {
                }
            }
            return true;
        }
        return false;
    }

    public final void g(int i16) {
        Object[] objArr = this.f285540d;
        if (objArr.length < i16) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i16, objArr.length * 2));
            o.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f285540d = objArrCopyOf;
        }
    }

    public final int h(Object obj) {
        int i16 = this.f285542f;
        if (i16 <= 0) {
            return -1;
        }
        Object[] objArr = this.f285540d;
        int i17 = 0;
        while (!o.b(obj, objArr[i17])) {
            i17++;
            if (i17 >= i16) {
                return -1;
            }
        }
        return i17;
    }

    public final boolean i() {
        return this.f285542f == 0;
    }

    public final boolean j() {
        return this.f285542f != 0;
    }

    public final boolean k(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return false;
        }
        m(iH);
        return true;
    }

    public final boolean l(i elements) {
        o.g(elements, "elements");
        int i16 = this.f285542f;
        int i17 = elements.f285542f - 1;
        if (i17 >= 0) {
            int i18 = 0;
            while (true) {
                k(elements.f285540d[i18]);
                if (i18 == i17) {
                    break;
                }
                i18++;
            }
        }
        return i16 != this.f285542f;
    }

    public final Object m(int i16) {
        Object[] objArr = this.f285540d;
        Object obj = objArr[i16];
        int i17 = this.f285542f;
        if (i16 != i17 - 1) {
            v.k(objArr, objArr, i16, i16 + 1, i17);
        }
        int i18 = this.f285542f - 1;
        this.f285542f = i18;
        objArr[i18] = null;
        return obj;
    }
}
