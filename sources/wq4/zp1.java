package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class zp1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f416298d;

    /* renamed from: e, reason: collision with root package name */
    public String f416299e;

    /* renamed from: f, reason: collision with root package name */
    public long f416300f;

    /* renamed from: g, reason: collision with root package name */
    public long f416301g;

    /* renamed from: h, reason: collision with root package name */
    public String f416302h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416303i;

    /* renamed from: m, reason: collision with root package name */
    public int f416304m;

    /* renamed from: n, reason: collision with root package name */
    public int f416305n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f416306o;

    /* renamed from: p, reason: collision with root package name */
    public int f416307p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f416308q;

    /* renamed from: r, reason: collision with root package name */
    public long f416309r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zp1)) {
            return false;
        }
        zp1 zp1Var = (zp1) fVar;
        return oy0.f.a(this.BaseRequest, zp1Var.BaseRequest) && oy0.f.a(this.f416298d, zp1Var.f416298d) && oy0.f.a(this.f416299e, zp1Var.f416299e) && oy0.f.a(Long.valueOf(this.f416300f), Long.valueOf(zp1Var.f416300f)) && oy0.f.a(Long.valueOf(this.f416301g), Long.valueOf(zp1Var.f416301g)) && oy0.f.a(this.f416302h, zp1Var.f416302h) && oy0.f.a(this.f416303i, zp1Var.f416303i) && oy0.f.a(Integer.valueOf(this.f416304m), Integer.valueOf(zp1Var.f416304m)) && oy0.f.a(Integer.valueOf(this.f416305n), Integer.valueOf(zp1Var.f416305n)) && oy0.f.a(Boolean.valueOf(this.f416306o), Boolean.valueOf(zp1Var.f416306o)) && oy0.f.a(Integer.valueOf(this.f416307p), Integer.valueOf(zp1Var.f416307p)) && oy0.f.a(Boolean.valueOf(this.f416308q), Boolean.valueOf(zp1Var.f416308q)) && oy0.f.a(Long.valueOf(this.f416309r), Long.valueOf(zp1Var.f416309r));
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
            rq0 rq0Var = this.f416298d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f416298d.writeFields(aVar);
            }
            String str = this.f416299e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f416300f);
            aVar.h(5, this.f416301g);
            String str2 = this.f416302h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f416303i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f416304m);
            aVar.e(9, this.f416305n);
            aVar.a(10, this.f416306o);
            aVar.e(11, this.f416307p);
            aVar.a(12, this.f416308q);
            aVar.h(13, this.f416309r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f416298d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f416299e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f416300f) + gl5.a.h(5, this.f416301g);
            String str4 = this.f416302h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f416303i;
            if (gVar2 != null) {
                iH += gl5.a.b(7, gVar2);
            }
            return iH + gl5.a.e(8, this.f416304m) + gl5.a.e(9, this.f416305n) + gl5.a.a(10, this.f416306o) + gl5.a.e(11, this.f416307p) + gl5.a.a(12, this.f416308q) + gl5.a.h(13, this.f416309r);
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
        zp1 zp1Var = (zp1) objArr[1];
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
                    zp1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    zp1Var.f416298d = rq0Var3;
                }
                return 0;
            case 3:
                zp1Var.f416299e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zp1Var.f416300f = aVar3.i(iIntValue);
                return 0;
            case 5:
                zp1Var.f416301g = aVar3.i(iIntValue);
                return 0;
            case 6:
                zp1Var.f416302h = aVar3.k(iIntValue);
                return 0;
            case 7:
                zp1Var.f416303i = aVar3.d(iIntValue);
                return 0;
            case 8:
                zp1Var.f416304m = aVar3.g(iIntValue);
                return 0;
            case 9:
                zp1Var.f416305n = aVar3.g(iIntValue);
                return 0;
            case 10:
                zp1Var.f416306o = aVar3.c(iIntValue);
                return 0;
            case 11:
                zp1Var.f416307p = aVar3.g(iIntValue);
                return 0;
            case 12:
                zp1Var.f416308q = aVar3.c(iIntValue);
                return 0;
            case 13:
                zp1Var.f416309r = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
