package u01;

import java.util.Arrays;
import wq4.df5;
import wq4.jd;

/* loaded from: classes7.dex */
public final class y0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f368761d;

    /* renamed from: e, reason: collision with root package name */
    public final int f368762e;

    public y0(byte[] rawData, int i16, int i17) {
        kotlin.jvm.internal.o.g(rawData, "rawData");
        this.f368761d = rawData;
        this.f368762e = i17;
    }

    @Override // com.tencent.mm.protobuf.f
    public int op(int i16, Object... objs) {
        kotlin.jvm.internal.o.g(objs, "objs");
        if (i16 != 1) {
            return super.op(i16, Arrays.copyOf(objs, objs.length));
        }
        jd jdVar = this.BaseRequest;
        return (jdVar != null ? 0 + gl5.a.i(1, jdVar.computeSize()) : 0) + this.f368761d.length;
    }

    @Override // com.tencent.mm.protobuf.f
    public byte[] toByteArray() {
        int i16;
        validate();
        byte[] bArr = new byte[computeSize()];
        ll5.a aVar = new ll5.a(bArr);
        jd jdVar = this.BaseRequest;
        if (jdVar != null) {
            int iComputeSize = jdVar.computeSize();
            int i17 = this.f368762e;
            aVar.i(i17, iComputeSize);
            this.BaseRequest.writeFields(aVar);
            i16 = gl5.a.i(i17, this.BaseRequest.computeSize());
        } else {
            i16 = 0;
        }
        byte[] bArr2 = this.f368761d;
        System.arraycopy(bArr2, 0, bArr, i16, bArr2.length);
        return bArr;
    }
}
