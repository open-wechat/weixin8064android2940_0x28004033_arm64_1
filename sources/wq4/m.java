package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class m extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404541d;

    /* renamed from: e, reason: collision with root package name */
    public long f404542e;

    /* renamed from: g, reason: collision with root package name */
    public int f404544g;

    /* renamed from: h, reason: collision with root package name */
    public String f404545h;

    /* renamed from: i, reason: collision with root package name */
    public r1 f404546i;

    /* renamed from: m, reason: collision with root package name */
    public long f404547m;

    /* renamed from: n, reason: collision with root package name */
    public String f404548n;

    /* renamed from: o, reason: collision with root package name */
    public String f404549o;

    /* renamed from: p, reason: collision with root package name */
    public String f404550p;

    /* renamed from: q, reason: collision with root package name */
    public String f404551q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f404552r;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f404543f = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f404553s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.BaseRequest, mVar.BaseRequest) && oy0.f.a(this.f404541d, mVar.f404541d) && oy0.f.a(Long.valueOf(this.f404542e), Long.valueOf(mVar.f404542e)) && oy0.f.a(this.f404543f, mVar.f404543f) && oy0.f.a(Integer.valueOf(this.f404544g), Integer.valueOf(mVar.f404544g)) && oy0.f.a(this.f404545h, mVar.f404545h) && oy0.f.a(this.f404546i, mVar.f404546i) && oy0.f.a(Long.valueOf(this.f404547m), Long.valueOf(mVar.f404547m)) && oy0.f.a(this.f404548n, mVar.f404548n) && oy0.f.a(this.f404549o, mVar.f404549o) && oy0.f.a(this.f404550p, mVar.f404550p) && oy0.f.a(this.f404551q, mVar.f404551q) && oy0.f.a(Boolean.valueOf(this.f404552r), Boolean.valueOf(mVar.f404552r)) && oy0.f.a(this.f404553s, mVar.f404553s);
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
            String str = this.f404541d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f404542e);
            aVar.g(5, 8, this.f404543f);
            aVar.e(7, this.f404544g);
            String str2 = this.f404545h;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            r1 r1Var = this.f404546i;
            if (r1Var != null) {
                aVar.i(9, r1Var.computeSize());
                this.f404546i.writeFields(aVar);
            }
            aVar.h(10, this.f404547m);
            String str3 = this.f404548n;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f404549o;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f404550p;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f404551q;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            aVar.a(15, this.f404552r);
            aVar.g(16, 8, this.f404553s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str7 = this.f404541d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            int iH = i17 + gl5.a.h(3, this.f404542e) + gl5.a.g(5, 8, this.f404543f) + gl5.a.e(7, this.f404544g);
            String str8 = this.f404545h;
            if (str8 != null) {
                iH += gl5.a.j(8, str8);
            }
            r1 r1Var2 = this.f404546i;
            if (r1Var2 != null) {
                iH += gl5.a.i(9, r1Var2.computeSize());
            }
            int iH2 = iH + gl5.a.h(10, this.f404547m);
            String str9 = this.f404548n;
            if (str9 != null) {
                iH2 += gl5.a.j(11, str9);
            }
            String str10 = this.f404549o;
            if (str10 != null) {
                iH2 += gl5.a.j(12, str10);
            }
            String str11 = this.f404550p;
            if (str11 != null) {
                iH2 += gl5.a.j(13, str11);
            }
            String str12 = this.f404551q;
            if (str12 != null) {
                iH2 += gl5.a.j(14, str12);
            }
            return iH2 + gl5.a.a(15, this.f404552r) + gl5.a.g(16, 8, this.f404553s);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404543f.clear();
            this.f404553s.clear();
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
        m mVar = (m) objArr[1];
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
                    mVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                mVar.f404541d = aVar3.k(iIntValue);
                return 0;
            case 3:
                mVar.f404542e = aVar3.i(iIntValue);
                return 0;
            case 4:
            case 6:
            default:
                return -1;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o oVar = new o();
                    if (bArr3 != null && bArr3.length > 0) {
                        oVar.parseFrom(bArr3);
                    }
                    mVar.f404543f.add(oVar);
                }
                return 0;
            case 7:
                mVar.f404544g = aVar3.g(iIntValue);
                return 0;
            case 8:
                mVar.f404545h = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    r1 r1Var3 = new r1();
                    if (bArr4 != null && bArr4.length > 0) {
                        r1Var3.parseFrom(bArr4);
                    }
                    mVar.f404546i = r1Var3;
                }
                return 0;
            case 10:
                mVar.f404547m = aVar3.i(iIntValue);
                return 0;
            case 11:
                mVar.f404548n = aVar3.k(iIntValue);
                return 0;
            case 12:
                mVar.f404549o = aVar3.k(iIntValue);
                return 0;
            case 13:
                mVar.f404550p = aVar3.k(iIntValue);
                return 0;
            case 14:
                mVar.f404551q = aVar3.k(iIntValue);
                return 0;
            case 15:
                mVar.f404552r = aVar3.c(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    cz5 cz5Var = new cz5();
                    if (bArr5 != null && bArr5.length > 0) {
                        cz5Var.parseFrom(bArr5);
                    }
                    mVar.f404553s.add(cz5Var);
                }
                return 0;
        }
    }
}
