package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gy extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400365d;

    /* renamed from: e, reason: collision with root package name */
    public String f400366e;

    /* renamed from: f, reason: collision with root package name */
    public long f400367f;

    /* renamed from: g, reason: collision with root package name */
    public long f400368g;

    /* renamed from: h, reason: collision with root package name */
    public String f400369h;

    /* renamed from: i, reason: collision with root package name */
    public String f400370i;

    /* renamed from: m, reason: collision with root package name */
    public String f400371m;

    /* renamed from: n, reason: collision with root package name */
    public String f400372n;

    /* renamed from: o, reason: collision with root package name */
    public fl4 f400373o;

    /* renamed from: p, reason: collision with root package name */
    public String f400374p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gy)) {
            return false;
        }
        gy gyVar = (gy) fVar;
        return oy0.f.a(this.BaseResponse, gyVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400365d), Integer.valueOf(gyVar.f400365d)) && oy0.f.a(this.f400366e, gyVar.f400366e) && oy0.f.a(Long.valueOf(this.f400367f), Long.valueOf(gyVar.f400367f)) && oy0.f.a(Long.valueOf(this.f400368g), Long.valueOf(gyVar.f400368g)) && oy0.f.a(this.f400369h, gyVar.f400369h) && oy0.f.a(this.f400370i, gyVar.f400370i) && oy0.f.a(this.f400371m, gyVar.f400371m) && oy0.f.a(this.f400372n, gyVar.f400372n) && oy0.f.a(this.f400373o, gyVar.f400373o) && oy0.f.a(this.f400374p, gyVar.f400374p);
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
            aVar.e(2, this.f400365d);
            String str = this.f400366e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f400367f);
            aVar.h(5, this.f400368g);
            String str2 = this.f400369h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f400370i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f400371m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f400372n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            fl4 fl4Var = this.f400373o;
            if (fl4Var != null) {
                aVar.i(10, fl4Var.computeSize());
                this.f400373o.writeFields(aVar);
            }
            String str6 = this.f400374p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400365d);
            String str7 = this.f400366e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iH = i17 + gl5.a.h(4, this.f400367f) + gl5.a.h(5, this.f400368g);
            String str8 = this.f400369h;
            if (str8 != null) {
                iH += gl5.a.j(6, str8);
            }
            String str9 = this.f400370i;
            if (str9 != null) {
                iH += gl5.a.j(7, str9);
            }
            String str10 = this.f400371m;
            if (str10 != null) {
                iH += gl5.a.j(8, str10);
            }
            String str11 = this.f400372n;
            if (str11 != null) {
                iH += gl5.a.j(9, str11);
            }
            fl4 fl4Var2 = this.f400373o;
            if (fl4Var2 != null) {
                iH += gl5.a.i(10, fl4Var2.computeSize());
            }
            String str12 = this.f400374p;
            return str12 != null ? iH + gl5.a.j(11, str12) : iH;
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
        gy gyVar = (gy) objArr[1];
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
                    gyVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gyVar.f400365d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gyVar.f400366e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gyVar.f400367f = aVar3.i(iIntValue);
                return 0;
            case 5:
                gyVar.f400368g = aVar3.i(iIntValue);
                return 0;
            case 6:
                gyVar.f400369h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gyVar.f400370i = aVar3.k(iIntValue);
                return 0;
            case 8:
                gyVar.f400371m = aVar3.k(iIntValue);
                return 0;
            case 9:
                gyVar.f400372n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fl4 fl4Var3 = new fl4();
                    if (bArr2 != null && bArr2.length > 0) {
                        fl4Var3.parseFrom(bArr2);
                    }
                    gyVar.f400373o = fl4Var3;
                }
                return 0;
            case 11:
                gyVar.f400374p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
