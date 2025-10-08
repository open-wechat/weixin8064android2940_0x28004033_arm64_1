package uq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375131d;

    /* renamed from: e, reason: collision with root package name */
    public int f375132e;

    /* renamed from: f, reason: collision with root package name */
    public int f375133f;

    /* renamed from: g, reason: collision with root package name */
    public int f375134g;

    /* renamed from: h, reason: collision with root package name */
    public o f375135h;

    /* renamed from: i, reason: collision with root package name */
    public o f375136i;

    /* renamed from: m, reason: collision with root package name */
    public o f375137m;

    /* renamed from: n, reason: collision with root package name */
    public int f375138n;

    /* renamed from: o, reason: collision with root package name */
    public int f375139o;

    /* renamed from: p, reason: collision with root package name */
    public int f375140p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(Integer.valueOf(this.f375131d), Integer.valueOf(jVar.f375131d)) && oy0.f.a(Integer.valueOf(this.f375132e), Integer.valueOf(jVar.f375132e)) && oy0.f.a(Integer.valueOf(this.f375133f), Integer.valueOf(jVar.f375133f)) && oy0.f.a(Integer.valueOf(this.f375134g), Integer.valueOf(jVar.f375134g)) && oy0.f.a(this.f375135h, jVar.f375135h) && oy0.f.a(this.f375136i, jVar.f375136i) && oy0.f.a(this.f375137m, jVar.f375137m) && oy0.f.a(Integer.valueOf(this.f375138n), Integer.valueOf(jVar.f375138n)) && oy0.f.a(Integer.valueOf(this.f375139o), Integer.valueOf(jVar.f375139o)) && oy0.f.a(Integer.valueOf(this.f375140p), Integer.valueOf(jVar.f375140p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375131d);
            aVar.e(2, this.f375132e);
            aVar.e(3, this.f375133f);
            aVar.e(4, this.f375134g);
            o oVar = this.f375135h;
            if (oVar != null) {
                aVar.i(5, oVar.computeSize());
                this.f375135h.writeFields(aVar);
            }
            o oVar2 = this.f375136i;
            if (oVar2 != null) {
                aVar.i(6, oVar2.computeSize());
                this.f375136i.writeFields(aVar);
            }
            o oVar3 = this.f375137m;
            if (oVar3 != null) {
                aVar.i(7, oVar3.computeSize());
                this.f375137m.writeFields(aVar);
            }
            aVar.e(8, this.f375138n);
            aVar.e(9, this.f375139o);
            aVar.e(10, this.f375140p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375131d) + 0 + gl5.a.e(2, this.f375132e) + gl5.a.e(3, this.f375133f) + gl5.a.e(4, this.f375134g);
            o oVar4 = this.f375135h;
            if (oVar4 != null) {
                iE += gl5.a.i(5, oVar4.computeSize());
            }
            o oVar5 = this.f375136i;
            if (oVar5 != null) {
                iE += gl5.a.i(6, oVar5.computeSize());
            }
            o oVar6 = this.f375137m;
            if (oVar6 != null) {
                iE += gl5.a.i(7, oVar6.computeSize());
            }
            return iE + gl5.a.e(8, this.f375138n) + gl5.a.e(9, this.f375139o) + gl5.a.e(10, this.f375140p);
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jVar.f375131d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jVar.f375132e = aVar3.g(iIntValue);
                return 0;
            case 3:
                jVar.f375133f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jVar.f375134g = aVar3.g(iIntValue);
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
                    jVar.f375135h = oVar7;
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
                    jVar.f375136i = oVar8;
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
                    jVar.f375137m = oVar9;
                }
                return 0;
            case 8:
                jVar.f375138n = aVar3.g(iIntValue);
                return 0;
            case 9:
                jVar.f375139o = aVar3.g(iIntValue);
                return 0;
            case 10:
                jVar.f375140p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
