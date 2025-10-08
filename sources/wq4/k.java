package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402783d;

    /* renamed from: e, reason: collision with root package name */
    public int f402784e;

    /* renamed from: f, reason: collision with root package name */
    public String f402785f;

    /* renamed from: g, reason: collision with root package name */
    public r1 f402786g;

    /* renamed from: h, reason: collision with root package name */
    public long f402787h;

    /* renamed from: i, reason: collision with root package name */
    public String f402788i;

    /* renamed from: m, reason: collision with root package name */
    public String f402789m;

    /* renamed from: n, reason: collision with root package name */
    public String f402790n;

    /* renamed from: o, reason: collision with root package name */
    public String f402791o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f402792p;

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f402793q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.BaseRequest, kVar.BaseRequest) && oy0.f.a(this.f402783d, kVar.f402783d) && oy0.f.a(Integer.valueOf(this.f402784e), Integer.valueOf(kVar.f402784e)) && oy0.f.a(this.f402785f, kVar.f402785f) && oy0.f.a(this.f402786g, kVar.f402786g) && oy0.f.a(Long.valueOf(this.f402787h), Long.valueOf(kVar.f402787h)) && oy0.f.a(this.f402788i, kVar.f402788i) && oy0.f.a(this.f402789m, kVar.f402789m) && oy0.f.a(this.f402790n, kVar.f402790n) && oy0.f.a(this.f402791o, kVar.f402791o) && oy0.f.a(Boolean.valueOf(this.f402792p), Boolean.valueOf(kVar.f402792p)) && oy0.f.a(this.f402793q, kVar.f402793q);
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
            String str = this.f402783d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402784e);
            String str2 = this.f402785f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            r1 r1Var = this.f402786g;
            if (r1Var != null) {
                aVar.i(5, r1Var.computeSize());
                this.f402786g.writeFields(aVar);
            }
            aVar.h(6, this.f402787h);
            String str3 = this.f402788i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f402789m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f402790n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f402791o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            aVar.a(11, this.f402792p);
            aVar.g(12, 8, this.f402793q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f402783d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            int iE = i17 + gl5.a.e(3, this.f402784e);
            String str8 = this.f402785f;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            r1 r1Var2 = this.f402786g;
            if (r1Var2 != null) {
                iE += gl5.a.i(5, r1Var2.computeSize());
            }
            int iH = iE + gl5.a.h(6, this.f402787h);
            String str9 = this.f402788i;
            if (str9 != null) {
                iH += gl5.a.j(7, str9);
            }
            String str10 = this.f402789m;
            if (str10 != null) {
                iH += gl5.a.j(8, str10);
            }
            String str11 = this.f402790n;
            if (str11 != null) {
                iH += gl5.a.j(9, str11);
            }
            String str12 = this.f402791o;
            if (str12 != null) {
                iH += gl5.a.j(10, str12);
            }
            return iH + gl5.a.a(11, this.f402792p) + gl5.a.g(12, 8, this.f402793q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f402793q.clear();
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
        k kVar = (k) objArr[1];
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
                    kVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kVar.f402783d = aVar3.k(iIntValue);
                return 0;
            case 3:
                kVar.f402784e = aVar3.g(iIntValue);
                return 0;
            case 4:
                kVar.f402785f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr3 != null && bArr3.length > 0) {
                        r1Var3.parseFrom(bArr3);
                    }
                    kVar.f402786g = r1Var3;
                }
                return 0;
            case 6:
                kVar.f402787h = aVar3.i(iIntValue);
                return 0;
            case 7:
                kVar.f402788i = aVar3.k(iIntValue);
                return 0;
            case 8:
                kVar.f402789m = aVar3.k(iIntValue);
                return 0;
            case 9:
                kVar.f402790n = aVar3.k(iIntValue);
                return 0;
            case 10:
                kVar.f402791o = aVar3.k(iIntValue);
                return 0;
            case 11:
                kVar.f402792p = aVar3.c(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    cz5 cz5Var = new cz5();
                    if (bArr4 != null && bArr4.length > 0) {
                        cz5Var.parseFrom(bArr4);
                    }
                    kVar.f402793q.add(cz5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
