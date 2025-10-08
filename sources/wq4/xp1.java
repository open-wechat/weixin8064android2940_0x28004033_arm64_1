package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class xp1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f414536d;

    /* renamed from: e, reason: collision with root package name */
    public String f414537e;

    /* renamed from: f, reason: collision with root package name */
    public long f414538f;

    /* renamed from: g, reason: collision with root package name */
    public long f414539g;

    /* renamed from: h, reason: collision with root package name */
    public String f414540h;

    /* renamed from: i, reason: collision with root package name */
    public int f414541i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xp1)) {
            return false;
        }
        xp1 xp1Var = (xp1) fVar;
        return oy0.f.a(this.BaseRequest, xp1Var.BaseRequest) && oy0.f.a(this.f414536d, xp1Var.f414536d) && oy0.f.a(this.f414537e, xp1Var.f414537e) && oy0.f.a(Long.valueOf(this.f414538f), Long.valueOf(xp1Var.f414538f)) && oy0.f.a(Long.valueOf(this.f414539g), Long.valueOf(xp1Var.f414539g)) && oy0.f.a(this.f414540h, xp1Var.f414540h) && oy0.f.a(Integer.valueOf(this.f414541i), Integer.valueOf(xp1Var.f414541i));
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
            rq0 rq0Var = this.f414536d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f414536d.writeFields(aVar);
            }
            String str = this.f414537e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f414538f);
            aVar.h(5, this.f414539g);
            String str2 = this.f414540h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f414541i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f414536d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f414537e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f414538f) + gl5.a.h(5, this.f414539g);
            String str4 = this.f414540h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            return iH + gl5.a.e(7, this.f414541i);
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
        xp1 xp1Var = (xp1) objArr[1];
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
                    xp1Var.BaseRequest = jdVar3;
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
                    xp1Var.f414536d = rq0Var3;
                }
                return 0;
            case 3:
                xp1Var.f414537e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xp1Var.f414538f = aVar3.i(iIntValue);
                return 0;
            case 5:
                xp1Var.f414539g = aVar3.i(iIntValue);
                return 0;
            case 6:
                xp1Var.f414540h = aVar3.k(iIntValue);
                return 0;
            case 7:
                xp1Var.f414541i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
