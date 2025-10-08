package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cn5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396592d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f396593e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f396594f;

    /* renamed from: g, reason: collision with root package name */
    public String f396595g;

    /* renamed from: h, reason: collision with root package name */
    public String f396596h;

    /* renamed from: i, reason: collision with root package name */
    public String f396597i;

    /* renamed from: m, reason: collision with root package name */
    public String f396598m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cn5)) {
            return false;
        }
        cn5 cn5Var = (cn5) fVar;
        return oy0.f.a(this.BaseRequest, cn5Var.BaseRequest) && oy0.f.a(this.f396592d, cn5Var.f396592d) && oy0.f.a(this.f396593e, cn5Var.f396593e) && oy0.f.a(this.f396594f, cn5Var.f396594f) && oy0.f.a(this.f396595g, cn5Var.f396595g) && oy0.f.a(this.f396596h, cn5Var.f396596h) && oy0.f.a(this.f396597i, cn5Var.f396597i) && oy0.f.a(this.f396598m, cn5Var.f396598m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f396592d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 2, this.f396593e);
            String str2 = this.f396594f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396595g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f396596h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f396597i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f396598m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f396592d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            int iG = i17 + gl5.a.g(3, 2, this.f396593e);
            String str8 = this.f396594f;
            if (str8 != null) {
                iG += gl5.a.j(4, str8);
            }
            String str9 = this.f396595g;
            if (str9 != null) {
                iG += gl5.a.j(5, str9);
            }
            String str10 = this.f396596h;
            if (str10 != null) {
                iG += gl5.a.j(6, str10);
            }
            String str11 = this.f396597i;
            if (str11 != null) {
                iG += gl5.a.j(7, str11);
            }
            String str12 = this.f396598m;
            return str12 != null ? iG + gl5.a.j(8, str12) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396593e.clear();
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
        cn5 cn5Var = (cn5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    cn5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cn5Var.f396592d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cn5Var.f396593e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 4:
                cn5Var.f396594f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cn5Var.f396595g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cn5Var.f396596h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cn5Var.f396597i = aVar3.k(iIntValue);
                return 0;
            case 8:
                cn5Var.f396598m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
