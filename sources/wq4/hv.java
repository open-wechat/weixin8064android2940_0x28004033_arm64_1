package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401077d;

    /* renamed from: e, reason: collision with root package name */
    public String f401078e;

    /* renamed from: f, reason: collision with root package name */
    public String f401079f;

    /* renamed from: g, reason: collision with root package name */
    public int f401080g;

    /* renamed from: h, reason: collision with root package name */
    public kv f401081h;

    /* renamed from: i, reason: collision with root package name */
    public String f401082i;

    /* renamed from: m, reason: collision with root package name */
    public String f401083m;

    /* renamed from: n, reason: collision with root package name */
    public String f401084n;

    /* renamed from: o, reason: collision with root package name */
    public String f401085o;

    /* renamed from: p, reason: collision with root package name */
    public String f401086p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hv)) {
            return false;
        }
        hv hvVar = (hv) fVar;
        return oy0.f.a(this.BaseResponse, hvVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401077d), Integer.valueOf(hvVar.f401077d)) && oy0.f.a(this.f401078e, hvVar.f401078e) && oy0.f.a(this.f401079f, hvVar.f401079f) && oy0.f.a(Integer.valueOf(this.f401080g), Integer.valueOf(hvVar.f401080g)) && oy0.f.a(this.f401081h, hvVar.f401081h) && oy0.f.a(this.f401082i, hvVar.f401082i) && oy0.f.a(this.f401083m, hvVar.f401083m) && oy0.f.a(this.f401084n, hvVar.f401084n) && oy0.f.a(this.f401085o, hvVar.f401085o) && oy0.f.a(this.f401086p, hvVar.f401086p);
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
            aVar.e(2, this.f401077d);
            String str = this.f401078e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401079f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f401080g);
            kv kvVar = this.f401081h;
            if (kvVar != null) {
                aVar.i(6, kvVar.computeSize());
                this.f401081h.writeFields(aVar);
            }
            String str3 = this.f401082i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f401083m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f401084n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f401085o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f401086p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401077d);
            String str8 = this.f401078e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f401079f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            int iE = i17 + gl5.a.e(5, this.f401080g);
            kv kvVar2 = this.f401081h;
            if (kvVar2 != null) {
                iE += gl5.a.i(6, kvVar2.computeSize());
            }
            String str10 = this.f401082i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f401083m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f401084n;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            String str13 = this.f401085o;
            if (str13 != null) {
                iE += gl5.a.j(10, str13);
            }
            String str14 = this.f401086p;
            return str14 != null ? iE + gl5.a.j(11, str14) : iE;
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
        hv hvVar = (hv) objArr[1];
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
                    hvVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                hvVar.f401077d = aVar3.g(iIntValue);
                return 0;
            case 3:
                hvVar.f401078e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hvVar.f401079f = aVar3.k(iIntValue);
                return 0;
            case 5:
                hvVar.f401080g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kv kvVar3 = new kv();
                    if (bArr2 != null && bArr2.length > 0) {
                        kvVar3.parseFrom(bArr2);
                    }
                    hvVar.f401081h = kvVar3;
                }
                return 0;
            case 7:
                hvVar.f401082i = aVar3.k(iIntValue);
                return 0;
            case 8:
                hvVar.f401083m = aVar3.k(iIntValue);
                return 0;
            case 9:
                hvVar.f401084n = aVar3.k(iIntValue);
                return 0;
            case 10:
                hvVar.f401085o = aVar3.k(iIntValue);
                return 0;
            case 11:
                hvVar.f401086p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
