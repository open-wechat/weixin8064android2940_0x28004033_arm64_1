package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239816d;

    /* renamed from: e, reason: collision with root package name */
    public xd f239817e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239818f = new boolean[3];

    static {
        new f3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f3 parseFrom(byte[] bArr) {
        return (f3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) fVar;
        return oy0.f.a(this.f239816d, f3Var.f239816d) && oy0.f.a(this.f239817e, f3Var.f239817e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239818f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239816d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            xd xdVar = this.f239817e;
            if (xdVar != null && zArr[2]) {
                aVar.i(2, xdVar.computeSize());
                this.f239817e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f239816d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            xd xdVar2 = this.f239817e;
            return (xdVar2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, xdVar2.computeSize());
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
            this.f239816d = aVar3.k(iIntValue);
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
            xd xdVar3 = new xd();
            if (bArr != null && bArr.length > 0) {
                xdVar3.parseFrom(bArr);
            }
            this.f239817e = xdVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
