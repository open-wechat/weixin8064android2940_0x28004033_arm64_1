package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rk f238861d;

    /* renamed from: e, reason: collision with root package name */
    public int f238862e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238863f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238864g = new boolean[4];

    static {
        new c9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c9 parseFrom(byte[] bArr) {
        return (c9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) fVar;
        return oy0.f.a(this.f238861d, c9Var.f238861d) && oy0.f.a(Integer.valueOf(this.f238862e), Integer.valueOf(c9Var.f238862e)) && oy0.f.a(this.f238863f, c9Var.f238863f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238864g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rk rkVar = this.f238861d;
            if (rkVar != null && zArr[1]) {
                aVar.i(1, rkVar.computeSize());
                this.f238861d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238862e);
            }
            com.tencent.mm.protobuf.g gVar = this.f238863f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            rk rkVar2 = this.f238861d;
            if (rkVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, rkVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238862e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238863f;
            return (gVar2 == null || !zArr[3]) ? iE : iE + gl5.a.b(3, gVar2);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f238862e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f238863f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rk rkVar3 = new rk();
            if (bArr != null && bArr.length > 0) {
                rkVar3.parseFrom(bArr);
            }
            this.f238861d = rkVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
