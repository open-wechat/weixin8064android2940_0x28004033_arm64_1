package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xt extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414624d;

    /* renamed from: e, reason: collision with root package name */
    public int f414625e;

    /* renamed from: f, reason: collision with root package name */
    public int f414626f;

    /* renamed from: g, reason: collision with root package name */
    public long f414627g;

    /* renamed from: h, reason: collision with root package name */
    public String f414628h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f414629i;

    /* renamed from: m, reason: collision with root package name */
    public String f414630m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xt)) {
            return false;
        }
        xt xtVar = (xt) fVar;
        return oy0.f.a(this.BaseResponse, xtVar.BaseResponse) && oy0.f.a(this.f414624d, xtVar.f414624d) && oy0.f.a(Integer.valueOf(this.f414625e), Integer.valueOf(xtVar.f414625e)) && oy0.f.a(Integer.valueOf(this.f414626f), Integer.valueOf(xtVar.f414626f)) && oy0.f.a(Long.valueOf(this.f414627g), Long.valueOf(xtVar.f414627g)) && oy0.f.a(this.f414628h, xtVar.f414628h) && oy0.f.a(Boolean.valueOf(this.f414629i), Boolean.valueOf(xtVar.f414629i)) && oy0.f.a(this.f414630m, xtVar.f414630m);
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
            String str = this.f414624d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414625e);
            aVar.e(4, this.f414626f);
            aVar.h(5, this.f414627g);
            String str2 = this.f414628h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.a(7, this.f414629i);
            String str3 = this.f414630m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f414624d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f414625e) + gl5.a.e(4, this.f414626f) + gl5.a.h(5, this.f414627g);
            String str5 = this.f414628h;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            int iA = iE + gl5.a.a(7, this.f414629i);
            String str6 = this.f414630m;
            return str6 != null ? iA + gl5.a.j(8, str6) : iA;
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
        xt xtVar = (xt) objArr[1];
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
                    xtVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xtVar.f414624d = aVar3.k(iIntValue);
                return 0;
            case 3:
                xtVar.f414625e = aVar3.g(iIntValue);
                return 0;
            case 4:
                xtVar.f414626f = aVar3.g(iIntValue);
                return 0;
            case 5:
                xtVar.f414627g = aVar3.i(iIntValue);
                return 0;
            case 6:
                xtVar.f414628h = aVar3.k(iIntValue);
                return 0;
            case 7:
                xtVar.f414629i = aVar3.c(iIntValue);
                return 0;
            case 8:
                xtVar.f414630m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
