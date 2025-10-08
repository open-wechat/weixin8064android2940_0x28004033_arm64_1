package com.google.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public class w extends v {

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f27242g;

    public w(byte[] bArr) {
        bArr.getClass();
        this.f27242g = bArr;
    }

    @Override // com.google.protobuf.y
    public byte d(int i16) {
        return this.f27242g[i16];
    }

    @Override // com.google.protobuf.y
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y) || size() != ((y) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof w)) {
            return obj.equals(this);
        }
        w wVar = (w) obj;
        int i16 = this.f27330d;
        int i17 = wVar.f27330d;
        if (i16 != 0 && i17 != 0 && i16 != i17) {
            return false;
        }
        int size = size();
        if (size > wVar.size()) {
            int size2 = size();
            StringBuilder sb6 = new StringBuilder(40);
            sb6.append("Length too large: ");
            sb6.append(size);
            sb6.append(size2);
            throw new IllegalArgumentException(sb6.toString());
        }
        if (0 + size > wVar.size()) {
            int size3 = wVar.size();
            StringBuilder sb7 = new StringBuilder(59);
            sb7.append("Ran off end of other: 0, ");
            sb7.append(size);
            sb7.append(", ");
            sb7.append(size3);
            throw new IllegalArgumentException(sb7.toString());
        }
        int iX = x() + size;
        int iX2 = x();
        int iX3 = wVar.x() + 0;
        while (iX2 < iX) {
            if (this.f27242g[iX2] != wVar.f27242g[iX3]) {
                return false;
            }
            iX2++;
            iX3++;
        }
        return true;
    }

    @Override // com.google.protobuf.y
    public void k(byte[] bArr, int i16, int i17, int i18) {
        System.arraycopy(this.f27242g, i16, bArr, i17, i18);
    }

    @Override // com.google.protobuf.y
    public byte l(int i16) {
        return this.f27242g[i16];
    }

    @Override // com.google.protobuf.y
    public final boolean m() {
        int iX = x();
        return ob.f26987a.e(0, this.f27242g, iX, size() + iX) == 0;
    }

    @Override // com.google.protobuf.y
    public final d0 n() {
        return d0.i(this.f27242g, x(), size(), true);
    }

    @Override // com.google.protobuf.y
    public final int o(int i16, int i17, int i18) {
        int iX = x() + i17;
        Charset charset = w6.f27264a;
        for (int i19 = iX; i19 < iX + i18; i19++) {
            i16 = (i16 * 31) + this.f27242g[i19];
        }
        return i16;
    }

    @Override // com.google.protobuf.y
    public final y p(int i16, int i17) {
        int iE = y.e(i16, i17, size());
        if (iE == 0) {
            return y.f27328e;
        }
        return new t(this.f27242g, x() + i16, iE);
    }

    @Override // com.google.protobuf.y
    public final String r(Charset charset) {
        return new String(this.f27242g, x(), size(), charset);
    }

    @Override // com.google.protobuf.y
    public int size() {
        return this.f27242g.length;
    }

    @Override // com.google.protobuf.y
    public final void w(p pVar) {
        pVar.a(this.f27242g, x(), size());
    }

    public int x() {
        return 0;
    }
}
