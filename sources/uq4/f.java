package uq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375105d;

    /* renamed from: e, reason: collision with root package name */
    public int f375106e;

    /* renamed from: f, reason: collision with root package name */
    public int f375107f;

    /* renamed from: g, reason: collision with root package name */
    public int f375108g;

    /* renamed from: h, reason: collision with root package name */
    public o f375109h;

    /* renamed from: i, reason: collision with root package name */
    public o f375110i;

    /* renamed from: m, reason: collision with root package name */
    public o f375111m;

    /* renamed from: n, reason: collision with root package name */
    public int f375112n;

    /* renamed from: o, reason: collision with root package name */
    public int f375113o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Integer.valueOf(this.f375105d), Integer.valueOf(fVar2.f375105d)) && oy0.f.a(Integer.valueOf(this.f375106e), Integer.valueOf(fVar2.f375106e)) && oy0.f.a(Integer.valueOf(this.f375107f), Integer.valueOf(fVar2.f375107f)) && oy0.f.a(Integer.valueOf(this.f375108g), Integer.valueOf(fVar2.f375108g)) && oy0.f.a(this.f375109h, fVar2.f375109h) && oy0.f.a(this.f375110i, fVar2.f375110i) && oy0.f.a(this.f375111m, fVar2.f375111m) && oy0.f.a(Integer.valueOf(this.f375112n), Integer.valueOf(fVar2.f375112n)) && oy0.f.a(Integer.valueOf(this.f375113o), Integer.valueOf(fVar2.f375113o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375105d);
            aVar.e(2, this.f375106e);
            aVar.e(3, this.f375107f);
            aVar.e(4, this.f375108g);
            o oVar = this.f375109h;
            if (oVar != null) {
                aVar.i(5, oVar.computeSize());
                this.f375109h.writeFields(aVar);
            }
            o oVar2 = this.f375110i;
            if (oVar2 != null) {
                aVar.i(6, oVar2.computeSize());
                this.f375110i.writeFields(aVar);
            }
            o oVar3 = this.f375111m;
            if (oVar3 != null) {
                aVar.i(7, oVar3.computeSize());
                this.f375111m.writeFields(aVar);
            }
            aVar.e(8, this.f375112n);
            aVar.e(9, this.f375113o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375105d) + 0 + gl5.a.e(2, this.f375106e) + gl5.a.e(3, this.f375107f) + gl5.a.e(4, this.f375108g);
            o oVar4 = this.f375109h;
            if (oVar4 != null) {
                iE += gl5.a.i(5, oVar4.computeSize());
            }
            o oVar5 = this.f375110i;
            if (oVar5 != null) {
                iE += gl5.a.i(6, oVar5.computeSize());
            }
            o oVar6 = this.f375111m;
            if (oVar6 != null) {
                iE += gl5.a.i(7, oVar6.computeSize());
            }
            return iE + gl5.a.e(8, this.f375112n) + gl5.a.e(9, this.f375113o);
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fVar.f375105d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fVar.f375106e = aVar3.g(iIntValue);
                return 0;
            case 3:
                fVar.f375107f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fVar.f375108g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    o oVar7 = new o();
                    if (bArr != null && bArr.length > 0) {
                        oVar7.parseFrom(bArr);
                    }
                    fVar.f375109h = oVar7;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o oVar8 = new o();
                    if (bArr2 != null && bArr2.length > 0) {
                        oVar8.parseFrom(bArr2);
                    }
                    fVar.f375110i = oVar8;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    o oVar9 = new o();
                    if (bArr3 != null && bArr3.length > 0) {
                        oVar9.parseFrom(bArr3);
                    }
                    fVar.f375111m = oVar9;
                }
                return 0;
            case 8:
                fVar.f375112n = aVar3.g(iIntValue);
                return 0;
            case 9:
                fVar.f375113o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
