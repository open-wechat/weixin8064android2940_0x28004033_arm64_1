package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class dq1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f397505d;

    /* renamed from: e, reason: collision with root package name */
    public String f397506e;

    /* renamed from: f, reason: collision with root package name */
    public long f397507f;

    /* renamed from: g, reason: collision with root package name */
    public long f397508g;

    /* renamed from: h, reason: collision with root package name */
    public String f397509h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397510i;

    /* renamed from: m, reason: collision with root package name */
    public int f397511m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f397512n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397513o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f397514p;

    /* renamed from: q, reason: collision with root package name */
    public long f397515q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dq1)) {
            return false;
        }
        dq1 dq1Var = (dq1) fVar;
        return oy0.f.a(this.BaseRequest, dq1Var.BaseRequest) && oy0.f.a(this.f397505d, dq1Var.f397505d) && oy0.f.a(this.f397506e, dq1Var.f397506e) && oy0.f.a(Long.valueOf(this.f397507f), Long.valueOf(dq1Var.f397507f)) && oy0.f.a(Long.valueOf(this.f397508g), Long.valueOf(dq1Var.f397508g)) && oy0.f.a(this.f397509h, dq1Var.f397509h) && oy0.f.a(this.f397510i, dq1Var.f397510i) && oy0.f.a(Integer.valueOf(this.f397511m), Integer.valueOf(dq1Var.f397511m)) && oy0.f.a(Boolean.valueOf(this.f397512n), Boolean.valueOf(dq1Var.f397512n)) && oy0.f.a(this.f397513o, dq1Var.f397513o) && oy0.f.a(Boolean.valueOf(this.f397514p), Boolean.valueOf(dq1Var.f397514p)) && oy0.f.a(Long.valueOf(this.f397515q), Long.valueOf(dq1Var.f397515q));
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
            rq0 rq0Var = this.f397505d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f397505d.writeFields(aVar);
            }
            String str = this.f397506e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f397507f);
            aVar.h(5, this.f397508g);
            String str2 = this.f397509h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f397510i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f397511m);
            aVar.a(9, this.f397512n);
            com.tencent.mm.protobuf.g gVar2 = this.f397513o;
            if (gVar2 != null) {
                aVar.b(10, gVar2);
            }
            aVar.a(11, this.f397514p);
            aVar.h(12, this.f397515q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f397505d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f397506e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f397507f) + gl5.a.h(5, this.f397508g);
            String str4 = this.f397509h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f397510i;
            if (gVar3 != null) {
                iH += gl5.a.b(7, gVar3);
            }
            int iE = iH + gl5.a.e(8, this.f397511m) + gl5.a.a(9, this.f397512n);
            com.tencent.mm.protobuf.g gVar4 = this.f397513o;
            if (gVar4 != null) {
                iE += gl5.a.b(10, gVar4);
            }
            return iE + gl5.a.a(11, this.f397514p) + gl5.a.h(12, this.f397515q);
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
        dq1 dq1Var = (dq1) objArr[1];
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
                    dq1Var.BaseRequest = jdVar3;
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
                    dq1Var.f397505d = rq0Var3;
                }
                return 0;
            case 3:
                dq1Var.f397506e = aVar3.k(iIntValue);
                return 0;
            case 4:
                dq1Var.f397507f = aVar3.i(iIntValue);
                return 0;
            case 5:
                dq1Var.f397508g = aVar3.i(iIntValue);
                return 0;
            case 6:
                dq1Var.f397509h = aVar3.k(iIntValue);
                return 0;
            case 7:
                dq1Var.f397510i = aVar3.d(iIntValue);
                return 0;
            case 8:
                dq1Var.f397511m = aVar3.g(iIntValue);
                return 0;
            case 9:
                dq1Var.f397512n = aVar3.c(iIntValue);
                return 0;
            case 10:
                dq1Var.f397513o = aVar3.d(iIntValue);
                return 0;
            case 11:
                dq1Var.f397514p = aVar3.c(iIntValue);
                return 0;
            case 12:
                dq1Var.f397515q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
