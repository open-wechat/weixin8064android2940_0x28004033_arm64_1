package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b10 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395226d;

    /* renamed from: e, reason: collision with root package name */
    public String f395227e;

    /* renamed from: f, reason: collision with root package name */
    public String f395228f;

    /* renamed from: g, reason: collision with root package name */
    public String f395229g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f395230h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f395231i;

    /* renamed from: m, reason: collision with root package name */
    public int f395232m;

    /* renamed from: n, reason: collision with root package name */
    public yo5 f395233n;

    /* renamed from: o, reason: collision with root package name */
    public tq5 f395234o;

    /* renamed from: p, reason: collision with root package name */
    public String f395235p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395236q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b10)) {
            return false;
        }
        b10 b10Var = (b10) fVar;
        return oy0.f.a(this.BaseRequest, b10Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395226d), Integer.valueOf(b10Var.f395226d)) && oy0.f.a(this.f395227e, b10Var.f395227e) && oy0.f.a(this.f395228f, b10Var.f395228f) && oy0.f.a(this.f395229g, b10Var.f395229g) && oy0.f.a(this.f395230h, b10Var.f395230h) && oy0.f.a(Integer.valueOf(this.f395231i), Integer.valueOf(b10Var.f395231i)) && oy0.f.a(Integer.valueOf(this.f395232m), Integer.valueOf(b10Var.f395232m)) && oy0.f.a(this.f395233n, b10Var.f395233n) && oy0.f.a(this.f395234o, b10Var.f395234o) && oy0.f.a(this.f395235p, b10Var.f395235p) && oy0.f.a(this.f395236q, b10Var.f395236q);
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
            aVar.e(2, this.f395226d);
            String str = this.f395227e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395228f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f395229g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, this.f395230h);
            aVar.e(7, this.f395231i);
            aVar.e(8, this.f395232m);
            yo5 yo5Var = this.f395233n;
            if (yo5Var != null) {
                aVar.i(9, yo5Var.computeSize());
                this.f395233n.writeFields(aVar);
            }
            tq5 tq5Var = this.f395234o;
            if (tq5Var != null) {
                aVar.i(10, tq5Var.computeSize());
                this.f395234o.writeFields(aVar);
            }
            String str4 = this.f395235p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f395236q;
            if (gVar != null) {
                aVar.b(12, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395226d);
            String str5 = this.f395227e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f395228f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f395229g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iG = i17 + gl5.a.g(6, 8, this.f395230h) + gl5.a.e(7, this.f395231i) + gl5.a.e(8, this.f395232m);
            yo5 yo5Var2 = this.f395233n;
            if (yo5Var2 != null) {
                iG += gl5.a.i(9, yo5Var2.computeSize());
            }
            tq5 tq5Var2 = this.f395234o;
            if (tq5Var2 != null) {
                iG += gl5.a.i(10, tq5Var2.computeSize());
            }
            String str8 = this.f395235p;
            if (str8 != null) {
                iG += gl5.a.j(11, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395236q;
            return gVar2 != null ? iG + gl5.a.b(12, gVar2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395230h.clear();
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
        b10 b10Var = (b10) objArr[1];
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
                    b10Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                b10Var.f395226d = aVar3.g(iIntValue);
                return 0;
            case 3:
                b10Var.f395227e = aVar3.k(iIntValue);
                return 0;
            case 4:
                b10Var.f395228f = aVar3.k(iIntValue);
                return 0;
            case 5:
                b10Var.f395229g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    a10 a10Var = new a10();
                    if (bArr3 != null && bArr3.length > 0) {
                        a10Var.parseFrom(bArr3);
                    }
                    b10Var.f395230h.add(a10Var);
                }
                return 0;
            case 7:
                b10Var.f395231i = aVar3.g(iIntValue);
                return 0;
            case 8:
                b10Var.f395232m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    yo5 yo5Var3 = new yo5();
                    if (bArr4 != null && bArr4.length > 0) {
                        yo5Var3.parseFrom(bArr4);
                    }
                    b10Var.f395233n = yo5Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    tq5 tq5Var3 = new tq5();
                    if (bArr5 != null && bArr5.length > 0) {
                        tq5Var3.parseFrom(bArr5);
                    }
                    b10Var.f395234o = tq5Var3;
                }
                return 0;
            case 11:
                b10Var.f395235p = aVar3.k(iIntValue);
                return 0;
            case 12:
                b10Var.f395236q = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
