package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class up extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411820d;

    /* renamed from: e, reason: collision with root package name */
    public String f411821e;

    /* renamed from: f, reason: collision with root package name */
    public fl5.c f411822f;

    /* renamed from: g, reason: collision with root package name */
    public long f411823g;

    /* renamed from: h, reason: collision with root package name */
    public int f411824h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f411825i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f411826m;

    /* renamed from: n, reason: collision with root package name */
    public String f411827n;

    /* renamed from: o, reason: collision with root package name */
    public String f411828o;

    /* renamed from: p, reason: collision with root package name */
    public String f411829p;

    /* renamed from: q, reason: collision with root package name */
    public String f411830q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof up)) {
            return false;
        }
        up upVar = (up) fVar;
        return oy0.f.a(this.BaseResponse, upVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411820d), Integer.valueOf(upVar.f411820d)) && oy0.f.a(this.f411821e, upVar.f411821e) && oy0.f.a(this.f411822f, upVar.f411822f) && oy0.f.a(Long.valueOf(this.f411823g), Long.valueOf(upVar.f411823g)) && oy0.f.a(Integer.valueOf(this.f411824h), Integer.valueOf(upVar.f411824h)) && oy0.f.a(this.f411825i, upVar.f411825i) && oy0.f.a(Integer.valueOf(this.f411826m), Integer.valueOf(upVar.f411826m)) && oy0.f.a(this.f411827n, upVar.f411827n) && oy0.f.a(this.f411828o, upVar.f411828o) && oy0.f.a(this.f411829p, upVar.f411829p) && oy0.f.a(this.f411830q, upVar.f411830q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411825i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f411820d);
            String str = this.f411821e;
            if (str != null) {
                aVar.j(3, str);
            }
            fl5.c cVar = this.f411822f;
            if (cVar != null) {
                aVar.i(4, cVar.computeSize());
                this.f411822f.writeFields(aVar);
            }
            aVar.h(5, this.f411823g);
            aVar.e(6, this.f411824h);
            aVar.g(7, 1, linkedList);
            aVar.e(8, this.f411826m);
            String str2 = this.f411827n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f411828o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            String str4 = this.f411829p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f411830q;
            if (str5 == null) {
                return 0;
            }
            aVar.j(12, str5);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411820d);
            String str6 = this.f411821e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            fl5.c cVar2 = this.f411822f;
            if (cVar2 != null) {
                i17 += gl5.a.i(4, cVar2.computeSize());
            }
            int iH = i17 + gl5.a.h(5, this.f411823g) + gl5.a.e(6, this.f411824h) + gl5.a.g(7, 1, linkedList) + gl5.a.e(8, this.f411826m);
            String str7 = this.f411827n;
            if (str7 != null) {
                iH += gl5.a.j(9, str7);
            }
            String str8 = this.f411828o;
            if (str8 != null) {
                iH += gl5.a.j(10, str8);
            }
            String str9 = this.f411829p;
            if (str9 != null) {
                iH += gl5.a.j(11, str9);
            }
            String str10 = this.f411830q;
            return str10 != null ? iH + gl5.a.j(12, str10) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        up upVar = (up) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    upVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                upVar.f411820d = aVar3.g(iIntValue);
                return 0;
            case 3:
                upVar.f411821e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fl5.c cVar3 = new fl5.c();
                    if (bArr3 != null && bArr3.length > 0) {
                        cVar3.parseFrom(bArr3);
                    }
                    upVar.f411822f = cVar3;
                }
                return 0;
            case 5:
                upVar.f411823g = aVar3.i(iIntValue);
                return 0;
            case 6:
                upVar.f411824h = aVar3.g(iIntValue);
                return 0;
            case 7:
                upVar.f411825i.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                upVar.f411826m = aVar3.g(iIntValue);
                return 0;
            case 9:
                upVar.f411827n = aVar3.k(iIntValue);
                return 0;
            case 10:
                upVar.f411828o = aVar3.k(iIntValue);
                return 0;
            case 11:
                upVar.f411829p = aVar3.k(iIntValue);
                return 0;
            case 12:
                upVar.f411830q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
