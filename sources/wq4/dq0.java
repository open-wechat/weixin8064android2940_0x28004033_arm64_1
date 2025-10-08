package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dq0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f397500d;

    /* renamed from: e, reason: collision with root package name */
    public String f397501e;

    /* renamed from: f, reason: collision with root package name */
    public is0 f397502f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397503g;

    /* renamed from: h, reason: collision with root package name */
    public long f397504h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dq0)) {
            return false;
        }
        dq0 dq0Var = (dq0) fVar;
        return oy0.f.a(this.BaseRequest, dq0Var.BaseRequest) && oy0.f.a(this.f397500d, dq0Var.f397500d) && oy0.f.a(this.f397501e, dq0Var.f397501e) && oy0.f.a(this.f397502f, dq0Var.f397502f) && oy0.f.a(this.f397503g, dq0Var.f397503g) && oy0.f.a(Long.valueOf(this.f397504h), Long.valueOf(dq0Var.f397504h));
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
            rq0 rq0Var = this.f397500d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f397500d.writeFields(aVar);
            }
            String str = this.f397501e;
            if (str != null) {
                aVar.j(3, str);
            }
            is0 is0Var = this.f397502f;
            if (is0Var != null) {
                aVar.i(4, is0Var.computeSize());
                this.f397502f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f397503g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.h(6, this.f397504h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f397500d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str2 = this.f397501e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            is0 is0Var2 = this.f397502f;
            if (is0Var2 != null) {
                i17 += gl5.a.i(4, is0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f397503g;
            if (gVar2 != null) {
                i17 += gl5.a.b(5, gVar2);
            }
            return i17 + gl5.a.h(6, this.f397504h);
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
        dq0 dq0Var = (dq0) objArr[1];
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
                    dq0Var.BaseRequest = jdVar3;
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
                    dq0Var.f397500d = rq0Var3;
                }
                return 0;
            case 3:
                dq0Var.f397501e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    is0 is0Var3 = new is0();
                    if (bArr3 != null && bArr3.length > 0) {
                        is0Var3.parseFrom(bArr3);
                    }
                    dq0Var.f397502f = is0Var3;
                }
                return 0;
            case 5:
                dq0Var.f397503g = aVar3.d(iIntValue);
                return 0;
            case 6:
                dq0Var.f397504h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
