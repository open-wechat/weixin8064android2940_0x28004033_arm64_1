package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oz f243873d;

    /* renamed from: e, reason: collision with root package name */
    public int f243874e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243875f = new boolean[3];

    static {
        new r20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r20 parseFrom(byte[] bArr) {
        return (r20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r20)) {
            return false;
        }
        r20 r20Var = (r20) fVar;
        return oy0.f.a(this.f243873d, r20Var.f243873d) && oy0.f.a(Integer.valueOf(this.f243874e), Integer.valueOf(r20Var.f243874e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243875f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oz ozVar = this.f243873d;
            if (ozVar != null && zArr[1]) {
                aVar.i(1, ozVar.computeSize());
                this.f243873d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243874e);
            }
            return 0;
        }
        if (i16 == 1) {
            oz ozVar2 = this.f243873d;
            if (ozVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, ozVar2.computeSize());
            }
            return zArr[2] ? i17 + gl5.a.e(2, this.f243874e) : i17;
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
            if (iIntValue != 2) {
                return -1;
            }
            this.f243874e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            oz ozVar3 = new oz();
            if (bArr != null && bArr.length > 0) {
                ozVar3.parseFrom(bArr);
            }
            this.f243873d = ozVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
