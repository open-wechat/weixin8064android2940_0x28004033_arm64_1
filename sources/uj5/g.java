package uj5;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes14.dex */
public abstract class g implements Iterable {

    /* renamed from: d */
    public static final g f373453d = new f0(new byte[0]);

    public static g d(Iterator it, int i16) {
        if (i16 == 1) {
            return (g) it.next();
        }
        int i17 = i16 >>> 1;
        return d(it, i17).e(d(it, i16 - i17));
    }

    public static f m() {
        return new f(128);
    }

    public g e(g gVar) {
        g o0Var;
        int size = size();
        int size2 = gVar.size();
        if (size + size2 >= 2147483647L) {
            StringBuilder sb6 = new StringBuilder(53);
            sb6.append("ByteString would be too long: ");
            sb6.append(size);
            sb6.append("+");
            sb6.append(size2);
            throw new IllegalArgumentException(sb6.toString());
        }
        int[] iArr = o0.f373500n;
        o0 o0Var2 = this instanceof o0 ? (o0) this : null;
        if (gVar.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return gVar;
        }
        int size3 = size() + gVar.size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = gVar.size();
            byte[] bArr = new byte[size4 + size5];
            g(bArr, 0, 0, size4);
            gVar.g(bArr, 0, size4, size5);
            return new f0(bArr);
        }
        if (o0Var2 != null) {
            g gVar2 = o0Var2.f373503g;
            if (gVar2.size() + gVar.size() < 128) {
                int size6 = gVar2.size();
                int size7 = gVar.size();
                byte[] bArr2 = new byte[size6 + size7];
                gVar2.g(bArr2, 0, 0, size6);
                gVar.g(bArr2, 0, size6, size7);
                return new o0(o0Var2.f373502f, new f0(bArr2));
            }
        }
        if (o0Var2 != null) {
            g gVar3 = o0Var2.f373502f;
            int iJ = gVar3.j();
            g gVar4 = o0Var2.f373503g;
            if (iJ > gVar4.j()) {
                if (o0Var2.f373505i > gVar.j()) {
                    return new o0(gVar3, new o0(gVar4, gVar));
                }
            }
        }
        if (size3 >= o0.f373500n[Math.max(j(), gVar.j()) + 1]) {
            o0Var = new o0(this, gVar);
        } else {
            l0 l0Var = new l0(null);
            l0Var.a(this);
            l0Var.a(gVar);
            Stack stack = l0Var.f373490a;
            o0Var = (g) stack.pop();
            while (!stack.isEmpty()) {
                o0Var = new o0((g) stack.pop(), o0Var);
            }
        }
        return o0Var;
    }

    public void g(byte[] bArr, int i16, int i17, int i18) {
        if (i16 < 0) {
            StringBuilder sb6 = new StringBuilder(30);
            sb6.append("Source offset < 0: ");
            sb6.append(i16);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
        if (i17 < 0) {
            StringBuilder sb7 = new StringBuilder(30);
            sb7.append("Target offset < 0: ");
            sb7.append(i17);
            throw new IndexOutOfBoundsException(sb7.toString());
        }
        if (i18 < 0) {
            StringBuilder sb8 = new StringBuilder(23);
            sb8.append("Length < 0: ");
            sb8.append(i18);
            throw new IndexOutOfBoundsException(sb8.toString());
        }
        int i19 = i16 + i18;
        if (i19 > size()) {
            StringBuilder sb9 = new StringBuilder(34);
            sb9.append("Source end offset < 0: ");
            sb9.append(i19);
            throw new IndexOutOfBoundsException(sb9.toString());
        }
        int i26 = i17 + i18;
        if (i26 <= bArr.length) {
            if (i18 > 0) {
                h(bArr, i16, i17, i18);
            }
        } else {
            StringBuilder sb10 = new StringBuilder(34);
            sb10.append("Target end offset < 0: ");
            sb10.append(i26);
            throw new IndexOutOfBoundsException(sb10.toString());
        }
    }

    public abstract void h(byte[] bArr, int i16, int i17, int i18);

    public abstract int j();

    public abstract boolean k();

    public abstract boolean l();

    public abstract int n(int i16, int i17, int i18);

    public abstract int o(int i16, int i17, int i18);

    public abstract int p();

    public abstract String q(String str);

    public abstract void r(OutputStream outputStream, int i16, int i17);

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
