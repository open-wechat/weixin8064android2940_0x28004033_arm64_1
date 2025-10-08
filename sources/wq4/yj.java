package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class yj extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f415261d;

    /* renamed from: e, reason: collision with root package name */
    public String f415262e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f415263f;

    /* renamed from: g, reason: collision with root package name */
    public long f415264g;

    /* renamed from: h, reason: collision with root package name */
    public int f415265h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj)) {
            return false;
        }
        yj yjVar = (yj) fVar;
        return oy0.f.a(this.BaseResponse, yjVar.BaseResponse) && oy0.f.a(this.f415261d, yjVar.f415261d) && oy0.f.a(this.f415262e, yjVar.f415262e) && oy0.f.a(Boolean.valueOf(this.f415263f), Boolean.valueOf(yjVar.f415263f)) && oy0.f.a(Long.valueOf(this.f415264g), Long.valueOf(yjVar.f415264g)) && oy0.f.a(Integer.valueOf(this.f415265h), Integer.valueOf(yjVar.f415265h));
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
            String str = this.f415261d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415262e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f415263f);
            aVar.h(11, this.f415264g);
            aVar.e(15, this.f415265h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f415261d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f415262e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.a(4, this.f415263f) + gl5.a.h(11, this.f415264g) + gl5.a.e(15, this.f415265h);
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
        yj yjVar = (yj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                yjVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            yjVar.f415261d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yjVar.f415262e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            yjVar.f415263f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 11) {
            yjVar.f415264g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 15) {
            return -1;
        }
        yjVar.f415265h = aVar3.g(iIntValue);
        return 0;
    }
}
