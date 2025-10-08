package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ul4 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public String f411736e;

    /* renamed from: f, reason: collision with root package name */
    public String f411737f;

    /* renamed from: g, reason: collision with root package name */
    public String f411738g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f411739h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f411740i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f411741m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f411743o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f411744p;

    /* renamed from: q, reason: collision with root package name */
    public int f411745q;

    /* renamed from: r, reason: collision with root package name */
    public int f411746r;

    /* renamed from: s, reason: collision with root package name */
    public String f411747s;

    /* renamed from: t, reason: collision with root package name */
    public String f411748t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f411749u;

    /* renamed from: v, reason: collision with root package name */
    public zl4 f411750v;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f411735d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f411742n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ul4)) {
            return false;
        }
        ul4 ul4Var = (ul4) fVar;
        return oy0.f.a(this.BaseResponse, ul4Var.BaseResponse) && oy0.f.a(this.f411735d, ul4Var.f411735d) && oy0.f.a(this.f411736e, ul4Var.f411736e) && oy0.f.a(this.f411737f, ul4Var.f411737f) && oy0.f.a(this.f411738g, ul4Var.f411738g) && oy0.f.a(Boolean.valueOf(this.f411739h), Boolean.valueOf(ul4Var.f411739h)) && oy0.f.a(Boolean.valueOf(this.f411740i), Boolean.valueOf(ul4Var.f411740i)) && oy0.f.a(Boolean.valueOf(this.f411741m), Boolean.valueOf(ul4Var.f411741m)) && oy0.f.a(this.f411742n, ul4Var.f411742n) && oy0.f.a(Boolean.valueOf(this.f411743o), Boolean.valueOf(ul4Var.f411743o)) && oy0.f.a(Boolean.valueOf(this.f411744p), Boolean.valueOf(ul4Var.f411744p)) && oy0.f.a(Integer.valueOf(this.f411745q), Integer.valueOf(ul4Var.f411745q)) && oy0.f.a(Integer.valueOf(this.f411746r), Integer.valueOf(ul4Var.f411746r)) && oy0.f.a(this.f411747s, ul4Var.f411747s) && oy0.f.a(this.f411748t, ul4Var.f411748t) && oy0.f.a(Boolean.valueOf(this.f411749u), Boolean.valueOf(ul4Var.f411749u)) && oy0.f.a(this.f411750v, ul4Var.f411750v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411742n;
        LinkedList linkedList2 = this.f411735d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            String str = this.f411736e;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f411737f;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f411738g;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.a(8, this.f411739h);
            aVar.a(9, this.f411740i);
            aVar.a(10, this.f411741m);
            aVar.g(11, 8, linkedList);
            aVar.a(12, this.f411743o);
            aVar.a(13, this.f411744p);
            aVar.e(14, this.f411745q);
            aVar.e(15, this.f411746r);
            String str4 = this.f411747s;
            if (str4 != null) {
                aVar.j(16, str4);
            }
            String str5 = this.f411748t;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            aVar.a(18, this.f411749u);
            zl4 zl4Var = this.f411750v;
            if (zl4Var != null) {
                aVar.i(19, zl4Var.computeSize());
                this.f411750v.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(3, 8, linkedList2);
            String str6 = this.f411736e;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f411737f;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f411738g;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            int iA = i17 + gl5.a.a(8, this.f411739h) + gl5.a.a(9, this.f411740i) + gl5.a.a(10, this.f411741m) + gl5.a.g(11, 8, linkedList) + gl5.a.a(12, this.f411743o) + gl5.a.a(13, this.f411744p) + gl5.a.e(14, this.f411745q) + gl5.a.e(15, this.f411746r);
            String str9 = this.f411747s;
            if (str9 != null) {
                iA += gl5.a.j(16, str9);
            }
            String str10 = this.f411748t;
            if (str10 != null) {
                iA += gl5.a.j(17, str10);
            }
            int iA2 = iA + gl5.a.a(18, this.f411749u);
            zl4 zl4Var2 = this.f411750v;
            return zl4Var2 != null ? iA2 + gl5.a.i(19, zl4Var2.computeSize()) : iA2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        ul4 ul4Var = (ul4) objArr[1];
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
                    ul4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
            case 7:
            default:
                return -1;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yl4 yl4Var = new yl4();
                    if (bArr3 != null && bArr3.length > 0) {
                        yl4Var.parseFrom(bArr3);
                    }
                    ul4Var.f411735d.add(yl4Var);
                }
                return 0;
            case 4:
                ul4Var.f411736e = aVar3.k(iIntValue);
                return 0;
            case 5:
                ul4Var.f411737f = aVar3.k(iIntValue);
                return 0;
            case 6:
                ul4Var.f411738g = aVar3.k(iIntValue);
                return 0;
            case 8:
                ul4Var.f411739h = aVar3.c(iIntValue);
                return 0;
            case 9:
                ul4Var.f411740i = aVar3.c(iIntValue);
                return 0;
            case 10:
                ul4Var.f411741m = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    vl4 vl4Var = new vl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        vl4Var.parseFrom(bArr4);
                    }
                    ul4Var.f411742n.add(vl4Var);
                }
                return 0;
            case 12:
                ul4Var.f411743o = aVar3.c(iIntValue);
                return 0;
            case 13:
                ul4Var.f411744p = aVar3.c(iIntValue);
                return 0;
            case 14:
                ul4Var.f411745q = aVar3.g(iIntValue);
                return 0;
            case 15:
                ul4Var.f411746r = aVar3.g(iIntValue);
                return 0;
            case 16:
                ul4Var.f411747s = aVar3.k(iIntValue);
                return 0;
            case 17:
                ul4Var.f411748t = aVar3.k(iIntValue);
                return 0;
            case 18:
                ul4Var.f411749u = aVar3.c(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    zl4 zl4Var3 = new zl4();
                    if (bArr5 != null && bArr5.length > 0) {
                        zl4Var3.parseFrom(bArr5);
                    }
                    ul4Var.f411750v = zl4Var3;
                }
                return 0;
        }
    }
}
