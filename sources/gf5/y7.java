package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246327d;

    /* renamed from: e, reason: collision with root package name */
    public ib f246328e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246329f = new boolean[3];

    static {
        new y7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y7 parseFrom(byte[] bArr) {
        return (y7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y7)) {
            return false;
        }
        y7 y7Var = (y7) fVar;
        return oy0.f.a(Integer.valueOf(this.f246327d), Integer.valueOf(y7Var.f246327d)) && oy0.f.a(this.f246328e, y7Var.f246328e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246329f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246327d);
            }
            ib ibVar = this.f246328e;
            if (ibVar != null && zArr[2]) {
                aVar.i(2, ibVar.computeSize());
                this.f246328e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246327d) : 0;
            ib ibVar2 = this.f246328e;
            return (ibVar2 == null || !zArr[2]) ? iE : iE + gl5.a.i(2, ibVar2.computeSize());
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
            this.f246327d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ib ibVar3 = new ib();
            if (bArr != null && bArr.length > 0) {
                ibVar3.parseFrom(bArr);
            }
            this.f246328e = ibVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
