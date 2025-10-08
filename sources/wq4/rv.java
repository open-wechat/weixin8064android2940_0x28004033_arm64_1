package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class rv extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409313d;

    /* renamed from: e, reason: collision with root package name */
    public String f409314e;

    /* renamed from: f, reason: collision with root package name */
    public long f409315f;

    /* renamed from: g, reason: collision with root package name */
    public String f409316g;

    /* renamed from: h, reason: collision with root package name */
    public String f409317h;

    /* renamed from: i, reason: collision with root package name */
    public int f409318i;

    /* renamed from: m, reason: collision with root package name */
    public String f409319m;

    /* renamed from: n, reason: collision with root package name */
    public String f409320n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rv)) {
            return false;
        }
        rv rvVar = (rv) fVar;
        return oy0.f.a(this.BaseRequest, rvVar.BaseRequest) && oy0.f.a(this.f409313d, rvVar.f409313d) && oy0.f.a(this.f409314e, rvVar.f409314e) && oy0.f.a(Long.valueOf(this.f409315f), Long.valueOf(rvVar.f409315f)) && oy0.f.a(this.f409316g, rvVar.f409316g) && oy0.f.a(this.f409317h, rvVar.f409317h) && oy0.f.a(Integer.valueOf(this.f409318i), Integer.valueOf(rvVar.f409318i)) && oy0.f.a(this.f409319m, rvVar.f409319m) && oy0.f.a(this.f409320n, rvVar.f409320n);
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
            String str = this.f409313d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409314e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f409315f);
            String str3 = this.f409316g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f409317h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f409318i);
            String str5 = this.f409319m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f409320n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f409313d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f409314e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            int iH = i17 + gl5.a.h(4, this.f409315f);
            String str9 = this.f409316g;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            String str10 = this.f409317h;
            if (str10 != null) {
                iH += gl5.a.j(6, str10);
            }
            int iE = iH + gl5.a.e(7, this.f409318i);
            String str11 = this.f409319m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f409320n;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        rv rvVar = (rv) objArr[1];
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
                    rvVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rvVar.f409313d = aVar3.k(iIntValue);
                return 0;
            case 3:
                rvVar.f409314e = aVar3.k(iIntValue);
                return 0;
            case 4:
                rvVar.f409315f = aVar3.i(iIntValue);
                return 0;
            case 5:
                rvVar.f409316g = aVar3.k(iIntValue);
                return 0;
            case 6:
                rvVar.f409317h = aVar3.k(iIntValue);
                return 0;
            case 7:
                rvVar.f409318i = aVar3.g(iIntValue);
                return 0;
            case 8:
                rvVar.f409319m = aVar3.k(iIntValue);
                return 0;
            case 9:
                rvVar.f409320n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
