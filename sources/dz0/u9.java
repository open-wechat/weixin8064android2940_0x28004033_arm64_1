package dz0;

import java.util.Arrays;
import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes7.dex */
public final class u9 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f217444d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f217445e;

    public u9() {
        this(false, 1, null);
    }

    @Override // com.tencent.mm.protobuf.f
    public int op(int i16, Object... objs) {
        kotlin.jvm.internal.o.g(objs, "objs");
        if (i16 == 0) {
            Object obj = objs[0];
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type net.jarlehansen.protobuf.output.OutputWriter");
            ll5.a aVar = (ll5.a) obj;
            aVar.i(1, this.BaseResponse.computeSize());
            this.BaseResponse.writeFields(aVar);
        } else {
            if (i16 == 1) {
                kd kdVar = this.BaseResponse;
                return (kdVar != null ? 0 + gl5.a.i(1, kdVar.computeSize()) : 0) + this.f217445e.length;
            }
            if (i16 == 2) {
                Object obj2 = objs[0];
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                hl5.a aVar2 = new hl5.a((byte[]) obj2, com.tencent.mm.protobuf.f.unknownTagHandler);
                int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2);
                if (nextFieldNumber == 1 && !super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
                return 0;
            }
            if (i16 == 3) {
                Object obj3 = objs[0];
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type net.jarlehansen.protobuf.input.InputReader");
                hl5.a aVar3 = (hl5.a) obj3;
                Object obj4 = objs[1];
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ResponseProtoBuf");
                yf5 yf5Var = (yf5) obj4;
                Object obj5 = objs[2];
                kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj5).intValue();
                if (iIntValue == 1) {
                    LinkedList linkedListJ = aVar3.j(iIntValue);
                    int size = linkedListJ.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        Object obj6 = linkedListJ.get(i17);
                        kotlin.jvm.internal.o.f(obj6, "get(...)");
                        byte[] bArr = (byte[]) obj6;
                        kd kdVar2 = new kd();
                        if (!(bArr.length == 0)) {
                            kdVar2.parseFrom(bArr);
                        }
                        yf5Var.BaseResponse = kdVar2;
                    }
                }
                return 0;
            }
        }
        return super.op(i16, Arrays.copyOf(objs, objs.length));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        this.f217445e = bArr == null ? new byte[0] : bArr;
        if (this.f217444d) {
            op(2, bArr);
        }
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
        byte[] bArr2 = this.f217445e;
        System.arraycopy(bArr2, 0, bArr, i16, bArr2.length);
        return bArr;
    }

    public u9(boolean z16) {
        this.f217444d = z16;
        this.f217445e = new byte[0];
        this.BaseResponse = new kd();
    }

    public /* synthetic */ u9(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? false : z16);
    }
}
