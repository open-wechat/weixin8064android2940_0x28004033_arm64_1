package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240293d;

    /* renamed from: e, reason: collision with root package name */
    public int f240294e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240295f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240296g;

    /* renamed from: h, reason: collision with root package name */
    public sc0 f240297h;

    /* renamed from: i, reason: collision with root package name */
    public h20 f240298i;

    /* renamed from: m, reason: collision with root package name */
    public int f240299m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f240300n = new boolean[8];

    static {
        new gb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gb0)) {
            return false;
        }
        gb0 gb0Var = (gb0) fVar;
        return oy0.f.a(Integer.valueOf(this.f240293d), Integer.valueOf(gb0Var.f240293d)) && oy0.f.a(Integer.valueOf(this.f240294e), Integer.valueOf(gb0Var.f240294e)) && oy0.f.a(this.f240295f, gb0Var.f240295f) && oy0.f.a(this.f240296g, gb0Var.f240296g) && oy0.f.a(this.f240297h, gb0Var.f240297h) && oy0.f.a(this.f240298i, gb0Var.f240298i) && oy0.f.a(Integer.valueOf(this.f240299m), Integer.valueOf(gb0Var.f240299m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240300n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240293d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240294e);
            }
            com.tencent.mm.protobuf.g gVar = this.f240295f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240296g;
            if (gVar2 != null && zArr[4]) {
                aVar.b(4, gVar2);
            }
            sc0 sc0Var = this.f240297h;
            if (sc0Var != null && zArr[5]) {
                aVar.i(5, sc0Var.computeSize());
                this.f240297h.writeFields(aVar);
            }
            h20 h20Var = this.f240298i;
            if (h20Var != null && zArr[6]) {
                aVar.i(6, h20Var.computeSize());
                this.f240298i.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240299m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240293d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240294e);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f240295f;
            if (gVar3 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f240296g;
            if (gVar4 != null && zArr[4]) {
                iE += gl5.a.b(4, gVar4);
            }
            sc0 sc0Var2 = this.f240297h;
            if (sc0Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, sc0Var2.computeSize());
            }
            h20 h20Var2 = this.f240298i;
            if (h20Var2 != null && zArr[6]) {
                iE += gl5.a.i(6, h20Var2.computeSize());
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f240299m) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f240293d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240294e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240295f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240296g = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sc0 sc0Var3 = new sc0();
                    if (bArr != null && bArr.length > 0) {
                        sc0Var3.parseFrom(bArr);
                    }
                    this.f240297h = sc0Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    h20 h20Var3 = new h20();
                    if (bArr2 != null && bArr2.length > 0) {
                        h20Var3.parseFrom(bArr2);
                    }
                    this.f240298i = h20Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f240299m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (gb0) super.parseFrom(bArr);
    }
}
