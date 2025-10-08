package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401193d;

    /* renamed from: e, reason: collision with root package name */
    public long f401194e;

    /* renamed from: f, reason: collision with root package name */
    public String f401195f;

    /* renamed from: h, reason: collision with root package name */
    public int f401197h;

    /* renamed from: i, reason: collision with root package name */
    public String f401198i;

    /* renamed from: m, reason: collision with root package name */
    public r1 f401199m;

    /* renamed from: n, reason: collision with root package name */
    public long f401200n;

    /* renamed from: o, reason: collision with root package name */
    public String f401201o;

    /* renamed from: p, reason: collision with root package name */
    public String f401202p;

    /* renamed from: q, reason: collision with root package name */
    public String f401203q;

    /* renamed from: r, reason: collision with root package name */
    public String f401204r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f401205s;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f401196g = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f401206t = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.BaseRequest, iVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401193d), Integer.valueOf(iVar.f401193d)) && oy0.f.a(Long.valueOf(this.f401194e), Long.valueOf(iVar.f401194e)) && oy0.f.a(this.f401195f, iVar.f401195f) && oy0.f.a(this.f401196g, iVar.f401196g) && oy0.f.a(Integer.valueOf(this.f401197h), Integer.valueOf(iVar.f401197h)) && oy0.f.a(this.f401198i, iVar.f401198i) && oy0.f.a(this.f401199m, iVar.f401199m) && oy0.f.a(Long.valueOf(this.f401200n), Long.valueOf(iVar.f401200n)) && oy0.f.a(this.f401201o, iVar.f401201o) && oy0.f.a(this.f401202p, iVar.f401202p) && oy0.f.a(this.f401203q, iVar.f401203q) && oy0.f.a(this.f401204r, iVar.f401204r) && oy0.f.a(Boolean.valueOf(this.f401205s), Boolean.valueOf(iVar.f401205s)) && oy0.f.a(this.f401206t, iVar.f401206t);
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
            aVar.e(2, this.f401193d);
            aVar.h(3, this.f401194e);
            String str = this.f401195f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 1, this.f401196g);
            aVar.e(6, this.f401197h);
            String str2 = this.f401198i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            r1 r1Var = this.f401199m;
            if (r1Var != null) {
                aVar.i(8, r1Var.computeSize());
                this.f401199m.writeFields(aVar);
            }
            aVar.h(9, this.f401200n);
            String str3 = this.f401201o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            String str4 = this.f401202p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f401203q;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f401204r;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.a(14, this.f401205s);
            aVar.g(15, 8, this.f401206t);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f401193d) + gl5.a.h(3, this.f401194e);
            String str7 = this.f401195f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iG = i17 + gl5.a.g(5, 1, this.f401196g) + gl5.a.e(6, this.f401197h);
            String str8 = this.f401198i;
            if (str8 != null) {
                iG += gl5.a.j(7, str8);
            }
            r1 r1Var2 = this.f401199m;
            if (r1Var2 != null) {
                iG += gl5.a.i(8, r1Var2.computeSize());
            }
            int iH = iG + gl5.a.h(9, this.f401200n);
            String str9 = this.f401201o;
            if (str9 != null) {
                iH += gl5.a.j(10, str9);
            }
            String str10 = this.f401202p;
            if (str10 != null) {
                iH += gl5.a.j(11, str10);
            }
            String str11 = this.f401203q;
            if (str11 != null) {
                iH += gl5.a.j(12, str11);
            }
            String str12 = this.f401204r;
            if (str12 != null) {
                iH += gl5.a.j(13, str12);
            }
            return iH + gl5.a.a(14, this.f401205s) + gl5.a.g(15, 8, this.f401206t);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401196g.clear();
            this.f401206t.clear();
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
        i iVar = (i) objArr[1];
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
                    iVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                iVar.f401193d = aVar3.g(iIntValue);
                return 0;
            case 3:
                iVar.f401194e = aVar3.i(iIntValue);
                return 0;
            case 4:
                iVar.f401195f = aVar3.k(iIntValue);
                return 0;
            case 5:
                iVar.f401196g.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                iVar.f401197h = aVar3.g(iIntValue);
                return 0;
            case 7:
                iVar.f401198i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    r1 r1Var3 = new r1();
                    if (bArr3 != null && bArr3.length > 0) {
                        r1Var3.parseFrom(bArr3);
                    }
                    iVar.f401199m = r1Var3;
                }
                return 0;
            case 9:
                iVar.f401200n = aVar3.i(iIntValue);
                return 0;
            case 10:
                iVar.f401201o = aVar3.k(iIntValue);
                return 0;
            case 11:
                iVar.f401202p = aVar3.k(iIntValue);
                return 0;
            case 12:
                iVar.f401203q = aVar3.k(iIntValue);
                return 0;
            case 13:
                iVar.f401204r = aVar3.k(iIntValue);
                return 0;
            case 14:
                iVar.f401205s = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    cz5 cz5Var = new cz5();
                    if (bArr4 != null && bArr4.length > 0) {
                        cz5Var.parseFrom(bArr4);
                    }
                    iVar.f401206t.add(cz5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
