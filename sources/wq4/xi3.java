package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xi3 extends df5 {

    /* renamed from: d */
    public int f414341d;

    /* renamed from: e */
    public String f414342e;

    /* renamed from: f */
    public int f414343f;

    /* renamed from: g */
    public String f414344g;

    /* renamed from: h */
    public int f414345h;

    /* renamed from: i */
    public int f414346i;

    /* renamed from: m */
    public String f414347m;

    /* renamed from: n */
    public yr4 f414348n;

    /* renamed from: o */
    public final LinkedList f414349o = new LinkedList();

    /* renamed from: p */
    public int f414350p;

    /* renamed from: q */
    public String f414351q;

    /* renamed from: r */
    public String f414352r;

    /* renamed from: s */
    public boolean f414353s;

    /* renamed from: t */
    public boolean f414354t;

    /* renamed from: u */
    public int f414355u;

    /* renamed from: v */
    public u20 f414356v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xi3)) {
            return false;
        }
        xi3 xi3Var = (xi3) fVar;
        return oy0.f.a(this.BaseRequest, xi3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f414341d), Integer.valueOf(xi3Var.f414341d)) && oy0.f.a(this.f414342e, xi3Var.f414342e) && oy0.f.a(Integer.valueOf(this.f414343f), Integer.valueOf(xi3Var.f414343f)) && oy0.f.a(this.f414344g, xi3Var.f414344g) && oy0.f.a(Integer.valueOf(this.f414345h), Integer.valueOf(xi3Var.f414345h)) && oy0.f.a(Integer.valueOf(this.f414346i), Integer.valueOf(xi3Var.f414346i)) && oy0.f.a(this.f414347m, xi3Var.f414347m) && oy0.f.a(this.f414348n, xi3Var.f414348n) && oy0.f.a(this.f414349o, xi3Var.f414349o) && oy0.f.a(Integer.valueOf(this.f414350p), Integer.valueOf(xi3Var.f414350p)) && oy0.f.a(this.f414351q, xi3Var.f414351q) && oy0.f.a(this.f414352r, xi3Var.f414352r) && oy0.f.a(Boolean.valueOf(this.f414353s), Boolean.valueOf(xi3Var.f414353s)) && oy0.f.a(Boolean.valueOf(this.f414354t), Boolean.valueOf(xi3Var.f414354t)) && oy0.f.a(Integer.valueOf(this.f414355u), Integer.valueOf(xi3Var.f414355u)) && oy0.f.a(this.f414356v, xi3Var.f414356v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414349o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f414341d);
            String str = this.f414342e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f414343f);
            String str2 = this.f414344g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f414345h);
            aVar.e(7, this.f414346i);
            String str3 = this.f414347m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            yr4 yr4Var = this.f414348n;
            if (yr4Var != null) {
                aVar.i(10, yr4Var.computeSize());
                this.f414348n.writeFields(aVar);
            }
            aVar.g(12, 8, linkedList);
            aVar.e(13, this.f414350p);
            String str4 = this.f414351q;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            String str5 = this.f414352r;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            aVar.a(16, this.f414353s);
            aVar.a(17, this.f414354t);
            aVar.e(18, this.f414355u);
            u20 u20Var = this.f414356v;
            if (u20Var != null) {
                aVar.i(19, u20Var.computeSize());
                this.f414356v.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f414341d);
            String str6 = this.f414342e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f414343f);
            String str7 = this.f414344g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f414345h) + gl5.a.e(7, this.f414346i);
            String str8 = this.f414347m;
            if (str8 != null) {
                iE2 += gl5.a.j(8, str8);
            }
            yr4 yr4Var2 = this.f414348n;
            if (yr4Var2 != null) {
                iE2 += gl5.a.i(10, yr4Var2.computeSize());
            }
            int iG = iE2 + gl5.a.g(12, 8, linkedList) + gl5.a.e(13, this.f414350p);
            String str9 = this.f414351q;
            if (str9 != null) {
                iG += gl5.a.j(14, str9);
            }
            String str10 = this.f414352r;
            if (str10 != null) {
                iG += gl5.a.j(15, str10);
            }
            int iA = iG + gl5.a.a(16, this.f414353s) + gl5.a.a(17, this.f414354t) + gl5.a.e(18, this.f414355u);
            u20 u20Var2 = this.f414356v;
            return u20Var2 != null ? iA + gl5.a.i(19, u20Var2.computeSize()) : iA;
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
        xi3 xi3Var = (xi3) objArr[1];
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
                    xi3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xi3Var.f414341d = aVar3.g(iIntValue);
                return 0;
            case 3:
                xi3Var.f414342e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xi3Var.f414343f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xi3Var.f414344g = aVar3.k(iIntValue);
                return 0;
            case 6:
                xi3Var.f414345h = aVar3.g(iIntValue);
                return 0;
            case 7:
                xi3Var.f414346i = aVar3.g(iIntValue);
                return 0;
            case 8:
                xi3Var.f414347m = aVar3.k(iIntValue);
                return 0;
            case 9:
            case 11:
            default:
                return -1;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yr4 yr4Var3 = new yr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        yr4Var3.parseFrom(bArr3);
                    }
                    xi3Var.f414348n = yr4Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    xe4 xe4Var = new xe4();
                    if (bArr4 != null && bArr4.length > 0) {
                        xe4Var.parseFrom(bArr4);
                    }
                    xi3Var.f414349o.add(xe4Var);
                }
                return 0;
            case 13:
                xi3Var.f414350p = aVar3.g(iIntValue);
                return 0;
            case 14:
                xi3Var.f414351q = aVar3.k(iIntValue);
                return 0;
            case 15:
                xi3Var.f414352r = aVar3.k(iIntValue);
                return 0;
            case 16:
                xi3Var.f414353s = aVar3.c(iIntValue);
                return 0;
            case 17:
                xi3Var.f414354t = aVar3.c(iIntValue);
                return 0;
            case 18:
                xi3Var.f414355u = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    u20 u20Var3 = new u20();
                    if (bArr5 != null && bArr5.length > 0) {
                        u20Var3.parseFrom(bArr5);
                    }
                    xi3Var.f414356v = u20Var3;
                }
                return 0;
        }
    }
}
