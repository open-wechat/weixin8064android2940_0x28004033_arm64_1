package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class fh extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public zp f399072d;

    /* renamed from: e */
    public zp f399073e;

    /* renamed from: f */
    public zp f399074f;

    /* renamed from: g */
    public nh5 f399075g;

    /* renamed from: h */
    public nh5 f399076h;

    /* renamed from: i */
    public zp f399077i;

    /* renamed from: m */
    public int f399078m;

    /* renamed from: n */
    public yp f399079n;

    /* renamed from: o */
    public yp f399080o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fh)) {
            return false;
        }
        fh fhVar = (fh) fVar;
        return oy0.f.a(this.f399072d, fhVar.f399072d) && oy0.f.a(this.f399073e, fhVar.f399073e) && oy0.f.a(this.f399074f, fhVar.f399074f) && oy0.f.a(this.f399075g, fhVar.f399075g) && oy0.f.a(this.f399076h, fhVar.f399076h) && oy0.f.a(this.f399077i, fhVar.f399077i) && oy0.f.a(Integer.valueOf(this.f399078m), Integer.valueOf(fhVar.f399078m)) && oy0.f.a(this.f399079n, fhVar.f399079n) && oy0.f.a(this.f399080o, fhVar.f399080o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zp zpVar = this.f399072d;
            if (zpVar != null) {
                aVar.i(1, zpVar.computeSize());
                this.f399072d.writeFields(aVar);
            }
            zp zpVar2 = this.f399073e;
            if (zpVar2 != null) {
                aVar.i(2, zpVar2.computeSize());
                this.f399073e.writeFields(aVar);
            }
            zp zpVar3 = this.f399074f;
            if (zpVar3 != null) {
                aVar.i(4, zpVar3.computeSize());
                this.f399074f.writeFields(aVar);
            }
            nh5 nh5Var = this.f399075g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f399075g.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f399076h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f399076h.writeFields(aVar);
            }
            zp zpVar4 = this.f399077i;
            if (zpVar4 != null) {
                aVar.i(7, zpVar4.computeSize());
                this.f399077i.writeFields(aVar);
            }
            aVar.e(8, this.f399078m);
            yp ypVar = this.f399079n;
            if (ypVar != null) {
                aVar.i(9, ypVar.computeSize());
                this.f399079n.writeFields(aVar);
            }
            yp ypVar2 = this.f399080o;
            if (ypVar2 != null) {
                aVar.i(10, ypVar2.computeSize());
                this.f399080o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            zp zpVar5 = this.f399072d;
            int i17 = zpVar5 != null ? 0 + gl5.a.i(1, zpVar5.computeSize()) : 0;
            zp zpVar6 = this.f399073e;
            if (zpVar6 != null) {
                i17 += gl5.a.i(2, zpVar6.computeSize());
            }
            zp zpVar7 = this.f399074f;
            if (zpVar7 != null) {
                i17 += gl5.a.i(4, zpVar7.computeSize());
            }
            nh5 nh5Var3 = this.f399075g;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(5, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f399076h;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(6, nh5Var4.computeSize());
            }
            zp zpVar8 = this.f399077i;
            if (zpVar8 != null) {
                i17 += gl5.a.i(7, zpVar8.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f399078m);
            yp ypVar3 = this.f399079n;
            if (ypVar3 != null) {
                iE += gl5.a.i(9, ypVar3.computeSize());
            }
            yp ypVar4 = this.f399080o;
            return ypVar4 != null ? iE + gl5.a.i(10, ypVar4.computeSize()) : iE;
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
        fh fhVar = (fh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    zp zpVar9 = new zp();
                    if (bArr != null && bArr.length > 0) {
                        zpVar9.parseFrom(bArr);
                    }
                    fhVar.f399072d = zpVar9;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    zp zpVar10 = new zp();
                    if (bArr2 != null && bArr2.length > 0) {
                        zpVar10.parseFrom(bArr2);
                    }
                    fhVar.f399073e = zpVar10;
                }
                return 0;
            case 3:
            default:
                return -1;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    zp zpVar11 = new zp();
                    if (bArr3 != null && bArr3.length > 0) {
                        zpVar11.parseFrom(bArr3);
                    }
                    fhVar.f399074f = zpVar11;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var5 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var5.b(bArr4);
                    }
                    fhVar.f399075g = nh5Var5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var6 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var6.b(bArr5);
                    }
                    fhVar.f399076h = nh5Var6;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    zp zpVar12 = new zp();
                    if (bArr6 != null && bArr6.length > 0) {
                        zpVar12.parseFrom(bArr6);
                    }
                    fhVar.f399077i = zpVar12;
                }
                return 0;
            case 8:
                fhVar.f399078m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    yp ypVar5 = new yp();
                    if (bArr7 != null && bArr7.length > 0) {
                        ypVar5.parseFrom(bArr7);
                    }
                    fhVar.f399079n = ypVar5;
                }
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    yp ypVar6 = new yp();
                    if (bArr8 != null && bArr8.length > 0) {
                        ypVar6.parseFrom(bArr8);
                    }
                    fhVar.f399080o = ypVar6;
                }
                return 0;
        }
    }
}
