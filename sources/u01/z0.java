package u01;

import java.util.Arrays;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes7.dex */
public final class z0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f368763d = new byte[0];

    public z0() {
        this.BaseResponse = new kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public int op(int i16, Object... objs) {
        kotlin.jvm.internal.o.g(objs, "objs");
        if (i16 != 1) {
            return super.op(i16, Arrays.copyOf(objs, objs.length));
        }
        kd kdVar = this.BaseResponse;
        return (kdVar != null ? 0 + gl5.a.i(1, kdVar.computeSize()) : 0) + this.f368763d.length;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        this.f368763d = bArr;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        int i16;
        validate();
        byte[] bArr = new byte[computeSize()];
        ll5.a aVar = new ll5.a(bArr);
        kd kdVar = this.BaseResponse;
        if (kdVar != null) {
            aVar.i(1, kdVar.computeSize());
            this.BaseResponse.writeFields(aVar);
            i16 = gl5.a.i(1, this.BaseResponse.computeSize());
        } else {
            i16 = 0;
        }
        byte[] bArr2 = this.f368763d;
        System.arraycopy(bArr2, 0, bArr, i16, bArr2.length);
        return bArr;
    }
}
