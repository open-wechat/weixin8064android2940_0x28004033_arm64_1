package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class rj extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public a8 f244020d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244021e;

    /* renamed from: f, reason: collision with root package name */
    public float f244022f;

    /* renamed from: g, reason: collision with root package name */
    public float f244023g;

    /* renamed from: h, reason: collision with root package name */
    public int f244024h;

    /* renamed from: i, reason: collision with root package name */
    public o8 f244025i;

    /* renamed from: m, reason: collision with root package name */
    public long f244026m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244027n;

    /* renamed from: o, reason: collision with root package name */
    public int f244028o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244029p;

    /* renamed from: q, reason: collision with root package name */
    public int f244030q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f244031r = new boolean[13];

    static {
        new rj();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rj)) {
            return false;
        }
        rj rjVar = (rj) fVar;
        return oy0.f.a(this.BaseRequest, rjVar.BaseRequest) && oy0.f.a(this.f244020d, rjVar.f244020d) && oy0.f.a(this.f244021e, rjVar.f244021e) && oy0.f.a(Float.valueOf(this.f244022f), Float.valueOf(rjVar.f244022f)) && oy0.f.a(Float.valueOf(this.f244023g), Float.valueOf(rjVar.f244023g)) && oy0.f.a(Integer.valueOf(this.f244024h), Integer.valueOf(rjVar.f244024h)) && oy0.f.a(this.f244025i, rjVar.f244025i) && oy0.f.a(Long.valueOf(this.f244026m), Long.valueOf(rjVar.f244026m)) && oy0.f.a(this.f244027n, rjVar.f244027n) && oy0.f.a(Integer.valueOf(this.f244028o), Integer.valueOf(rjVar.f244028o)) && oy0.f.a(this.f244029p, rjVar.f244029p) && oy0.f.a(Integer.valueOf(this.f244030q), Integer.valueOf(rjVar.f244030q));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f244031r[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244031r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            a8 a8Var = this.f244020d;
            if (a8Var != null && zArr[2]) {
                aVar.i(2, a8Var.computeSize());
                this.f244020d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f244021e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.d(4, this.f244022f);
            }
            if (zArr[5]) {
                aVar.d(5, this.f244023g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244024h);
            }
            o8 o8Var = this.f244025i;
            if (o8Var != null && zArr[7]) {
                aVar.i(7, o8Var.computeSize());
                this.f244025i.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.h(8, this.f244026m);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244027n;
            if (gVar2 != null && zArr[9]) {
                aVar.b(9, gVar2);
            }
            if (zArr[10]) {
                aVar.e(10, this.f244028o);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f244029p;
            if (gVar3 != null && zArr[11]) {
                aVar.b(11, gVar3);
            }
            if (!zArr[12]) {
                return 0;
            }
            aVar.e(12, this.f244030q);
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 == null || !zArr[1]) ? 0 : 0 + gl5.a.i(1, jdVar2.computeSize());
            a8 a8Var2 = this.f244020d;
            if (a8Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, a8Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f244021e;
            if (gVar4 != null && zArr[3]) {
                i17 += gl5.a.b(3, gVar4);
            }
            if (zArr[4]) {
                i17 += gl5.a.d(4, this.f244022f);
            }
            if (zArr[5]) {
                i17 += gl5.a.d(5, this.f244023g);
            }
            if (zArr[6]) {
                i17 += gl5.a.e(6, this.f244024h);
            }
            o8 o8Var2 = this.f244025i;
            if (o8Var2 != null && zArr[7]) {
                i17 += gl5.a.i(7, o8Var2.computeSize());
            }
            if (zArr[8]) {
                i17 += gl5.a.h(8, this.f244026m);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f244027n;
            if (gVar5 != null && zArr[9]) {
                i17 += gl5.a.b(9, gVar5);
            }
            if (zArr[10]) {
                i17 += gl5.a.e(10, this.f244028o);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f244029p;
            if (gVar6 != null && zArr[11]) {
                i17 += gl5.a.b(11, gVar6);
            }
            return zArr[12] ? i17 + gl5.a.e(12, this.f244030q) : i17;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a8 a8Var3 = new a8();
                    if (bArr2 != null && bArr2.length > 0) {
                        a8Var3.parseFrom(bArr2);
                    }
                    this.f244020d = a8Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f244021e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244022f = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244023g = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244024h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    o8 o8Var3 = new o8();
                    if (bArr3 != null && bArr3.length > 0) {
                        o8Var3.parseFrom(bArr3);
                    }
                    this.f244025i = o8Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f244026m = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244027n = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244028o = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f244029p = aVar3.d(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f244030q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (rj) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f244031r[1] = true;
        return this;
    }
}
