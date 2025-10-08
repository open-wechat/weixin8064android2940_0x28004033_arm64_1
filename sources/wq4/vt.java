package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vt extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412811d;

    /* renamed from: e, reason: collision with root package name */
    public int f412812e;

    /* renamed from: f, reason: collision with root package name */
    public int f412813f;

    /* renamed from: g, reason: collision with root package name */
    public long f412814g;

    /* renamed from: h, reason: collision with root package name */
    public String f412815h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412816i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f412817m;

    /* renamed from: n, reason: collision with root package name */
    public String f412818n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vt)) {
            return false;
        }
        vt vtVar = (vt) fVar;
        return oy0.f.a(this.BaseResponse, vtVar.BaseResponse) && oy0.f.a(this.f412811d, vtVar.f412811d) && oy0.f.a(Integer.valueOf(this.f412812e), Integer.valueOf(vtVar.f412812e)) && oy0.f.a(Integer.valueOf(this.f412813f), Integer.valueOf(vtVar.f412813f)) && oy0.f.a(Long.valueOf(this.f412814g), Long.valueOf(vtVar.f412814g)) && oy0.f.a(this.f412815h, vtVar.f412815h) && oy0.f.a(this.f412816i, vtVar.f412816i) && oy0.f.a(Boolean.valueOf(this.f412817m), Boolean.valueOf(vtVar.f412817m)) && oy0.f.a(this.f412818n, vtVar.f412818n);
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
            String str = this.f412811d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412812e);
            aVar.e(4, this.f412813f);
            aVar.h(5, this.f412814g);
            String str2 = this.f412815h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f412816i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.a(8, this.f412817m);
            String str3 = this.f412818n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f412811d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f412812e) + gl5.a.e(4, this.f412813f) + gl5.a.h(5, this.f412814g);
            String str5 = this.f412815h;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f412816i;
            if (gVar2 != null) {
                iE += gl5.a.b(7, gVar2);
            }
            int iA = iE + gl5.a.a(8, this.f412817m);
            String str6 = this.f412818n;
            return str6 != null ? iA + gl5.a.j(9, str6) : iA;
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
        vt vtVar = (vt) objArr[1];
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
                    vtVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vtVar.f412811d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vtVar.f412812e = aVar3.g(iIntValue);
                return 0;
            case 4:
                vtVar.f412813f = aVar3.g(iIntValue);
                return 0;
            case 5:
                vtVar.f412814g = aVar3.i(iIntValue);
                return 0;
            case 6:
                vtVar.f412815h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vtVar.f412816i = aVar3.d(iIntValue);
                return 0;
            case 8:
                vtVar.f412817m = aVar3.c(iIntValue);
                return 0;
            case 9:
                vtVar.f412818n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
