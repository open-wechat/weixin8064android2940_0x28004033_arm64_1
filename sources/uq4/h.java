package uq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375118d;

    /* renamed from: e, reason: collision with root package name */
    public int f375119e;

    /* renamed from: f, reason: collision with root package name */
    public int f375120f;

    /* renamed from: g, reason: collision with root package name */
    public o f375121g;

    /* renamed from: h, reason: collision with root package name */
    public o f375122h;

    /* renamed from: i, reason: collision with root package name */
    public int f375123i;

    /* renamed from: m, reason: collision with root package name */
    public int f375124m;

    /* renamed from: n, reason: collision with root package name */
    public int f375125n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(Integer.valueOf(this.f375118d), Integer.valueOf(hVar.f375118d)) && oy0.f.a(Integer.valueOf(this.f375119e), Integer.valueOf(hVar.f375119e)) && oy0.f.a(Integer.valueOf(this.f375120f), Integer.valueOf(hVar.f375120f)) && oy0.f.a(this.f375121g, hVar.f375121g) && oy0.f.a(this.f375122h, hVar.f375122h) && oy0.f.a(Integer.valueOf(this.f375123i), Integer.valueOf(hVar.f375123i)) && oy0.f.a(Integer.valueOf(this.f375124m), Integer.valueOf(hVar.f375124m)) && oy0.f.a(Integer.valueOf(this.f375125n), Integer.valueOf(hVar.f375125n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375118d);
            aVar.e(2, this.f375119e);
            aVar.e(3, this.f375120f);
            o oVar = this.f375121g;
            if (oVar != null) {
                aVar.i(4, oVar.computeSize());
                this.f375121g.writeFields(aVar);
            }
            o oVar2 = this.f375122h;
            if (oVar2 != null) {
                aVar.i(5, oVar2.computeSize());
                this.f375122h.writeFields(aVar);
            }
            aVar.e(6, this.f375123i);
            aVar.e(7, this.f375124m);
            aVar.e(8, this.f375125n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375118d) + 0 + gl5.a.e(2, this.f375119e) + gl5.a.e(3, this.f375120f);
            o oVar3 = this.f375121g;
            if (oVar3 != null) {
                iE += gl5.a.i(4, oVar3.computeSize());
            }
            o oVar4 = this.f375122h;
            if (oVar4 != null) {
                iE += gl5.a.i(5, oVar4.computeSize());
            }
            return iE + gl5.a.e(6, this.f375123i) + gl5.a.e(7, this.f375124m) + gl5.a.e(8, this.f375125n);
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hVar.f375118d = aVar3.g(iIntValue);
                return 0;
            case 2:
                hVar.f375119e = aVar3.g(iIntValue);
                return 0;
            case 3:
                hVar.f375120f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    o oVar5 = new o();
                    if (bArr != null && bArr.length > 0) {
                        oVar5.parseFrom(bArr);
                    }
                    hVar.f375121g = oVar5;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    o oVar6 = new o();
                    if (bArr2 != null && bArr2.length > 0) {
                        oVar6.parseFrom(bArr2);
                    }
                    hVar.f375122h = oVar6;
                }
                return 0;
            case 6:
                hVar.f375123i = aVar3.g(iIntValue);
                return 0;
            case 7:
                hVar.f375124m = aVar3.g(iIntValue);
                return 0;
            case 8:
                hVar.f375125n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
