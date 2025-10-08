package com.tencent.mapsdk.internal;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class hq {

    /* renamed from: a, reason: collision with root package name */
    private static final int f31271a = 4096;

    /* loaded from: classes7.dex */
    public interface a<T> {
        void a();
    }

    /* loaded from: classes7.dex */
    public static abstract class b<T> implements i<Boolean, T> {
        private Boolean c() {
            return Boolean.valueOf(a());
        }

        public abstract boolean a();

        @Override // com.tencent.mapsdk.internal.hq.i
        public final /* synthetic */ Boolean b() {
            return Boolean.valueOf(a());
        }
    }

    /* loaded from: classes7.dex */
    public interface c<I, O> {
        O a();

        boolean b(I i16);
    }

    public static abstract class e<I, O> extends g<I, O> {

        /* renamed from: a, reason: collision with root package name */
        O f31275a;

        public e() {
        }

        @Override // com.tencent.mapsdk.internal.hq.c
        public final O a() {
            return this.f31275a;
        }

        public abstract O a(O o16, I i16);

        @Override // com.tencent.mapsdk.internal.hq.g, com.tencent.mapsdk.internal.hq.c
        public final boolean b(I i16) {
            super.b(i16);
            this.f31275a = a(this.f31275a, i16);
            return true;
        }

        public e(O o16) {
            this.f31275a = o16;
        }
    }

    /* loaded from: classes7.dex */
    public interface f<T> {
        void a();
    }

    public static abstract class g<I, O> implements c<I, O> {

        /* renamed from: c, reason: collision with root package name */
        int f31276c;

        @Override // com.tencent.mapsdk.internal.hq.c
        public boolean b(I i16) {
            this.f31276c++;
            return true;
        }

        private int b() {
            return this.f31276c - 1;
        }
    }

    /* loaded from: classes7.dex */
    public interface i<R, C> {
        R b();
    }

    private static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static byte[] b(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (inputStream == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = inputStream.read(bArr, 0, 4096);
                if (i16 == -1) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    a((Closeable) byteArrayOutputStream);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i16);
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream2 = byteArrayOutputStream;
            a((Closeable) byteArrayOutputStream2);
            throw th;
        }
    }

    private static <I> void c(Iterable<I> iterable, d<I> dVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            dVar.b(it.next());
        }
    }

    private static <I> List<I> d(Iterable<I> iterable, d<I> dVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            dVar.b(it.next());
        }
        return dVar.f31274b;
    }

    private static <I> I e(Iterable<I> iterable, d<I> dVar) {
        for (I i16 : iterable) {
            if (dVar.b(i16)) {
                return i16;
            }
        }
        return null;
    }

    private static <I> List<I> f(Iterable<I> iterable, d<I> dVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            dVar.b(it.next());
        }
        return dVar.f31274b;
    }

    private static byte[] a(InputStream inputStream, int i16) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        if (inputStream == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[i16];
                do {
                    int i17 = inputStream.read(bArr, 0, i16);
                    if (i17 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i17);
                } while (byteArrayOutputStream.size() < i16);
                byteArrayOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                a((Closeable) byteArrayOutputStream);
                return byteArray;
            } catch (Throwable unused) {
                a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (Throwable unused2) {
            byteArrayOutputStream = null;
        }
    }

    public static abstract class d<I> extends g<I, List<I>> {

        /* renamed from: b, reason: collision with root package name */
        final List<I> f31274b = new ArrayList();

        @Override // com.tencent.mapsdk.internal.hq.c
        public final /* bridge */ /* synthetic */ Object a() {
            return this.f31274b;
        }

        public abstract boolean a(I i16);

        @Override // com.tencent.mapsdk.internal.hq.g, com.tencent.mapsdk.internal.hq.c
        public final boolean b(I i16) {
            super.b(i16);
            if (!a(i16)) {
                return false;
            }
            this.f31274b.add(i16);
            return true;
        }

        private List<I> b() {
            return this.f31274b;
        }
    }

    public static abstract class h<I, O> extends g<I, List<O>> {

        /* renamed from: a, reason: collision with root package name */
        final List<O> f31277a = new ArrayList();

        @Override // com.tencent.mapsdk.internal.hq.c
        public final /* bridge */ /* synthetic */ Object a() {
            return this.f31277a;
        }

        public abstract O a(I i16);

        @Override // com.tencent.mapsdk.internal.hq.g, com.tencent.mapsdk.internal.hq.c
        public final boolean b(I i16) {
            super.b(i16);
            O oA = a(i16);
            if (oA == null) {
                return true;
            }
            this.f31277a.add(oA);
            return true;
        }

        private List<O> b() {
            return this.f31277a;
        }
    }

    private static <I> int b(Iterable<I> iterable, d<I> dVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            if (dVar.b(it.next())) {
                return dVar.f31276c - 1;
            }
        }
        return -1;
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        if (inputStream == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStream.read(bArr, 0, 4096);
                    if (i16 != -1) {
                        byteArrayOutputStream.write(bArr, 0, i16);
                    } else {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        a((Closeable) byteArrayOutputStream);
                        return byteArray;
                    }
                }
            } catch (Throwable unused) {
                a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (Throwable unused2) {
            byteArrayOutputStream = null;
        }
    }

    private static <I> int b(Iterable<I> iterable, final I i16) {
        d<I> dVar = new d<I>() { // from class: com.tencent.mapsdk.internal.hq.4
            @Override // com.tencent.mapsdk.internal.hq.d
            public final boolean a(I i17) {
                return i16 == i17;
            }
        };
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            if (dVar.b(it.next())) {
                return dVar.f31276c - 1;
            }
        }
        return -1;
    }

    private static byte[] a(Object obj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        if (obj == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable unused) {
                objectOutputStream = null;
            }
            try {
                objectOutputStream.writeObject(obj);
                byteArrayOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                a((Closeable) objectOutputStream);
                a((Closeable) byteArrayOutputStream);
                return byteArray;
            } catch (Throwable unused2) {
                a((Closeable) objectOutputStream);
                a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (Throwable unused3) {
            byteArrayOutputStream = null;
            objectOutputStream = null;
        }
    }

    private static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream != null && outputStream != null) {
            try {
                byte[] bArr = new byte[4096];
                long j16 = 0;
                while (true) {
                    int i16 = inputStream.read(bArr);
                    if (i16 <= 0) {
                        return j16;
                    }
                    outputStream.write(bArr, 0, i16);
                    j16 += i16;
                }
            } catch (IOException unused) {
            }
        }
        return -1L;
    }

    private static long a(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null && outputStream != null) {
            try {
                outputStream.write(bArr, 0, bArr.length);
                return bArr.length;
            } catch (IOException unused) {
            }
        }
        return -1L;
    }

    private static <I> List<I> a(I[] iArr) {
        ArrayList arrayList = new ArrayList();
        if (iArr.getClass().isArray()) {
            for (int i16 = 0; i16 < Array.getLength(iArr); i16++) {
                arrayList.add(Array.get(iArr, i16));
            }
        }
        return arrayList;
    }

    private static <T> T[] a(T[] tArr, int i16, T t16) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (i16 <= 0) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + 1));
            Array.set(tArr2, 0, t16);
            System.arraycopy(tArr, 0, tArr2, 1, tArr.length);
            return tArr2;
        }
        if (i16 >= tArr.length) {
            T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + 1));
            System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
            Array.set(tArr3, Math.min(i16, tArr.length), t16);
            return tArr3;
        }
        T[] tArr4 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + 1));
        System.arraycopy(tArr, 0, tArr4, 0, i16);
        Array.set(tArr4, i16, t16);
        System.arraycopy(tArr, i16, tArr4, i16 + 1, tArr.length - i16);
        return tArr4;
    }

    private static Object a(Object obj, Object obj2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object obj3;
        if (obj == null || obj2 == null) {
            return obj != null ? obj : obj2;
        }
        if (!obj.getClass().isArray() || !obj2.getClass().isArray()) {
            return obj.getClass().isArray() ? obj : obj2;
        }
        if (obj.getClass() != obj2.getClass() || obj.equals(obj2)) {
            return obj;
        }
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2);
        if (length > 0) {
            obj3 = Array.get(obj, 0);
        } else {
            obj3 = length2 > 0 ? Array.get(obj2, 0) : null;
        }
        if (obj3 == null) {
            return obj;
        }
        Object objNewInstance = Array.newInstance(obj3.getClass(), length + length2);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        System.arraycopy(obj2, 0, objNewInstance, length, length2);
        return objNewInstance;
    }

    public static <T extends Comparable<T>> List<T>[] a(List<T> list, List<T> list2) {
        int i16;
        T t16;
        int i17;
        T t17;
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        Collections.sort(list, new Comparator<T>() { // from class: com.tencent.mapsdk.internal.hq.1
            /* JADX WARN: Incorrect types in method signature: (TT;TT;)I */
            private static int a(Comparable comparable, Comparable comparable2) {
                return comparable.compareTo(comparable2);
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return ((Comparable) obj).compareTo((Comparable) obj2);
            }
        });
        Collections.sort(list2, new Comparator<T>() { // from class: com.tencent.mapsdk.internal.hq.2
            /* JADX WARN: Incorrect types in method signature: (TT;TT;)I */
            private static int a(Comparable comparable, Comparable comparable2) {
                return comparable.compareTo(comparable2);
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return ((Comparable) obj).compareTo((Comparable) obj2);
            }
        });
        int size = list.size();
        int size2 = list2.size();
        int i18 = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList[] arrayListArr = {new ArrayList(), new ArrayList(), new ArrayList(), arrayList};
        ArrayList arrayList2 = arrayListArr[0];
        ArrayList arrayList3 = arrayListArr[1];
        ArrayList arrayList4 = arrayListArr[2];
        int i19 = 0;
        while (true) {
            if (i18 >= size && i19 >= size2) {
                return arrayListArr;
            }
            if (i18 == size) {
                i16 = i19 + 1;
                t16 = list2.get(i19);
                arrayList4.add(t16);
            } else {
                if (i19 == size2) {
                    i17 = i18 + 1;
                    t17 = list.get(i18);
                    arrayList2.add(t17);
                } else if (list.get(i18).compareTo(list2.get(i19)) < 0) {
                    i17 = i18 + 1;
                    t17 = list.get(i18);
                    arrayList2.add(t17);
                } else if (list.get(i18).compareTo(list2.get(i19)) == 0) {
                    i16 = i19 + 1;
                    t16 = list2.get(i19);
                    arrayList3.add(t16);
                    i18++;
                } else {
                    i16 = i19 + 1;
                    t16 = list2.get(i19);
                    arrayList4.add(t16);
                }
                int i26 = i19;
                t16 = t17;
                i18 = i17;
                i16 = i26;
            }
            arrayList.add(t16);
            i19 = i16;
        }
    }

    private static Integer[] a(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            numArr[i16] = Integer.valueOf(iArr[i16]);
        }
        return numArr;
    }

    private static int[] a(Integer[] numArr) {
        int[] iArr = new int[numArr.length];
        for (int i16 = 0; i16 < numArr.length; i16++) {
            iArr[i16] = numArr[i16].intValue();
        }
        return iArr;
    }

    private static <I> boolean a(Iterable<I> iterable, d<I> dVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            if (dVar.b(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static <I> boolean a(Iterable<I> iterable, final I i16) {
        d<I> dVar = new d<I>() { // from class: com.tencent.mapsdk.internal.hq.3
            @Override // com.tencent.mapsdk.internal.hq.d
            public final boolean a(I i17) {
                return Objects.equals(i16, i17);
            }
        };
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            if (dVar.b(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <I, O> List<O> a(Iterable<I> iterable, h<I, O> hVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            hVar.b(it.next());
        }
        return hVar.f31277a;
    }

    public static <I, O> O a(Iterable<I> iterable, e<I, O> eVar) {
        Iterator<I> it = iterable.iterator();
        while (it.hasNext()) {
            eVar.b(it.next());
        }
        return eVar.f31275a;
    }
}
