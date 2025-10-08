package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class nm1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f405769d;

    /* renamed from: e, reason: collision with root package name */
    public String f405770e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405771f;

    /* renamed from: g, reason: collision with root package name */
    public String f405772g;

    /* renamed from: h, reason: collision with root package name */
    public long f405773h;

    /* renamed from: i, reason: collision with root package name */
    public long f405774i;

    /* renamed from: m, reason: collision with root package name */
    public String f405775m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm1)) {
            return false;
        }
        nm1 nm1Var = (nm1) fVar;
        return oy0.f.a(this.BaseRequest, nm1Var.BaseRequest) && oy0.f.a(this.f405769d, nm1Var.f405769d) && oy0.f.a(this.f405770e, nm1Var.f405770e) && oy0.f.a(this.f405771f, nm1Var.f405771f) && oy0.f.a(this.f405772g, nm1Var.f405772g) && oy0.f.a(Long.valueOf(this.f405773h), Long.valueOf(nm1Var.f405773h)) && oy0.f.a(Long.valueOf(this.f405774i), Long.valueOf(nm1Var.f405774i)) && oy0.f.a(this.f405775m, nm1Var.f405775m);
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
            rq0 rq0Var = this.f405769d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f405769d.writeFields(aVar);
            }
            String str = this.f405770e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f405771f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str2 = this.f405772g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f405773h);
            aVar.h(7, this.f405774i);
            String str3 = this.f405775m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f405769d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f405770e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405771f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            String str5 = this.f405772g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iH = i17 + gl5.a.h(6, this.f405773h) + gl5.a.h(7, this.f405774i);
            String str6 = this.f405775m;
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
        nm1 nm1Var = (nm1) objArr[1];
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
                    nm1Var.BaseRequest = jdVar3;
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
                    nm1Var.f405769d = rq0Var3;
                }
                return 0;
            case 3:
                nm1Var.f405770e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nm1Var.f405771f = aVar3.d(iIntValue);
                return 0;
            case 5:
                nm1Var.f405772g = aVar3.k(iIntValue);
                return 0;
            case 6:
                nm1Var.f405773h = aVar3.i(iIntValue);
                return 0;
            case 7:
                nm1Var.f405774i = aVar3.i(iIntValue);
                return 0;
            case 8:
                nm1Var.f405775m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
