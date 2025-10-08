package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397082d;

    /* renamed from: f, reason: collision with root package name */
    public String f397084f;

    /* renamed from: g, reason: collision with root package name */
    public String f397085g;

    /* renamed from: h, reason: collision with root package name */
    public String f397086h;

    /* renamed from: m, reason: collision with root package name */
    public boolean f397088m;

    /* renamed from: n, reason: collision with root package name */
    public int f397089n;

    /* renamed from: o, reason: collision with root package name */
    public int f397090o;

    /* renamed from: p, reason: collision with root package name */
    public String f397091p;

    /* renamed from: q, reason: collision with root package name */
    public String f397092q;

    /* renamed from: r, reason: collision with root package name */
    public zl4 f397093r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397094s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f397095t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397096u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f397097v;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397083e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f397087i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d45)) {
            return false;
        }
        d45 d45Var = (d45) fVar;
        return oy0.f.a(this.BaseResponse, d45Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f397082d), Boolean.valueOf(d45Var.f397082d)) && oy0.f.a(this.f397083e, d45Var.f397083e) && oy0.f.a(this.f397084f, d45Var.f397084f) && oy0.f.a(this.f397085g, d45Var.f397085g) && oy0.f.a(this.f397086h, d45Var.f397086h) && oy0.f.a(this.f397087i, d45Var.f397087i) && oy0.f.a(Boolean.valueOf(this.f397088m), Boolean.valueOf(d45Var.f397088m)) && oy0.f.a(Integer.valueOf(this.f397089n), Integer.valueOf(d45Var.f397089n)) && oy0.f.a(Integer.valueOf(this.f397090o), Integer.valueOf(d45Var.f397090o)) && oy0.f.a(this.f397091p, d45Var.f397091p) && oy0.f.a(this.f397092q, d45Var.f397092q) && oy0.f.a(this.f397093r, d45Var.f397093r) && oy0.f.a(this.f397094s, d45Var.f397094s) && oy0.f.a(Boolean.valueOf(this.f397095t), Boolean.valueOf(d45Var.f397095t)) && oy0.f.a(this.f397096u, d45Var.f397096u) && oy0.f.a(Boolean.valueOf(this.f397097v), Boolean.valueOf(d45Var.f397097v));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397087i;
        LinkedList linkedList2 = this.f397083e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.a(2, this.f397082d);
            aVar.g(3, 8, linkedList2);
            String str = this.f397084f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f397085g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f397086h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.g(7, 8, linkedList);
            aVar.a(8, this.f397088m);
            aVar.e(9, this.f397089n);
            aVar.e(10, this.f397090o);
            String str4 = this.f397091p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f397092q;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            zl4 zl4Var = this.f397093r;
            if (zl4Var != null) {
                aVar.i(13, zl4Var.computeSize());
                this.f397093r.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f397094s;
            if (gVar != null) {
                aVar.b(14, gVar);
            }
            aVar.a(15, this.f397095t);
            com.tencent.mm.protobuf.g gVar2 = this.f397096u;
            if (gVar2 != null) {
                aVar.b(16, gVar2);
            }
            aVar.a(17, this.f397097v);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.a(2, this.f397082d) + gl5.a.g(3, 8, linkedList2);
            String str6 = this.f397084f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f397085g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f397086h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            int iG = i17 + gl5.a.g(7, 8, linkedList) + gl5.a.a(8, this.f397088m) + gl5.a.e(9, this.f397089n) + gl5.a.e(10, this.f397090o);
            String str9 = this.f397091p;
            if (str9 != null) {
                iG += gl5.a.j(11, str9);
            }
            String str10 = this.f397092q;
            if (str10 != null) {
                iG += gl5.a.j(12, str10);
            }
            zl4 zl4Var2 = this.f397093r;
            if (zl4Var2 != null) {
                iG += gl5.a.i(13, zl4Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f397094s;
            if (gVar3 != null) {
                iG += gl5.a.b(14, gVar3);
            }
            int iA = iG + gl5.a.a(15, this.f397095t);
            com.tencent.mm.protobuf.g gVar4 = this.f397096u;
            if (gVar4 != null) {
                iA += gl5.a.b(16, gVar4);
            }
            return iA + gl5.a.a(17, this.f397097v);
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
        d45 d45Var = (d45) objArr[1];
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
                    d45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                d45Var.f397082d = aVar3.c(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yl4 yl4Var = new yl4();
                    if (bArr3 != null && bArr3.length > 0) {
                        yl4Var.parseFrom(bArr3);
                    }
                    d45Var.f397083e.add(yl4Var);
                }
                return 0;
            case 4:
                d45Var.f397084f = aVar3.k(iIntValue);
                return 0;
            case 5:
                d45Var.f397085g = aVar3.k(iIntValue);
                return 0;
            case 6:
                d45Var.f397086h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    vl4 vl4Var = new vl4();
                    if (bArr4 != null && bArr4.length > 0) {
                        vl4Var.parseFrom(bArr4);
                    }
                    d45Var.f397087i.add(vl4Var);
                }
                return 0;
            case 8:
                d45Var.f397088m = aVar3.c(iIntValue);
                return 0;
            case 9:
                d45Var.f397089n = aVar3.g(iIntValue);
                return 0;
            case 10:
                d45Var.f397090o = aVar3.g(iIntValue);
                return 0;
            case 11:
                d45Var.f397091p = aVar3.k(iIntValue);
                return 0;
            case 12:
                d45Var.f397092q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    zl4 zl4Var3 = new zl4();
                    if (bArr5 != null && bArr5.length > 0) {
                        zl4Var3.parseFrom(bArr5);
                    }
                    d45Var.f397093r = zl4Var3;
                }
                return 0;
            case 14:
                d45Var.f397094s = aVar3.d(iIntValue);
                return 0;
            case 15:
                d45Var.f397095t = aVar3.c(iIntValue);
                return 0;
            case 16:
                d45Var.f397096u = aVar3.d(iIntValue);
                return 0;
            case 17:
                d45Var.f397097v = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
