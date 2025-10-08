package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class th6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f410776d;

    /* renamed from: e, reason: collision with root package name */
    public zf0 f410777e;

    static {
        new th6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public th6 parseFrom(byte[] bArr) {
        return (th6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof th6)) {
            return false;
        }
        th6 th6Var = (th6) fVar;
        return oy0.f.a(Boolean.valueOf(this.f410776d), Boolean.valueOf(th6Var.f410776d)) && oy0.f.a(this.f410777e, th6Var.f410777e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new th6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f410776d);
            zf0 zf0Var = this.f410777e;
            if (zf0Var != null) {
                aVar.i(2, zf0Var.computeSize());
                this.f410777e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f410776d) + 0;
            zf0 zf0Var2 = this.f410777e;
            return zf0Var2 != null ? iA + gl5.a.i(2, zf0Var2.computeSize()) : iA;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f410776d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            zf0 zf0Var3 = new zf0();
            if (bArr != null && bArr.length > 0) {
                zf0Var3.parseFrom(bArr);
            }
            this.f410777e = zf0Var3;
        }
        return 0;
    }
}
