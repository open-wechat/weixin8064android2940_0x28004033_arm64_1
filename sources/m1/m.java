package m1;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class m extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f301923f;

    /* renamed from: g, reason: collision with root package name */
    public Object[] f301924g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f301925h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public m(Object[] root, int i16, int i17, int i18) {
        super(i16, i17);
        o.g(root, "root");
        this.f301923f = i18;
        Object[] objArr = new Object[i18];
        this.f301924g = objArr;
        ?? r56 = i16 == i17 ? 1 : 0;
        this.f301925h = r56;
        objArr[0] = root;
        c(i16 - r56, 1);
    }

    public final Object b() {
        int i16 = this.f301896d & 31;
        Object obj = this.f301924g[this.f301923f - 1];
        if (obj != null) {
            return ((Object[]) obj)[i16];
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
    }

    public final void c(int i16, int i17) {
        int i18 = (this.f301923f - i17) * 5;
        while (i17 < this.f301923f) {
            Object[] objArr = this.f301924g;
            Object obj = objArr[i17 - 1];
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArr[i17] = ((Object[]) obj)[(i16 >> i18) & 31];
            i18 -= 5;
            i17++;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        int i16;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = b();
        int i17 = this.f301896d + 1;
        this.f301896d = i17;
        if (i17 == this.f301897e) {
            this.f301925h = true;
            return objB;
        }
        int i18 = 0;
        while (true) {
            i16 = this.f301896d;
            if (((i16 >> i18) & 31) != 0) {
                break;
            }
            i18 += 5;
        }
        if (i18 > 0) {
            c(i16, ((this.f301923f - 1) - (i18 / 5)) + 1);
        }
        return objB;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        int i16;
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f301896d--;
        int i17 = 0;
        if (this.f301925h) {
            this.f301925h = false;
            return b();
        }
        while (true) {
            i16 = this.f301896d;
            if (((i16 >> i17) & 31) != 31) {
                break;
            }
            i17 += 5;
        }
        if (i17 > 0) {
            c(i16, ((this.f301923f - 1) - (i17 / 5)) + 1);
        }
        return b();
    }
}
