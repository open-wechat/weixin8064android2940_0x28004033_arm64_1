package k1;

import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f285523a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f285524b;

    /* renamed from: c, reason: collision with root package name */
    public int f285525c;

    public b(int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 16 : i16;
        this.f285523a = new Object[i16];
        this.f285524b = new Object[i16];
    }

    public final int a(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        int i16 = this.f285525c - 1;
        int i17 = 0;
        while (i17 <= i16) {
            int i18 = (i17 + i16) >>> 1;
            Object obj2 = this.f285523a[i18];
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i17 = i18 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj2) {
                        return i18;
                    }
                    for (int i19 = i18 - 1; -1 < i19; i19--) {
                        Object obj3 = this.f285523a[i19];
                        if (obj3 == obj) {
                            return i19;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i26 = i18 + 1;
                    int i27 = this.f285525c;
                    while (true) {
                        if (i26 >= i27) {
                            i26 = this.f285525c;
                            break;
                        }
                        Object obj4 = this.f285523a[i26];
                        if (obj4 == obj) {
                            return i26;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                        i26++;
                    }
                    return -(i26 + 1);
                }
                i16 = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public final void b(Object key, Object obj) {
        o.g(key, "key");
        int iA = a(key);
        if (iA >= 0) {
            this.f285524b[iA] = obj;
            return;
        }
        int i16 = -(iA + 1);
        int i17 = this.f285525c;
        Object[] objArr = this.f285523a;
        boolean z16 = i17 == objArr.length;
        Object[] objArr2 = z16 ? new Object[i17 * 2] : objArr;
        int i18 = i16 + 1;
        v.k(objArr, objArr2, i18, i16, i17);
        if (z16) {
            v.o(this.f285523a, objArr2, 0, 0, i16, 6, null);
        }
        objArr2[i16] = key;
        this.f285523a = objArr2;
        Object[] objArr3 = z16 ? new Object[this.f285525c * 2] : this.f285524b;
        v.k(this.f285524b, objArr3, i18, i16, this.f285525c);
        if (z16) {
            v.o(this.f285524b, objArr3, 0, 0, i16, 6, null);
        }
        objArr3[i16] = obj;
        this.f285524b = objArr3;
        this.f285525c++;
    }
}
