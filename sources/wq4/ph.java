package wq4;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ph extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407358d;

    /* renamed from: e, reason: collision with root package name */
    public String f407359e;

    /* renamed from: f, reason: collision with root package name */
    public String f407360f;

    /* renamed from: g, reason: collision with root package name */
    public String f407361g;

    /* renamed from: h, reason: collision with root package name */
    public String f407362h;

    /* renamed from: i, reason: collision with root package name */
    public GoodsObject f407363i;

    /* renamed from: m, reason: collision with root package name */
    public int f407364m;

    /* renamed from: n, reason: collision with root package name */
    public long f407365n;

    /* renamed from: o, reason: collision with root package name */
    public int f407366o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f407367p = false;

    /* renamed from: q, reason: collision with root package name */
    public int f407368q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f407369r;

    /* renamed from: s, reason: collision with root package name */
    public int f407370s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ph)) {
            return false;
        }
        ph phVar = (ph) fVar;
        return oy0.f.a(this.BaseResponse, phVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407358d), Integer.valueOf(phVar.f407358d)) && oy0.f.a(this.f407359e, phVar.f407359e) && oy0.f.a(this.f407360f, phVar.f407360f) && oy0.f.a(this.f407361g, phVar.f407361g) && oy0.f.a(this.f407362h, phVar.f407362h) && oy0.f.a(this.f407363i, phVar.f407363i) && oy0.f.a(Integer.valueOf(this.f407364m), Integer.valueOf(phVar.f407364m)) && oy0.f.a(Long.valueOf(this.f407365n), Long.valueOf(phVar.f407365n)) && oy0.f.a(Integer.valueOf(this.f407366o), Integer.valueOf(phVar.f407366o)) && oy0.f.a(Boolean.valueOf(this.f407367p), Boolean.valueOf(phVar.f407367p)) && oy0.f.a(Integer.valueOf(this.f407368q), Integer.valueOf(phVar.f407368q)) && oy0.f.a(Boolean.valueOf(this.f407369r), Boolean.valueOf(phVar.f407369r)) && oy0.f.a(Integer.valueOf(this.f407370s), Integer.valueOf(phVar.f407370s));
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
            aVar.e(2, this.f407358d);
            String str = this.f407359e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407360f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f407361g;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f407362h;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            GoodsObject goodsObject = this.f407363i;
            if (goodsObject != null) {
                aVar.i(9, goodsObject.computeSize());
                this.f407363i.writeFields(aVar);
            }
            aVar.e(10, this.f407364m);
            aVar.h(11, this.f407365n);
            aVar.e(12, this.f407366o);
            aVar.a(13, this.f407367p);
            aVar.e(16, this.f407368q);
            aVar.a(17, this.f407369r);
            aVar.e(50, this.f407370s);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f407358d);
            String str5 = this.f407359e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f407360f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f407361g;
            if (str7 != null) {
                i17 += gl5.a.j(7, str7);
            }
            String str8 = this.f407362h;
            if (str8 != null) {
                i17 += gl5.a.j(8, str8);
            }
            GoodsObject goodsObject2 = this.f407363i;
            if (goodsObject2 != null) {
                i17 += gl5.a.i(9, goodsObject2.computeSize());
            }
            return i17 + gl5.a.e(10, this.f407364m) + gl5.a.h(11, this.f407365n) + gl5.a.e(12, this.f407366o) + gl5.a.a(13, this.f407367p) + gl5.a.e(16, this.f407368q) + gl5.a.a(17, this.f407369r) + gl5.a.e(50, this.f407370s);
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
        ph phVar = (ph) objArr[1];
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
                phVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            phVar.f407358d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            phVar.f407359e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            phVar.f407360f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 16) {
            phVar.f407368q = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 17) {
            phVar.f407369r = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 50) {
            phVar.f407370s = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 7:
                phVar.f407361g = aVar3.k(iIntValue);
                return 0;
            case 8:
                phVar.f407362h = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    GoodsObject goodsObject3 = new GoodsObject();
                    if (bArr2 != null && bArr2.length > 0) {
                        goodsObject3.parseFrom(bArr2);
                    }
                    phVar.f407363i = goodsObject3;
                }
                return 0;
            case 10:
                phVar.f407364m = aVar3.g(iIntValue);
                return 0;
            case 11:
                phVar.f407365n = aVar3.i(iIntValue);
                return 0;
            case 12:
                phVar.f407366o = aVar3.g(iIntValue);
                return 0;
            case 13:
                phVar.f407367p = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
