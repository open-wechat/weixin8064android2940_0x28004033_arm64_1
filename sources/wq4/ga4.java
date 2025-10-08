package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ga4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399741d;

    /* renamed from: e, reason: collision with root package name */
    public String f399742e;

    /* renamed from: f, reason: collision with root package name */
    public int f399743f;

    /* renamed from: g, reason: collision with root package name */
    public int f399744g;

    /* renamed from: h, reason: collision with root package name */
    public String f399745h;

    /* renamed from: i, reason: collision with root package name */
    public long f399746i;

    /* renamed from: m, reason: collision with root package name */
    public String f399747m;

    /* renamed from: n, reason: collision with root package name */
    public int f399748n;

    /* renamed from: o, reason: collision with root package name */
    public int f399749o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ga4)) {
            return false;
        }
        ga4 ga4Var = (ga4) fVar;
        return oy0.f.a(this.BaseRequest, ga4Var.BaseRequest) && oy0.f.a(this.f399741d, ga4Var.f399741d) && oy0.f.a(this.f399742e, ga4Var.f399742e) && oy0.f.a(Integer.valueOf(this.f399743f), Integer.valueOf(ga4Var.f399743f)) && oy0.f.a(Integer.valueOf(this.f399744g), Integer.valueOf(ga4Var.f399744g)) && oy0.f.a(this.f399745h, ga4Var.f399745h) && oy0.f.a(Long.valueOf(this.f399746i), Long.valueOf(ga4Var.f399746i)) && oy0.f.a(this.f399747m, ga4Var.f399747m) && oy0.f.a(Integer.valueOf(this.f399748n), Integer.valueOf(ga4Var.f399748n)) && oy0.f.a(Integer.valueOf(this.f399749o), Integer.valueOf(ga4Var.f399749o));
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
            String str = this.f399741d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399742e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f399743f);
            aVar.e(5, this.f399744g);
            String str3 = this.f399745h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f399746i);
            String str4 = this.f399747m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f399748n);
            aVar.e(11, this.f399749o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f399741d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f399742e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f399743f) + gl5.a.e(5, this.f399744g);
            String str7 = this.f399745h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iH = iE + gl5.a.h(7, this.f399746i);
            String str8 = this.f399747m;
            if (str8 != null) {
                iH += gl5.a.j(8, str8);
            }
            return iH + gl5.a.e(9, this.f399748n) + gl5.a.e(11, this.f399749o);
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
        ga4 ga4Var = (ga4) objArr[1];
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
                    ga4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ga4Var.f399741d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ga4Var.f399742e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ga4Var.f399743f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ga4Var.f399744g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ga4Var.f399745h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ga4Var.f399746i = aVar3.i(iIntValue);
                return 0;
            case 8:
                ga4Var.f399747m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ga4Var.f399748n = aVar3.g(iIntValue);
                return 0;
            case 10:
            default:
                return -1;
            case 11:
                ga4Var.f399749o = aVar3.g(iIntValue);
                return 0;
        }
    }
}
