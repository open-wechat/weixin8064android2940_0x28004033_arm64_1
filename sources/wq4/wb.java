package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class wb extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413258d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f413259e;

    /* renamed from: f, reason: collision with root package name */
    public String f413260f;

    /* renamed from: g, reason: collision with root package name */
    public String f413261g;

    /* renamed from: h, reason: collision with root package name */
    public String f413262h;

    /* renamed from: i, reason: collision with root package name */
    public String f413263i;

    /* renamed from: m, reason: collision with root package name */
    public String f413264m;

    /* renamed from: n, reason: collision with root package name */
    public String f413265n;

    /* renamed from: o, reason: collision with root package name */
    public String f413266o;

    /* renamed from: p, reason: collision with root package name */
    public int f413267p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f413268q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) fVar;
        return oy0.f.a(this.BaseRequest, wbVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f413258d), Integer.valueOf(wbVar.f413258d)) && oy0.f.a(this.f413259e, wbVar.f413259e) && oy0.f.a(this.f413260f, wbVar.f413260f) && oy0.f.a(this.f413261g, wbVar.f413261g) && oy0.f.a(this.f413262h, wbVar.f413262h) && oy0.f.a(this.f413263i, wbVar.f413263i) && oy0.f.a(this.f413264m, wbVar.f413264m) && oy0.f.a(this.f413265n, wbVar.f413265n) && oy0.f.a(this.f413266o, wbVar.f413266o) && oy0.f.a(Integer.valueOf(this.f413267p), Integer.valueOf(wbVar.f413267p)) && oy0.f.a(this.f413268q, wbVar.f413268q);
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
            aVar.e(2, this.f413258d);
            nh5 nh5Var = this.f413259e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f413259e.writeFields(aVar);
            }
            String str = this.f413260f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f413261g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f413262h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f413263i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f413264m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f413265n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f413266o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f413267p);
            nh5 nh5Var2 = this.f413268q;
            if (nh5Var2 != null) {
                aVar.i(12, nh5Var2.computeSize());
                this.f413268q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413258d);
            nh5 nh5Var3 = this.f413259e;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(3, nh5Var3.computeSize());
            }
            String str8 = this.f413260f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f413261g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f413262h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            String str11 = this.f413263i;
            if (str11 != null) {
                i17 += gl5.a.j(7, str11);
            }
            String str12 = this.f413264m;
            if (str12 != null) {
                i17 += gl5.a.j(8, str12);
            }
            String str13 = this.f413265n;
            if (str13 != null) {
                i17 += gl5.a.j(9, str13);
            }
            String str14 = this.f413266o;
            if (str14 != null) {
                i17 += gl5.a.j(10, str14);
            }
            int iE = i17 + gl5.a.e(11, this.f413267p);
            nh5 nh5Var4 = this.f413268q;
            return nh5Var4 != null ? iE + gl5.a.i(12, nh5Var4.computeSize()) : iE;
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
        wb wbVar = (wb) objArr[1];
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
                    wbVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wbVar.f413258d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    wbVar.f413259e = nh5Var5;
                }
                return 0;
            case 4:
                wbVar.f413260f = aVar3.k(iIntValue);
                return 0;
            case 5:
                wbVar.f413261g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wbVar.f413262h = aVar3.k(iIntValue);
                return 0;
            case 7:
                wbVar.f413263i = aVar3.k(iIntValue);
                return 0;
            case 8:
                wbVar.f413264m = aVar3.k(iIntValue);
                return 0;
            case 9:
                wbVar.f413265n = aVar3.k(iIntValue);
                return 0;
            case 10:
                wbVar.f413266o = aVar3.k(iIntValue);
                return 0;
            case 11:
                wbVar.f413267p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    wbVar.f413268q = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
