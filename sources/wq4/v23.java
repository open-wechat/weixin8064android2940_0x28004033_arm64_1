package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class v23 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public zp f412167d;

    /* renamed from: e, reason: collision with root package name */
    public zp f412168e;

    /* renamed from: f, reason: collision with root package name */
    public zp f412169f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f412170g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f412171h;

    /* renamed from: i, reason: collision with root package name */
    public zp f412172i;

    /* renamed from: m, reason: collision with root package name */
    public int f412173m;

    /* renamed from: n, reason: collision with root package name */
    public yp f412174n;

    /* renamed from: o, reason: collision with root package name */
    public yp f412175o;

    /* renamed from: p, reason: collision with root package name */
    public int f412176p;

    /* renamed from: q, reason: collision with root package name */
    public zp f412177q;

    /* renamed from: r, reason: collision with root package name */
    public nz6 f412178r;

    /* renamed from: s, reason: collision with root package name */
    public int f412179s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v23)) {
            return false;
        }
        v23 v23Var = (v23) fVar;
        return oy0.f.a(this.BaseResponse, v23Var.BaseResponse) && oy0.f.a(this.f412167d, v23Var.f412167d) && oy0.f.a(this.f412168e, v23Var.f412168e) && oy0.f.a(this.f412169f, v23Var.f412169f) && oy0.f.a(this.f412170g, v23Var.f412170g) && oy0.f.a(this.f412171h, v23Var.f412171h) && oy0.f.a(this.f412172i, v23Var.f412172i) && oy0.f.a(Integer.valueOf(this.f412173m), Integer.valueOf(v23Var.f412173m)) && oy0.f.a(this.f412174n, v23Var.f412174n) && oy0.f.a(this.f412175o, v23Var.f412175o) && oy0.f.a(Integer.valueOf(this.f412176p), Integer.valueOf(v23Var.f412176p)) && oy0.f.a(this.f412177q, v23Var.f412177q) && oy0.f.a(this.f412178r, v23Var.f412178r) && oy0.f.a(Integer.valueOf(this.f412179s), Integer.valueOf(v23Var.f412179s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            zp zpVar = this.f412167d;
            if (zpVar != null) {
                aVar.i(2, zpVar.computeSize());
                this.f412167d.writeFields(aVar);
            }
            zp zpVar2 = this.f412168e;
            if (zpVar2 != null) {
                aVar.i(3, zpVar2.computeSize());
                this.f412168e.writeFields(aVar);
            }
            zp zpVar3 = this.f412169f;
            if (zpVar3 != null) {
                aVar.i(4, zpVar3.computeSize());
                this.f412169f.writeFields(aVar);
            }
            nh5 nh5Var = this.f412170g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f412170g.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f412171h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f412171h.writeFields(aVar);
            }
            zp zpVar4 = this.f412172i;
            if (zpVar4 != null) {
                aVar.i(7, zpVar4.computeSize());
                this.f412172i.writeFields(aVar);
            }
            aVar.e(8, this.f412173m);
            yp ypVar = this.f412174n;
            if (ypVar != null) {
                aVar.i(9, ypVar.computeSize());
                this.f412174n.writeFields(aVar);
            }
            yp ypVar2 = this.f412175o;
            if (ypVar2 != null) {
                aVar.i(10, ypVar2.computeSize());
                this.f412175o.writeFields(aVar);
            }
            aVar.e(11, this.f412176p);
            zp zpVar5 = this.f412177q;
            if (zpVar5 != null) {
                aVar.i(12, zpVar5.computeSize());
                this.f412177q.writeFields(aVar);
            }
            nz6 nz6Var = this.f412178r;
            if (nz6Var != null) {
                aVar.i(13, nz6Var.computeSize());
                this.f412178r.writeFields(aVar);
            }
            aVar.e(14, this.f412179s);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            zp zpVar6 = this.f412167d;
            if (zpVar6 != null) {
                i17 += gl5.a.i(2, zpVar6.computeSize());
            }
            zp zpVar7 = this.f412168e;
            if (zpVar7 != null) {
                i17 += gl5.a.i(3, zpVar7.computeSize());
            }
            zp zpVar8 = this.f412169f;
            if (zpVar8 != null) {
                i17 += gl5.a.i(4, zpVar8.computeSize());
            }
            nh5 nh5Var3 = this.f412170g;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(5, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f412171h;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(6, nh5Var4.computeSize());
            }
            zp zpVar9 = this.f412172i;
            if (zpVar9 != null) {
                i17 += gl5.a.i(7, zpVar9.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f412173m);
            yp ypVar3 = this.f412174n;
            if (ypVar3 != null) {
                iE += gl5.a.i(9, ypVar3.computeSize());
            }
            yp ypVar4 = this.f412175o;
            if (ypVar4 != null) {
                iE += gl5.a.i(10, ypVar4.computeSize());
            }
            int iE2 = iE + gl5.a.e(11, this.f412176p);
            zp zpVar10 = this.f412177q;
            if (zpVar10 != null) {
                iE2 += gl5.a.i(12, zpVar10.computeSize());
            }
            nz6 nz6Var2 = this.f412178r;
            if (nz6Var2 != null) {
                iE2 += gl5.a.i(13, nz6Var2.computeSize());
            }
            return iE2 + gl5.a.e(14, this.f412179s);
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
        v23 v23Var = (v23) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    v23Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    zp zpVar11 = new zp();
                    if (bArr2 != null && bArr2.length > 0) {
                        zpVar11.parseFrom(bArr2);
                    }
                    v23Var.f412167d = zpVar11;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    zp zpVar12 = new zp();
                    if (bArr3 != null && bArr3.length > 0) {
                        zpVar12.parseFrom(bArr3);
                    }
                    v23Var.f412168e = zpVar12;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    zp zpVar13 = new zp();
                    if (bArr4 != null && bArr4.length > 0) {
                        zpVar13.parseFrom(bArr4);
                    }
                    v23Var.f412169f = zpVar13;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var5 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var5.b(bArr5);
                    }
                    v23Var.f412170g = nh5Var5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    nh5 nh5Var6 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var6.b(bArr6);
                    }
                    v23Var.f412171h = nh5Var6;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    zp zpVar14 = new zp();
                    if (bArr7 != null && bArr7.length > 0) {
                        zpVar14.parseFrom(bArr7);
                    }
                    v23Var.f412172i = zpVar14;
                }
                return 0;
            case 8:
                v23Var.f412173m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    yp ypVar5 = new yp();
                    if (bArr8 != null && bArr8.length > 0) {
                        ypVar5.parseFrom(bArr8);
                    }
                    v23Var.f412174n = ypVar5;
                }
                return 0;
            case 10:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    yp ypVar6 = new yp();
                    if (bArr9 != null && bArr9.length > 0) {
                        ypVar6.parseFrom(bArr9);
                    }
                    v23Var.f412175o = ypVar6;
                }
                return 0;
            case 11:
                v23Var.f412176p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    zp zpVar15 = new zp();
                    if (bArr10 != null && bArr10.length > 0) {
                        zpVar15.parseFrom(bArr10);
                    }
                    v23Var.f412177q = zpVar15;
                }
                return 0;
            case 13:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    nz6 nz6Var3 = new nz6();
                    if (bArr11 != null && bArr11.length > 0) {
                        nz6Var3.parseFrom(bArr11);
                    }
                    v23Var.f412178r = nz6Var3;
                }
                return 0;
            case 14:
                v23Var.f412179s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
