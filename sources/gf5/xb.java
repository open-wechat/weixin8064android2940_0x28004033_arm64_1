package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xb extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246075d;

    /* renamed from: e, reason: collision with root package name */
    public bc f246076e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f246077f = new boolean[3];

    static {
        new xb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xb parseFrom(byte[] bArr) {
        return (xb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xb)) {
            return false;
        }
        xb xbVar = (xb) fVar;
        return oy0.f.a(Integer.valueOf(this.f246075d), Integer.valueOf(xbVar.f246075d)) && oy0.f.a(this.f246076e, xbVar.f246076e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246077f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246075d);
            }
            bc bcVar = this.f246076e;
            if (bcVar != null && zArr[2]) {
                aVar.i(2, bcVar.computeSize());
                this.f246076e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246075d) : 0;
            bc bcVar2 = this.f246076e;
            return (bcVar2 == null || !zArr[2]) ? iE : iE + gl5.a.i(2, bcVar2.computeSize());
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
            this.f246075d = aVar3.g(iIntValue);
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
            bc bcVar3 = new bc();
            if (bArr != null && bArr.length > 0) {
                bcVar3.parseFrom(bArr);
            }
            this.f246076e = bcVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
