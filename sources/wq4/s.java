package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s extends yf5 {

    /* renamed from: f, reason: collision with root package name */
    public int f409467f;

    /* renamed from: g, reason: collision with root package name */
    public int f409468g;

    /* renamed from: h, reason: collision with root package name */
    public int f409469h;

    /* renamed from: i, reason: collision with root package name */
    public long f409470i;

    /* renamed from: m, reason: collision with root package name */
    public long f409471m;

    /* renamed from: n, reason: collision with root package name */
    public String f409472n;

    /* renamed from: o, reason: collision with root package name */
    public String f409473o;

    /* renamed from: p, reason: collision with root package name */
    public int f409474p;

    /* renamed from: q, reason: collision with root package name */
    public fl4 f409475q;

    /* renamed from: d, reason: collision with root package name */
    public int f409465d = 268513600;

    /* renamed from: e, reason: collision with root package name */
    public String f409466e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: r, reason: collision with root package name */
    public boolean f409476r = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(this.BaseResponse, sVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409465d), Integer.valueOf(sVar.f409465d)) && oy0.f.a(this.f409466e, sVar.f409466e) && oy0.f.a(Integer.valueOf(this.f409467f), Integer.valueOf(sVar.f409467f)) && oy0.f.a(Integer.valueOf(this.f409468g), Integer.valueOf(sVar.f409468g)) && oy0.f.a(Integer.valueOf(this.f409469h), Integer.valueOf(sVar.f409469h)) && oy0.f.a(Long.valueOf(this.f409470i), Long.valueOf(sVar.f409470i)) && oy0.f.a(Long.valueOf(this.f409471m), Long.valueOf(sVar.f409471m)) && oy0.f.a(this.f409472n, sVar.f409472n) && oy0.f.a(this.f409473o, sVar.f409473o) && oy0.f.a(Integer.valueOf(this.f409474p), Integer.valueOf(sVar.f409474p)) && oy0.f.a(this.f409475q, sVar.f409475q) && oy0.f.a(Boolean.valueOf(this.f409476r), Boolean.valueOf(sVar.f409476r));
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
            aVar.e(2, this.f409465d);
            String str = this.f409466e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f409467f);
            aVar.e(5, this.f409468g);
            aVar.e(6, this.f409469h);
            aVar.h(7, this.f409470i);
            aVar.h(8, this.f409471m);
            String str2 = this.f409472n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f409473o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            aVar.e(11, this.f409474p);
            fl4 fl4Var = this.f409475q;
            if (fl4Var != null) {
                aVar.i(12, fl4Var.computeSize());
                this.f409475q.writeFields(aVar);
            }
            aVar.a(13, this.f409476r);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409465d);
            String str4 = this.f409466e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f409467f) + gl5.a.e(5, this.f409468g) + gl5.a.e(6, this.f409469h) + gl5.a.h(7, this.f409470i) + gl5.a.h(8, this.f409471m);
            String str5 = this.f409472n;
            if (str5 != null) {
                iE += gl5.a.j(9, str5);
            }
            String str6 = this.f409473o;
            if (str6 != null) {
                iE += gl5.a.j(10, str6);
            }
            int iE2 = iE + gl5.a.e(11, this.f409474p);
            fl4 fl4Var2 = this.f409475q;
            if (fl4Var2 != null) {
                iE2 += gl5.a.i(12, fl4Var2.computeSize());
            }
            return iE2 + gl5.a.a(13, this.f409476r);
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
        s sVar = (s) objArr[1];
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
                    sVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                sVar.f409465d = aVar3.g(iIntValue);
                return 0;
            case 3:
                sVar.f409466e = aVar3.k(iIntValue);
                return 0;
            case 4:
                sVar.f409467f = aVar3.g(iIntValue);
                return 0;
            case 5:
                sVar.f409468g = aVar3.g(iIntValue);
                return 0;
            case 6:
                sVar.f409469h = aVar3.g(iIntValue);
                return 0;
            case 7:
                sVar.f409470i = aVar3.i(iIntValue);
                return 0;
            case 8:
                sVar.f409471m = aVar3.i(iIntValue);
                return 0;
            case 9:
                sVar.f409472n = aVar3.k(iIntValue);
                return 0;
            case 10:
                sVar.f409473o = aVar3.k(iIntValue);
                return 0;
            case 11:
                sVar.f409474p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fl4 fl4Var3 = new fl4();
                    if (bArr2 != null && bArr2.length > 0) {
                        fl4Var3.parseFrom(bArr2);
                    }
                    sVar.f409475q = fl4Var3;
                }
                return 0;
            case 13:
                sVar.f409476r = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
