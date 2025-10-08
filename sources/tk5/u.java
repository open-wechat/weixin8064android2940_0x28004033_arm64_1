package tk5;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.m0;
import ph5.b1;
import ph5.z;

/* loaded from: classes14.dex */
public final class u extends AbstractSet {

    /* renamed from: f, reason: collision with root package name */
    public static final s f365346f = new s(null);

    /* renamed from: d, reason: collision with root package name */
    public Object f365347d;

    /* renamed from: e, reason: collision with root package name */
    public int f365348e;

    public u(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.AbstractCollection, java.util.Collection, java.util.LinkedHashSet] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object[] objArr;
        int i16 = this.f365348e;
        if (i16 == 0) {
            this.f365347d = obj;
        } else if (i16 == 1) {
            if (kotlin.jvm.internal.o.b(this.f365347d, obj)) {
                return false;
            }
            this.f365347d = new Object[]{this.f365347d, obj};
        } else if (i16 < 5) {
            Object obj2 = this.f365347d;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr2 = (Object[]) obj2;
            if (z.E(objArr2, obj)) {
                return false;
            }
            int i17 = this.f365348e;
            if (i17 == 4) {
                Object[] elements = Arrays.copyOf(objArr2, objArr2.length);
                kotlin.jvm.internal.o.g(elements, "elements");
                ?? linkedHashSet = new LinkedHashSet(b1.c(elements.length));
                z.p0(elements, linkedHashSet);
                linkedHashSet.add(obj);
                objArr = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, i17 + 1);
                kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                objArr = objArrCopyOf;
            }
            this.f365347d = objArr;
        } else {
            Object obj3 = this.f365347d;
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!m0.d(obj3).add(obj)) {
                return false;
            }
        }
        this.f365348e++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f365347d = null;
        this.f365348e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int i16 = this.f365348e;
        if (i16 == 0) {
            return false;
        }
        if (i16 == 1) {
            return kotlin.jvm.internal.o.b(this.f365347d, obj);
        }
        if (i16 < 5) {
            Object obj2 = this.f365347d;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return z.E((Object[]) obj2, obj);
        }
        Object obj3 = this.f365347d;
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i16 = this.f365348e;
        if (i16 == 0) {
            return Collections.emptySet().iterator();
        }
        if (i16 == 1) {
            return new t(this.f365347d);
        }
        if (i16 < 5) {
            Object obj = this.f365347d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new r((Object[]) obj);
        }
        Object obj2 = this.f365347d;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return m0.d(obj2).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f365348e;
    }
}
