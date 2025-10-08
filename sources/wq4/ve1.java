package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ve1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f412445d;

    /* renamed from: e, reason: collision with root package name */
    public String f412446e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412447f;

    /* renamed from: g, reason: collision with root package name */
    public String f412448g;

    /* renamed from: h, reason: collision with root package name */
    public long f412449h;

    /* renamed from: i, reason: collision with root package name */
    public long f412450i;

    /* renamed from: m, reason: collision with root package name */
    public String f412451m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ve1)) {
            return false;
        }
        ve1 ve1Var = (ve1) fVar;
        return oy0.f.a(this.BaseRequest, ve1Var.BaseRequest) && oy0.f.a(this.f412445d, ve1Var.f412445d) && oy0.f.a(this.f412446e, ve1Var.f412446e) && oy0.f.a(this.f412447f, ve1Var.f412447f) && oy0.f.a(this.f412448g, ve1Var.f412448g) && oy0.f.a(Long.valueOf(this.f412449h), Long.valueOf(ve1Var.f412449h)) && oy0.f.a(Long.valueOf(this.f412450i), Long.valueOf(ve1Var.f412450i)) && oy0.f.a(this.f412451m, ve1Var.f412451m);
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
            rq0 rq0Var = this.f412445d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f412445d.writeFields(aVar);
            }
            String str = this.f412446e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f412447f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str2 = this.f412448g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f412449h);
            aVar.h(7, this.f412450i);
            String str3 = this.f412451m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f412445d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f412446e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f412447f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            String str5 = this.f412448g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iH = i17 + gl5.a.h(6, this.f412449h) + gl5.a.h(7, this.f412450i);
            String str6 = this.f412451m;
            return str6 != null ? iH + gl5.a.j(8, str6) : iH;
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
        ve1 ve1Var = (ve1) objArr[1];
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
                    ve1Var.BaseRequest = jdVar3;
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
                    ve1Var.f412445d = rq0Var3;
                }
                return 0;
            case 3:
                ve1Var.f412446e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ve1Var.f412447f = aVar3.d(iIntValue);
                return 0;
            case 5:
                ve1Var.f412448g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ve1Var.f412449h = aVar3.i(iIntValue);
                return 0;
            case 7:
                ve1Var.f412450i = aVar3.i(iIntValue);
                return 0;
            case 8:
                ve1Var.f412451m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
