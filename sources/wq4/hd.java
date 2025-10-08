package wq4;

/* loaded from: classes7.dex */
public class hd extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f400741d;

    public hd(byte[] bArr) {
        this.f400741d = bArr;
    }

    @Override // com.tencent.mm.protobuf.f
    public int op(int i16, Object... objArr) {
        return -1;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        validate();
        int iComputeSize = this.BaseRequest.computeSize();
        int i16 = gl5.a.i(1, iComputeSize);
        byte[] bArr = new byte[i16];
        ll5.a aVar = new ll5.a(bArr);
        aVar.i(1, iComputeSize);
        this.BaseRequest.writeFields(aVar);
        byte[] bArr2 = this.f400741d;
        byte[] bArr3 = new byte[bArr2.length + i16];
        System.arraycopy(bArr, 0, bArr3, 0, i16);
        System.arraycopy(bArr2, 0, bArr3, i16, bArr2.length);
        return bArr3;
    }
}
