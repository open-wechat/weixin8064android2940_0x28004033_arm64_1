package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class su extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410165d;

    /* renamed from: e, reason: collision with root package name */
    public String f410166e;

    /* renamed from: f, reason: collision with root package name */
    public String f410167f;

    /* renamed from: g, reason: collision with root package name */
    public String f410168g;

    /* renamed from: h, reason: collision with root package name */
    public String f410169h;

    /* renamed from: i, reason: collision with root package name */
    public String f410170i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f410171m;

    /* renamed from: n, reason: collision with root package name */
    public String f410172n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f410173o;

    /* renamed from: p, reason: collision with root package name */
    public String f410174p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof su)) {
            return false;
        }
        su suVar = (su) fVar;
        return oy0.f.a(this.BaseRequest, suVar.BaseRequest) && oy0.f.a(this.f410165d, suVar.f410165d) && oy0.f.a(this.f410166e, suVar.f410166e) && oy0.f.a(this.f410167f, suVar.f410167f) && oy0.f.a(this.f410168g, suVar.f410168g) && oy0.f.a(this.f410169h, suVar.f410169h) && oy0.f.a(this.f410170i, suVar.f410170i) && oy0.f.a(this.f410171m, suVar.f410171m) && oy0.f.a(this.f410172n, suVar.f410172n) && oy0.f.a(Boolean.valueOf(this.f410173o), Boolean.valueOf(suVar.f410173o)) && oy0.f.a(this.f410174p, suVar.f410174p);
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
            String str = this.f410165d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410166e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410167f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410168g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f410169h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410170i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            com.tencent.mm.protobuf.g gVar = this.f410171m;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            String str7 = this.f410172n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.a(10, this.f410173o);
            String str8 = this.f410174p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f410165d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f410166e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f410167f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f410168g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f410169h;
            if (str13 != null) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f410170i;
            if (str14 != null) {
                i17 += gl5.a.j(7, str14);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f410171m;
            if (gVar2 != null) {
                i17 += gl5.a.b(8, gVar2);
            }
            String str15 = this.f410172n;
            if (str15 != null) {
                i17 += gl5.a.j(9, str15);
            }
            int iA = i17 + gl5.a.a(10, this.f410173o);
            String str16 = this.f410174p;
            return str16 != null ? iA + gl5.a.j(11, str16) : iA;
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
        su suVar = (su) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    suVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                suVar.f410165d = aVar3.k(iIntValue);
                return 0;
            case 3:
                suVar.f410166e = aVar3.k(iIntValue);
                return 0;
            case 4:
                suVar.f410167f = aVar3.k(iIntValue);
                return 0;
            case 5:
                suVar.f410168g = aVar3.k(iIntValue);
                return 0;
            case 6:
                suVar.f410169h = aVar3.k(iIntValue);
                return 0;
            case 7:
                suVar.f410170i = aVar3.k(iIntValue);
                return 0;
            case 8:
                suVar.f410171m = aVar3.d(iIntValue);
                return 0;
            case 9:
                suVar.f410172n = aVar3.k(iIntValue);
                return 0;
            case 10:
                suVar.f410173o = aVar3.c(iIntValue);
                return 0;
            case 11:
                suVar.f410174p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
