package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class kk4 extends yf5 {

    /* renamed from: d */
    public int f403199d;

    /* renamed from: e */
    public final LinkedList f403200e = new LinkedList();

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f403201f;

    /* renamed from: g */
    public float f403202g;

    /* renamed from: h */
    public String f403203h;

    /* renamed from: i */
    public String f403204i;

    /* renamed from: m */
    public String f403205m;

    /* renamed from: n */
    public boolean f403206n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f403207o;

    /* renamed from: p */
    public com.tencent.mm.protobuf.g f403208p;

    /* renamed from: q */
    public int f403209q;

    /* renamed from: r */
    public float f403210r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f403211s;

    /* renamed from: t */
    public com.tencent.mm.protobuf.g f403212t;

    /* renamed from: u */
    public com.tencent.mm.protobuf.g f403213u;

    /* renamed from: v */
    public int f403214v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kk4)) {
            return false;
        }
        kk4 kk4Var = (kk4) fVar;
        return oy0.f.a(this.BaseResponse, kk4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403199d), Integer.valueOf(kk4Var.f403199d)) && oy0.f.a(this.f403200e, kk4Var.f403200e) && oy0.f.a(this.f403201f, kk4Var.f403201f) && oy0.f.a(Float.valueOf(this.f403202g), Float.valueOf(kk4Var.f403202g)) && oy0.f.a(this.f403203h, kk4Var.f403203h) && oy0.f.a(this.f403204i, kk4Var.f403204i) && oy0.f.a(this.f403205m, kk4Var.f403205m) && oy0.f.a(Boolean.valueOf(this.f403206n), Boolean.valueOf(kk4Var.f403206n)) && oy0.f.a(this.f403207o, kk4Var.f403207o) && oy0.f.a(this.f403208p, kk4Var.f403208p) && oy0.f.a(Integer.valueOf(this.f403209q), Integer.valueOf(kk4Var.f403209q)) && oy0.f.a(Float.valueOf(this.f403210r), Float.valueOf(kk4Var.f403210r)) && oy0.f.a(this.f403211s, kk4Var.f403211s) && oy0.f.a(this.f403212t, kk4Var.f403212t) && oy0.f.a(this.f403213u, kk4Var.f403213u) && oy0.f.a(Integer.valueOf(this.f403214v), Integer.valueOf(kk4Var.f403214v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403200e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f403199d);
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f403201f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.d(5, this.f403202g);
            String str = this.f403203h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f403204i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f403205m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.a(9, this.f403206n);
            com.tencent.mm.protobuf.g gVar2 = this.f403207o;
            if (gVar2 != null) {
                aVar.b(10, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f403208p;
            if (gVar3 != null) {
                aVar.b(11, gVar3);
            }
            aVar.e(12, this.f403209q);
            aVar.d(13, this.f403210r);
            com.tencent.mm.protobuf.g gVar4 = this.f403211s;
            if (gVar4 != null) {
                aVar.b(14, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f403212t;
            if (gVar5 != null) {
                aVar.b(15, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f403213u;
            if (gVar6 != null) {
                aVar.b(16, gVar6);
            }
            aVar.e(17, this.f403214v);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f403199d) + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar7 = this.f403201f;
            if (gVar7 != null) {
                i17 += gl5.a.b(4, gVar7);
            }
            int iD = i17 + gl5.a.d(5, this.f403202g);
            String str4 = this.f403203h;
            if (str4 != null) {
                iD += gl5.a.j(6, str4);
            }
            String str5 = this.f403204i;
            if (str5 != null) {
                iD += gl5.a.j(7, str5);
            }
            String str6 = this.f403205m;
            if (str6 != null) {
                iD += gl5.a.j(8, str6);
            }
            int iA = iD + gl5.a.a(9, this.f403206n);
            com.tencent.mm.protobuf.g gVar8 = this.f403207o;
            if (gVar8 != null) {
                iA += gl5.a.b(10, gVar8);
            }
            com.tencent.mm.protobuf.g gVar9 = this.f403208p;
            if (gVar9 != null) {
                iA += gl5.a.b(11, gVar9);
            }
            int iE = iA + gl5.a.e(12, this.f403209q) + gl5.a.d(13, this.f403210r);
            com.tencent.mm.protobuf.g gVar10 = this.f403211s;
            if (gVar10 != null) {
                iE += gl5.a.b(14, gVar10);
            }
            com.tencent.mm.protobuf.g gVar11 = this.f403212t;
            if (gVar11 != null) {
                iE += gl5.a.b(15, gVar11);
            }
            com.tencent.mm.protobuf.g gVar12 = this.f403213u;
            if (gVar12 != null) {
                iE += gl5.a.b(16, gVar12);
            }
            return iE + gl5.a.e(17, this.f403214v);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        kk4 kk4Var = (kk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    kk4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                kk4Var.f403199d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    tc6 tc6Var = new tc6();
                    if (bArr3 != null && bArr3.length > 0) {
                        tc6Var.parseFrom(bArr3);
                    }
                    kk4Var.f403200e.add(tc6Var);
                }
                return 0;
            case 4:
                kk4Var.f403201f = aVar3.d(iIntValue);
                return 0;
            case 5:
                kk4Var.f403202g = aVar3.f(iIntValue);
                return 0;
            case 6:
                kk4Var.f403203h = aVar3.k(iIntValue);
                return 0;
            case 7:
                kk4Var.f403204i = aVar3.k(iIntValue);
                return 0;
            case 8:
                kk4Var.f403205m = aVar3.k(iIntValue);
                return 0;
            case 9:
                kk4Var.f403206n = aVar3.c(iIntValue);
                return 0;
            case 10:
                kk4Var.f403207o = aVar3.d(iIntValue);
                return 0;
            case 11:
                kk4Var.f403208p = aVar3.d(iIntValue);
                return 0;
            case 12:
                kk4Var.f403209q = aVar3.g(iIntValue);
                return 0;
            case 13:
                kk4Var.f403210r = aVar3.f(iIntValue);
                return 0;
            case 14:
                kk4Var.f403211s = aVar3.d(iIntValue);
                return 0;
            case 15:
                kk4Var.f403212t = aVar3.d(iIntValue);
                return 0;
            case 16:
                kk4Var.f403213u = aVar3.d(iIntValue);
                return 0;
            case 17:
                kk4Var.f403214v = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
