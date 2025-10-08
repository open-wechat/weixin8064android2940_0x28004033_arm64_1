package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ky f244611d;

    /* renamed from: e, reason: collision with root package name */
    public sc0 f244612e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244613f;

    /* renamed from: g, reason: collision with root package name */
    public int f244614g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244615h = new boolean[5];

    static {
        new tb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tb0 parseFrom(byte[] bArr) {
        return (tb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tb0)) {
            return false;
        }
        tb0 tb0Var = (tb0) fVar;
        return oy0.f.a(this.f244611d, tb0Var.f244611d) && oy0.f.a(this.f244612e, tb0Var.f244612e) && oy0.f.a(this.f244613f, tb0Var.f244613f) && oy0.f.a(Integer.valueOf(this.f244614g), Integer.valueOf(tb0Var.f244614g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244615h;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ky kyVar = this.f244611d;
            if (kyVar != null && zArr[1]) {
                aVar.i(1, kyVar.computeSize());
                this.f244611d.writeFields(aVar);
            }
            sc0 sc0Var = this.f244612e;
            if (sc0Var != null && zArr[2]) {
                aVar.i(2, sc0Var.computeSize());
                this.f244612e.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f244613f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244614g);
            }
            return 0;
        }
        if (i16 == 1) {
            ky kyVar2 = this.f244611d;
            if (kyVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, kyVar2.computeSize());
            }
            sc0 sc0Var2 = this.f244612e;
            if (sc0Var2 != null && zArr[2]) {
                iB += gl5.a.i(2, sc0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244613f;
            if (gVar2 != null && zArr[3]) {
                iB += gl5.a.b(3, gVar2);
            }
            return zArr[4] ? iB + gl5.a.e(4, this.f244614g) : iB;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ky kyVar3 = new ky();
                if (bArr != null && bArr.length > 0) {
                    kyVar3.parseFrom(bArr);
                }
                this.f244611d = kyVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f244613f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244614g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            sc0 sc0Var3 = new sc0();
            if (bArr2 != null && bArr2.length > 0) {
                sc0Var3.parseFrom(bArr2);
            }
            this.f244612e = sc0Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
