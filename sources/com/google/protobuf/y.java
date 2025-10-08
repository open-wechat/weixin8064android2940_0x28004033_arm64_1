package com.google.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Locale;

/* loaded from: classes14.dex */
public abstract class y implements Iterable, Serializable {

    /* renamed from: e */
    public static final y f27328e = new w(w6.f27266c);

    /* renamed from: f */
    public static final u f27329f;

    /* renamed from: d */
    public int f27330d = 0;

    static {
        f27329f = i.a() ? new x(null) : new s(null);
    }

    public static int e(int i16, int i17, int i18) {
        int i19 = i17 - i16;
        if ((i16 | i17 | i19 | (i18 - i17)) >= 0) {
            return i19;
        }
        if (i16 < 0) {
            StringBuilder sb6 = new StringBuilder(32);
            sb6.append("Beginning index: ");
            sb6.append(i16);
            sb6.append(" < 0");
            throw new IndexOutOfBoundsException(sb6.toString());
        }
        if (i17 < i16) {
            StringBuilder sb7 = new StringBuilder(66);
            sb7.append("Beginning index larger than ending index: ");
            sb7.append(i16);
            sb7.append(", ");
            sb7.append(i17);
            throw new IndexOutOfBoundsException(sb7.toString());
        }
        StringBuilder sb8 = new StringBuilder(37);
        sb8.append("End index: ");
        sb8.append(i17);
        sb8.append(" >= ");
        sb8.append(i18);
        throw new IndexOutOfBoundsException(sb8.toString());
    }

    public static y g(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    public static y h(byte[] bArr, int i16, int i17) {
        e(i16, i16 + i17, bArr.length);
        return new w(f27329f.a(bArr, i16, i17));
    }

    public static y j(String str) {
        return new w(str.getBytes(w6.f27264a));
    }

    public abstract byte d(int i16);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iO = this.f27330d;
        if (iO == 0) {
            int size = size();
            iO = o(size, 0, size);
            if (iO == 0) {
                iO = 1;
            }
            this.f27330d = iO;
        }
        return iO;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract void k(byte[] bArr, int i16, int i17, int i18);

    public abstract byte l(int i16);

    public abstract boolean m();

    public abstract d0 n();

    public abstract int o(int i16, int i17, int i18);

    public abstract y p(int i16, int i17);

    public final byte[] q() {
        int size = size();
        if (size == 0) {
            return w6.f27266c;
        }
        byte[] bArr = new byte[size];
        k(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String r(Charset charset);

    public final String s() {
        return size() == 0 ? "" : r(w6.f27264a);
    }

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(size());
        objArr[2] = size() <= 50 ? ma.a(this) : String.valueOf(ma.a(p(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract void w(p pVar);
}
