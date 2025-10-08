package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403668d;

    /* renamed from: e, reason: collision with root package name */
    public String f403669e;

    /* renamed from: f, reason: collision with root package name */
    public String f403670f;

    /* renamed from: g, reason: collision with root package name */
    public String f403671g;

    /* renamed from: h, reason: collision with root package name */
    public String f403672h;

    /* renamed from: i, reason: collision with root package name */
    public String f403673i;

    /* renamed from: m, reason: collision with root package name */
    public String f403674m;

    /* renamed from: n, reason: collision with root package name */
    public String f403675n;

    /* renamed from: o, reason: collision with root package name */
    public String f403676o;

    /* renamed from: p, reason: collision with root package name */
    public e47 f403677p;

    /* renamed from: q, reason: collision with root package name */
    public String f403678q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) fVar;
        return oy0.f.a(this.f403668d, l2Var.f403668d) && oy0.f.a(this.f403669e, l2Var.f403669e) && oy0.f.a(this.f403670f, l2Var.f403670f) && oy0.f.a(this.f403671g, l2Var.f403671g) && oy0.f.a(this.f403672h, l2Var.f403672h) && oy0.f.a(this.f403673i, l2Var.f403673i) && oy0.f.a(this.f403674m, l2Var.f403674m) && oy0.f.a(this.f403675n, l2Var.f403675n) && oy0.f.a(this.f403676o, l2Var.f403676o) && oy0.f.a(this.f403677p, l2Var.f403677p) && oy0.f.a(this.f403678q, l2Var.f403678q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403668d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403669e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403670f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403671g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403672h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f403673i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f403674m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f403675n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f403676o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            e47 e47Var = this.f403677p;
            if (e47Var != null) {
                aVar.i(10, e47Var.computeSize());
                this.f403677p.writeFields(aVar);
            }
            String str10 = this.f403678q;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f403668d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f403669e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f403670f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f403671g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f403672h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f403673i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f403674m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            String str18 = this.f403675n;
            if (str18 != null) {
                iJ += gl5.a.j(8, str18);
            }
            String str19 = this.f403676o;
            if (str19 != null) {
                iJ += gl5.a.j(9, str19);
            }
            e47 e47Var2 = this.f403677p;
            if (e47Var2 != null) {
                iJ += gl5.a.i(10, e47Var2.computeSize());
            }
            String str20 = this.f403678q;
            return str20 != null ? iJ + gl5.a.j(11, str20) : iJ;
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
        l2 l2Var = (l2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l2Var.f403668d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l2Var.f403669e = aVar3.k(iIntValue);
                return 0;
            case 3:
                l2Var.f403670f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l2Var.f403671g = aVar3.k(iIntValue);
                return 0;
            case 5:
                l2Var.f403672h = aVar3.k(iIntValue);
                return 0;
            case 6:
                l2Var.f403673i = aVar3.k(iIntValue);
                return 0;
            case 7:
                l2Var.f403674m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l2Var.f403675n = aVar3.k(iIntValue);
                return 0;
            case 9:
                l2Var.f403676o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e47 e47Var3 = new e47();
                    if (bArr != null && bArr.length > 0) {
                        e47Var3.parseFrom(bArr);
                    }
                    l2Var.f403677p = e47Var3;
                }
                return 0;
            case 11:
                l2Var.f403678q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
