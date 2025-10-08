package n1;

/* loaded from: classes12.dex */
public abstract class y {
    public static final Object[] a(Object[] objArr, int i16, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ph5.v.o(objArr, objArr2, 0, 0, i16, 6, null);
        ph5.v.k(objArr, objArr2, i16 + 2, i16, objArr.length);
        objArr2[i16] = obj;
        objArr2[i16 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] b(Object[] objArr, int i16) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ph5.v.o(objArr, objArr2, 0, 0, i16, 6, null);
        ph5.v.k(objArr, objArr2, i16, i16 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] c(Object[] objArr, int i16) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ph5.v.o(objArr, objArr2, 0, 0, i16, 6, null);
        ph5.v.k(objArr, objArr2, i16, i16 + 1, objArr.length);
        return objArr2;
    }
}
