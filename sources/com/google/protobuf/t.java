package com.google.protobuf;

/* loaded from: classes14.dex */
public final class t extends w {

    /* renamed from: h */
    public final int f27121h;

    /* renamed from: i */
    public final int f27122i;

    public t(byte[] bArr, int i16, int i17) {
        super(bArr);
        y.e(i16, i16 + i17, bArr.length);
        this.f27121h = i16;
        this.f27122i = i17;
    }

    @Override // com.google.protobuf.w, com.google.protobuf.y
    public byte d(int i16) {
        int i17 = this.f27122i;
        if (((i17 - (i16 + 1)) | i16) >= 0) {
            return this.f27242g[this.f27121h + i16];
        }
        if (i16 < 0) {
            StringBuilder sb6 = new StringBuilder(22);
            sb6.append("Index < 0: ");
            sb6.append(i16);
            throw new ArrayIndexOutOfBoundsException(sb6.toString());
        }
        StringBuilder sb7 = new StringBuilder(40);
        sb7.append("Index > length: ");
        sb7.append(i16);
        sb7.append(", ");
        sb7.append(i17);
        throw new ArrayIndexOutOfBoundsException(sb7.toString());
    }

    @Override // com.google.protobuf.w, com.google.protobuf.y
    public void k(byte[] bArr, int i16, int i17, int i18) {
        System.arraycopy(this.f27242g, this.f27121h + i16, bArr, i17, i18);
    }

    @Override // com.google.protobuf.w, com.google.protobuf.y
    public byte l(int i16) {
        return this.f27242g[this.f27121h + i16];
    }

    @Override // com.google.protobuf.w, com.google.protobuf.y
    public int size() {
        return this.f27122i;
    }

    @Override // com.google.protobuf.w
    public int x() {
        return this.f27121h;
    }
}
