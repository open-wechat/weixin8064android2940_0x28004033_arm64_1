package uj5;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public class f0 extends g {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f373451e;

    /* renamed from: f, reason: collision with root package name */
    public int f373452f = 0;

    public f0(byte[] bArr) {
        this.f373451e = bArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g) || size() != ((g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof f0) {
            return s((f0) obj, 0, size());
        }
        if (obj instanceof o0) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 49);
        sb6.append("Has a new type of ByteString been created? Found ");
        sb6.append(strValueOf);
        throw new IllegalArgumentException(sb6.toString());
    }

    @Override // uj5.g
    public void h(byte[] bArr, int i16, int i17, int i18) {
        System.arraycopy(this.f373451e, i16, bArr, i17, i18);
    }

    public int hashCode() {
        int iN = this.f373452f;
        if (iN == 0) {
            int size = size();
            iN = n(size, 0, size);
            if (iN == 0) {
                iN = 1;
            }
            this.f373452f = iN;
        }
        return iN;
    }

    @Override // uj5.g
    public int j() {
        return 0;
    }

    @Override // uj5.g
    public boolean k() {
        return true;
    }

    @Override // uj5.g
    public boolean l() {
        byte[] bArr = this.f373451e;
        return b1.b(bArr, 0, bArr.length + 0) == 0;
    }

    @Override // uj5.g
    public int n(int i16, int i17, int i18) {
        int iW = w() + i17;
        for (int i19 = iW; i19 < iW + i18; i19++) {
            i16 = (i16 * 31) + this.f373451e[i19];
        }
        return i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r1[r11] > (-65)) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
    
        if (r1[r11] <= (-65)) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0095, code lost:
    
        if (r1[r11] <= (-65)) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0098, code lost:
    
        r11 = r10;
     */
    @Override // uj5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int o(int r10, int r11, int r12) {
        /*
            r9 = this;
            r0 = 0
            int r11 = r11 + r0
            int r12 = r12 + r11
            byte[] r1 = r9.f373451e
            if (r10 == 0) goto L9c
            if (r11 < r12) goto Lb
            goto La0
        Lb:
            byte r2 = (byte) r10
            r3 = -65
            r4 = -1
            r5 = -32
            if (r2 >= r5) goto L1f
            r10 = -62
            if (r2 < r10) goto L9a
            int r10 = r11 + 1
            r11 = r1[r11]
            if (r11 <= r3) goto L98
            goto L9a
        L1f:
            r6 = -16
            r7 = -12
            if (r2 >= r6) goto L54
            int r10 = r10 >> 8
            int r10 = ~r10
            byte r10 = (byte) r10
            if (r10 != 0) goto L3f
            int r10 = r11 + 1
            r11 = r1[r11]
            if (r10 < r12) goto L3c
            if (r2 > r7) goto L9a
            if (r11 <= r3) goto L37
            goto L9a
        L37:
            int r10 = r11 << 8
        L39:
            r10 = r10 ^ r2
            goto La0
        L3c:
            r8 = r11
            r11 = r10
            r10 = r8
        L3f:
            if (r10 > r3) goto L9a
            r0 = -96
            if (r2 != r5) goto L47
            if (r10 < r0) goto L9a
        L47:
            r5 = -19
            if (r2 != r5) goto L4d
            if (r10 >= r0) goto L9a
        L4d:
            int r10 = r11 + 1
            r11 = r1[r11]
            if (r11 <= r3) goto L98
            goto L9a
        L54:
            int r5 = r10 >> 8
            int r5 = ~r5
            byte r5 = (byte) r5
            if (r5 != 0) goto L6a
            int r10 = r11 + 1
            r5 = r1[r11]
            if (r10 < r12) goto L68
            if (r2 > r7) goto L9a
            if (r5 <= r3) goto L65
            goto L9a
        L65:
            int r10 = r5 << 8
            goto L39
        L68:
            r11 = r10
            goto L6d
        L6a:
            int r10 = r10 >> 16
            byte r0 = (byte) r10
        L6d:
            if (r0 != 0) goto L84
            int r10 = r11 + 1
            r0 = r1[r11]
            if (r10 < r12) goto L83
            if (r2 > r7) goto L9a
            if (r5 > r3) goto L9a
            if (r0 <= r3) goto L7c
            goto L9a
        L7c:
            int r10 = r5 << 8
            r10 = r10 ^ r2
            int r11 = r0 << 16
            r10 = r10 ^ r11
            goto La0
        L83:
            r11 = r10
        L84:
            if (r5 > r3) goto L9a
            int r10 = r2 << 28
            int r5 = r5 + 112
            int r10 = r10 + r5
            int r10 = r10 >> 30
            if (r10 != 0) goto L9a
            if (r0 > r3) goto L9a
            int r10 = r11 + 1
            r11 = r1[r11]
            if (r11 <= r3) goto L98
            goto L9a
        L98:
            r11 = r10
            goto L9c
        L9a:
            r10 = r4
            goto La0
        L9c:
            int r10 = uj5.b1.b(r1, r11, r12)
        La0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uj5.f0.o(int, int, int):int");
    }

    @Override // uj5.g
    public int p() {
        return this.f373452f;
    }

    @Override // uj5.g
    public String q(String str) {
        return new String(this.f373451e, w(), size(), str);
    }

    @Override // uj5.g
    public void r(OutputStream outputStream, int i16, int i17) throws IOException {
        outputStream.write(this.f373451e, w() + i16, i17);
    }

    public boolean s(f0 f0Var, int i16, int i17) {
        if (i17 > f0Var.size()) {
            int size = size();
            StringBuilder sb6 = new StringBuilder(40);
            sb6.append("Length too large: ");
            sb6.append(i17);
            sb6.append(size);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (i16 + i17 <= f0Var.size()) {
            int iW = w() + i17;
            int iW2 = w();
            int iW3 = f0Var.w() + i16;
            while (iW2 < iW) {
                if (this.f373451e[iW2] != f0Var.f373451e[iW3]) {
                    return false;
                }
                iW2++;
                iW3++;
            }
            return true;
        }
        int size2 = f0Var.size();
        StringBuilder sb7 = new StringBuilder(59);
        sb7.append("Ran off end of other: ");
        sb7.append(i16);
        sb7.append(", ");
        sb7.append(i17);
        sb7.append(", ");
        sb7.append(size2);
        throw new IllegalArgumentException(sb7.toString());
    }

    @Override // uj5.g
    public int size() {
        return this.f373451e.length;
    }

    public int w() {
        return 0;
    }

    @Override // java.lang.Iterable
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public e iterator() {
        return new e0(this, null);
    }
}
