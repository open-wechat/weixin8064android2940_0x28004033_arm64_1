package cl2;

import wq4.vx0;

/* loaded from: classes2.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final a[] f24689a;

    public i0(a[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        this.f24689a = array;
    }

    public final a a(int i16) {
        a aVar;
        a[] aVarArr = this.f24689a;
        int length = aVarArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArr[i17];
            if (aVar.f24661a == i16) {
                break;
            }
            i17++;
        }
        return aVar == null ? new a(10000, "default_v3", new vx0(), false, 8, null) : aVar;
    }
}
