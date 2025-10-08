package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gy4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400376d;

    /* renamed from: e, reason: collision with root package name */
    public String f400377e;

    /* renamed from: f, reason: collision with root package name */
    public int f400378f;

    /* renamed from: g, reason: collision with root package name */
    public x30 f400379g;

    /* renamed from: h, reason: collision with root package name */
    public fo f400380h;

    /* renamed from: i, reason: collision with root package name */
    public fo f400381i;

    /* renamed from: m, reason: collision with root package name */
    public String f400382m;

    /* renamed from: n, reason: collision with root package name */
    public String f400383n;

    /* renamed from: o, reason: collision with root package name */
    public String f400384o;

    /* renamed from: p, reason: collision with root package name */
    public String f400385p;

    /* renamed from: q, reason: collision with root package name */
    public String f400386q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gy4)) {
            return false;
        }
        gy4 gy4Var = (gy4) fVar;
        return oy0.f.a(this.f400376d, gy4Var.f400376d) && oy0.f.a(this.f400377e, gy4Var.f400377e) && oy0.f.a(Integer.valueOf(this.f400378f), Integer.valueOf(gy4Var.f400378f)) && oy0.f.a(this.f400379g, gy4Var.f400379g) && oy0.f.a(this.f400380h, gy4Var.f400380h) && oy0.f.a(this.f400381i, gy4Var.f400381i) && oy0.f.a(this.f400382m, gy4Var.f400382m) && oy0.f.a(this.f400383n, gy4Var.f400383n) && oy0.f.a(this.f400384o, gy4Var.f400384o) && oy0.f.a(this.f400385p, gy4Var.f400385p) && oy0.f.a(this.f400386q, gy4Var.f400386q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400376d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400377e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f400378f);
            x30 x30Var = this.f400379g;
            if (x30Var != null) {
                aVar.i(4, x30Var.computeSize());
                this.f400379g.writeFields(aVar);
            }
            fo foVar = this.f400380h;
            if (foVar != null) {
                aVar.i(5, foVar.computeSize());
                this.f400380h.writeFields(aVar);
            }
            fo foVar2 = this.f400381i;
            if (foVar2 != null) {
                aVar.i(6, foVar2.computeSize());
                this.f400381i.writeFields(aVar);
            }
            String str3 = this.f400382m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f400383n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f400384o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f400385p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f400386q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f400376d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f400377e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f400378f);
            x30 x30Var2 = this.f400379g;
            if (x30Var2 != null) {
                iE += gl5.a.i(4, x30Var2.computeSize());
            }
            fo foVar3 = this.f400380h;
            if (foVar3 != null) {
                iE += gl5.a.i(5, foVar3.computeSize());
            }
            fo foVar4 = this.f400381i;
            if (foVar4 != null) {
                iE += gl5.a.i(6, foVar4.computeSize());
            }
            String str10 = this.f400382m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f400383n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f400384o;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            String str13 = this.f400385p;
            if (str13 != null) {
                iE += gl5.a.j(10, str13);
            }
            String str14 = this.f400386q;
            return str14 != null ? iE + gl5.a.j(11, str14) : iE;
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
        gy4 gy4Var = (gy4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gy4Var.f400376d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gy4Var.f400377e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gy4Var.f400378f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x30 x30Var3 = new x30();
                    if (bArr != null && bArr.length > 0) {
                        x30Var3.parseFrom(bArr);
                    }
                    gy4Var.f400379g = x30Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fo foVar5 = new fo();
                    if (bArr2 != null && bArr2.length > 0) {
                        foVar5.parseFrom(bArr2);
                    }
                    gy4Var.f400380h = foVar5;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fo foVar6 = new fo();
                    if (bArr3 != null && bArr3.length > 0) {
                        foVar6.parseFrom(bArr3);
                    }
                    gy4Var.f400381i = foVar6;
                }
                return 0;
            case 7:
                gy4Var.f400382m = aVar3.k(iIntValue);
                return 0;
            case 8:
                gy4Var.f400383n = aVar3.k(iIntValue);
                return 0;
            case 9:
                gy4Var.f400384o = aVar3.k(iIntValue);
                return 0;
            case 10:
                gy4Var.f400385p = aVar3.k(iIntValue);
                return 0;
            case 11:
                gy4Var.f400386q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
