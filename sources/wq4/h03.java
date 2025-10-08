package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h03 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400436d;

    /* renamed from: e, reason: collision with root package name */
    public String f400437e;

    /* renamed from: f, reason: collision with root package name */
    public String f400438f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f400439g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f400440h;

    /* renamed from: i, reason: collision with root package name */
    public long f400441i;

    /* renamed from: m, reason: collision with root package name */
    public long f400442m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f400443n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h03)) {
            return false;
        }
        h03 h03Var = (h03) fVar;
        return oy0.f.a(this.BaseResponse, h03Var.BaseResponse) && oy0.f.a(this.f400436d, h03Var.f400436d) && oy0.f.a(this.f400437e, h03Var.f400437e) && oy0.f.a(this.f400438f, h03Var.f400438f) && oy0.f.a(Boolean.valueOf(this.f400439g), Boolean.valueOf(h03Var.f400439g)) && oy0.f.a(Boolean.valueOf(this.f400440h), Boolean.valueOf(h03Var.f400440h)) && oy0.f.a(Long.valueOf(this.f400441i), Long.valueOf(h03Var.f400441i)) && oy0.f.a(Long.valueOf(this.f400442m), Long.valueOf(h03Var.f400442m)) && oy0.f.a(Boolean.valueOf(this.f400443n), Boolean.valueOf(h03Var.f400443n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f400436d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400437e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400438f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f400439g);
            aVar.a(6, this.f400440h);
            aVar.h(7, this.f400441i);
            aVar.h(8, this.f400442m);
            aVar.a(9, this.f400443n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f400436d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f400437e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f400438f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            return i17 + gl5.a.a(5, this.f400439g) + gl5.a.a(6, this.f400440h) + gl5.a.h(7, this.f400441i) + gl5.a.h(8, this.f400442m) + gl5.a.a(9, this.f400443n);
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
        h03 h03Var = (h03) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    h03Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                h03Var.f400436d = aVar3.k(iIntValue);
                return 0;
            case 3:
                h03Var.f400437e = aVar3.k(iIntValue);
                return 0;
            case 4:
                h03Var.f400438f = aVar3.k(iIntValue);
                return 0;
            case 5:
                h03Var.f400439g = aVar3.c(iIntValue);
                return 0;
            case 6:
                h03Var.f400440h = aVar3.c(iIntValue);
                return 0;
            case 7:
                h03Var.f400441i = aVar3.i(iIntValue);
                return 0;
            case 8:
                h03Var.f400442m = aVar3.i(iIntValue);
                return 0;
            case 9:
                h03Var.f400443n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
