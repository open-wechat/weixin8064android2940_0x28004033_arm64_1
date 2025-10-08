package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class pq1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f407565d;

    /* renamed from: e, reason: collision with root package name */
    public String f407566e;

    /* renamed from: f, reason: collision with root package name */
    public long f407567f;

    /* renamed from: g, reason: collision with root package name */
    public long f407568g;

    /* renamed from: h, reason: collision with root package name */
    public String f407569h;

    /* renamed from: i, reason: collision with root package name */
    public String f407570i;

    /* renamed from: m, reason: collision with root package name */
    public String f407571m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pq1)) {
            return false;
        }
        pq1 pq1Var = (pq1) fVar;
        return oy0.f.a(this.BaseRequest, pq1Var.BaseRequest) && oy0.f.a(this.f407565d, pq1Var.f407565d) && oy0.f.a(this.f407566e, pq1Var.f407566e) && oy0.f.a(Long.valueOf(this.f407567f), Long.valueOf(pq1Var.f407567f)) && oy0.f.a(Long.valueOf(this.f407568g), Long.valueOf(pq1Var.f407568g)) && oy0.f.a(this.f407569h, pq1Var.f407569h) && oy0.f.a(this.f407570i, pq1Var.f407570i) && oy0.f.a(this.f407571m, pq1Var.f407571m);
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
            rq0 rq0Var = this.f407565d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f407565d.writeFields(aVar);
            }
            String str = this.f407566e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f407567f);
            aVar.h(5, this.f407568g);
            String str2 = this.f407569h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f407570i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f407571m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f407565d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str5 = this.f407566e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iH = i17 + gl5.a.h(4, this.f407567f) + gl5.a.h(5, this.f407568g);
            String str6 = this.f407569h;
            if (str6 != null) {
                iH += gl5.a.j(6, str6);
            }
            String str7 = this.f407570i;
            if (str7 != null) {
                iH += gl5.a.j(7, str7);
            }
            String str8 = this.f407571m;
            return str8 != null ? iH + gl5.a.j(8, str8) : iH;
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
        pq1 pq1Var = (pq1) objArr[1];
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
                    pq1Var.BaseRequest = jdVar3;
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
                    pq1Var.f407565d = rq0Var3;
                }
                return 0;
            case 3:
                pq1Var.f407566e = aVar3.k(iIntValue);
                return 0;
            case 4:
                pq1Var.f407567f = aVar3.i(iIntValue);
                return 0;
            case 5:
                pq1Var.f407568g = aVar3.i(iIntValue);
                return 0;
            case 6:
                pq1Var.f407569h = aVar3.k(iIntValue);
                return 0;
            case 7:
                pq1Var.f407570i = aVar3.k(iIntValue);
                return 0;
            case 8:
                pq1Var.f407571m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
