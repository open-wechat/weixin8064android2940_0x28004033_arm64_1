package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class gj5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399973d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f399974e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f399975f;

    /* renamed from: g, reason: collision with root package name */
    public String f399976g;

    /* renamed from: h, reason: collision with root package name */
    public String f399977h;

    /* renamed from: i, reason: collision with root package name */
    public int f399978i;

    /* renamed from: m, reason: collision with root package name */
    public String f399979m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399980n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399981o;

    /* renamed from: p, reason: collision with root package name */
    public String f399982p;

    /* renamed from: q, reason: collision with root package name */
    public int f399983q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399984r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f399985s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f399986t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gj5)) {
            return false;
        }
        gj5 gj5Var = (gj5) fVar;
        return oy0.f.a(this.BaseRequest, gj5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399973d), Integer.valueOf(gj5Var.f399973d)) && oy0.f.a(this.f399974e, gj5Var.f399974e) && oy0.f.a(this.f399975f, gj5Var.f399975f) && oy0.f.a(this.f399976g, gj5Var.f399976g) && oy0.f.a(this.f399977h, gj5Var.f399977h) && oy0.f.a(Integer.valueOf(this.f399978i), Integer.valueOf(gj5Var.f399978i)) && oy0.f.a(this.f399979m, gj5Var.f399979m) && oy0.f.a(this.f399980n, gj5Var.f399980n) && oy0.f.a(this.f399981o, gj5Var.f399981o) && oy0.f.a(this.f399982p, gj5Var.f399982p) && oy0.f.a(Integer.valueOf(this.f399983q), Integer.valueOf(gj5Var.f399983q)) && oy0.f.a(this.f399984r, gj5Var.f399984r) && oy0.f.a(Boolean.valueOf(this.f399985s), Boolean.valueOf(gj5Var.f399985s)) && oy0.f.a(Boolean.valueOf(this.f399986t), Boolean.valueOf(gj5Var.f399986t));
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
            aVar.e(3, this.f399973d);
            aVar.g(4, 1, this.f399974e);
            String str = this.f399975f;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f399976g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f399977h;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f399978i);
            String str4 = this.f399979m;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f399980n;
            if (gVar != null) {
                aVar.b(15, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399981o;
            if (gVar2 != null) {
                aVar.b(16, gVar2);
            }
            String str5 = this.f399982p;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            aVar.e(18, this.f399983q);
            com.tencent.mm.protobuf.g gVar3 = this.f399984r;
            if (gVar3 != null) {
                aVar.b(19, gVar3);
            }
            aVar.a(20, this.f399985s);
            aVar.a(21, this.f399986t);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(3, this.f399973d) + gl5.a.g(4, 1, this.f399974e);
            String str6 = this.f399975f;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            String str7 = this.f399976g;
            if (str7 != null) {
                i17 += gl5.a.j(6, str7);
            }
            String str8 = this.f399977h;
            if (str8 != null) {
                i17 += gl5.a.j(7, str8);
            }
            int iE = i17 + gl5.a.e(8, this.f399978i);
            String str9 = this.f399979m;
            if (str9 != null) {
                iE += gl5.a.j(14, str9);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f399980n;
            if (gVar4 != null) {
                iE += gl5.a.b(15, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f399981o;
            if (gVar5 != null) {
                iE += gl5.a.b(16, gVar5);
            }
            String str10 = this.f399982p;
            if (str10 != null) {
                iE += gl5.a.j(17, str10);
            }
            int iE2 = iE + gl5.a.e(18, this.f399983q);
            com.tencent.mm.protobuf.g gVar6 = this.f399984r;
            if (gVar6 != null) {
                iE2 += gl5.a.b(19, gVar6);
            }
            return iE2 + gl5.a.a(20, this.f399985s) + gl5.a.a(21, this.f399986t);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399974e.clear();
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
        gj5 gj5Var = (gj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                gj5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 3:
                gj5Var.f399973d = aVar3.g(iIntValue);
                return 0;
            case 4:
                gj5Var.f399974e.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                gj5Var.f399975f = aVar3.k(iIntValue);
                return 0;
            case 6:
                gj5Var.f399976g = aVar3.k(iIntValue);
                return 0;
            case 7:
                gj5Var.f399977h = aVar3.k(iIntValue);
                return 0;
            case 8:
                gj5Var.f399978i = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 14:
                        gj5Var.f399979m = aVar3.k(iIntValue);
                        return 0;
                    case 15:
                        gj5Var.f399980n = aVar3.d(iIntValue);
                        return 0;
                    case 16:
                        gj5Var.f399981o = aVar3.d(iIntValue);
                        return 0;
                    case 17:
                        gj5Var.f399982p = aVar3.k(iIntValue);
                        return 0;
                    case 18:
                        gj5Var.f399983q = aVar3.g(iIntValue);
                        return 0;
                    case 19:
                        gj5Var.f399984r = aVar3.d(iIntValue);
                        return 0;
                    case 20:
                        gj5Var.f399985s = aVar3.c(iIntValue);
                        return 0;
                    case 21:
                        gj5Var.f399986t = aVar3.c(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
