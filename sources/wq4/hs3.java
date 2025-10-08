package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hs3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public fr3 f400994d;

    /* renamed from: e, reason: collision with root package name */
    public String f400995e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400996f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f400997g;

    /* renamed from: h, reason: collision with root package name */
    public String f400998h;

    /* renamed from: i, reason: collision with root package name */
    public String f400999i;

    /* renamed from: m, reason: collision with root package name */
    public String f401000m;

    /* renamed from: n, reason: collision with root package name */
    public String f401001n;

    /* renamed from: o, reason: collision with root package name */
    public int f401002o;

    /* renamed from: p, reason: collision with root package name */
    public String f401003p;

    /* renamed from: q, reason: collision with root package name */
    public String f401004q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hs3)) {
            return false;
        }
        hs3 hs3Var = (hs3) fVar;
        return oy0.f.a(this.BaseResponse, hs3Var.BaseResponse) && oy0.f.a(this.f400994d, hs3Var.f400994d) && oy0.f.a(this.f400995e, hs3Var.f400995e) && oy0.f.a(this.f400996f, hs3Var.f400996f) && oy0.f.a(this.f400997g, hs3Var.f400997g) && oy0.f.a(this.f400998h, hs3Var.f400998h) && oy0.f.a(this.f400999i, hs3Var.f400999i) && oy0.f.a(this.f401000m, hs3Var.f401000m) && oy0.f.a(this.f401001n, hs3Var.f401001n) && oy0.f.a(Integer.valueOf(this.f401002o), Integer.valueOf(hs3Var.f401002o)) && oy0.f.a(this.f401003p, hs3Var.f401003p) && oy0.f.a(this.f401004q, hs3Var.f401004q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400996f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fr3 fr3Var = this.f400994d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f400994d.writeFields(aVar);
            }
            String str = this.f400995e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            String str2 = this.f400997g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f400998h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f400999i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f401000m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f401001n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.e(10, this.f401002o);
            String str7 = this.f401003p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f401004q;
            if (str8 == null) {
                return 0;
            }
            aVar.j(12, str8);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            fr3 fr3Var2 = this.f400994d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            String str9 = this.f400995e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            String str10 = this.f400997g;
            if (str10 != null) {
                iG += gl5.a.j(5, str10);
            }
            String str11 = this.f400998h;
            if (str11 != null) {
                iG += gl5.a.j(6, str11);
            }
            String str12 = this.f400999i;
            if (str12 != null) {
                iG += gl5.a.j(7, str12);
            }
            String str13 = this.f401000m;
            if (str13 != null) {
                iG += gl5.a.j(8, str13);
            }
            String str14 = this.f401001n;
            if (str14 != null) {
                iG += gl5.a.j(9, str14);
            }
            int iE = iG + gl5.a.e(10, this.f401002o);
            String str15 = this.f401003p;
            if (str15 != null) {
                iE += gl5.a.j(11, str15);
            }
            String str16 = this.f401004q;
            return str16 != null ? iE + gl5.a.j(12, str16) : iE;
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
        hs3 hs3Var = (hs3) objArr[1];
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
                    hs3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fr3 fr3Var3 = new fr3();
                    if (bArr3 != null && bArr3.length > 0) {
                        fr3Var3.parseFrom(bArr3);
                    }
                    hs3Var.f400994d = fr3Var3;
                }
                return 0;
            case 3:
                hs3Var.f400995e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    vi5 vi5Var = new vi5();
                    if (bArr4 != null && bArr4.length > 0) {
                        vi5Var.parseFrom(bArr4);
                    }
                    hs3Var.f400996f.add(vi5Var);
                }
                return 0;
            case 5:
                hs3Var.f400997g = aVar3.k(iIntValue);
                return 0;
            case 6:
                hs3Var.f400998h = aVar3.k(iIntValue);
                return 0;
            case 7:
                hs3Var.f400999i = aVar3.k(iIntValue);
                return 0;
            case 8:
                hs3Var.f401000m = aVar3.k(iIntValue);
                return 0;
            case 9:
                hs3Var.f401001n = aVar3.k(iIntValue);
                return 0;
            case 10:
                hs3Var.f401002o = aVar3.g(iIntValue);
                return 0;
            case 11:
                hs3Var.f401003p = aVar3.k(iIntValue);
                return 0;
            case 12:
                hs3Var.f401004q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
