package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dc6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397275d;

    /* renamed from: e, reason: collision with root package name */
    public String f397276e;

    /* renamed from: f, reason: collision with root package name */
    public String f397277f;

    /* renamed from: g, reason: collision with root package name */
    public String f397278g;

    /* renamed from: h, reason: collision with root package name */
    public long f397279h;

    /* renamed from: i, reason: collision with root package name */
    public String f397280i;

    /* renamed from: m, reason: collision with root package name */
    public String f397281m;

    /* renamed from: n, reason: collision with root package name */
    public String f397282n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dc6)) {
            return false;
        }
        dc6 dc6Var = (dc6) fVar;
        return oy0.f.a(this.BaseRequest, dc6Var.BaseRequest) && oy0.f.a(this.f397275d, dc6Var.f397275d) && oy0.f.a(this.f397276e, dc6Var.f397276e) && oy0.f.a(this.f397277f, dc6Var.f397277f) && oy0.f.a(this.f397278g, dc6Var.f397278g) && oy0.f.a(Long.valueOf(this.f397279h), Long.valueOf(dc6Var.f397279h)) && oy0.f.a(this.f397280i, dc6Var.f397280i) && oy0.f.a(this.f397281m, dc6Var.f397281m) && oy0.f.a(this.f397282n, dc6Var.f397282n);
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
            String str = this.f397275d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397276e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397277f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f397278g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.h(6, this.f397279h);
            String str5 = this.f397280i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f397281m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f397282n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f397275d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f397276e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f397277f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f397278g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            int iH = i17 + gl5.a.h(6, this.f397279h);
            String str12 = this.f397280i;
            if (str12 != null) {
                iH += gl5.a.j(7, str12);
            }
            String str13 = this.f397281m;
            if (str13 != null) {
                iH += gl5.a.j(8, str13);
            }
            String str14 = this.f397282n;
            return str14 != null ? iH + gl5.a.j(9, str14) : iH;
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
        dc6 dc6Var = (dc6) objArr[1];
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
                    dc6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                dc6Var.f397275d = aVar3.k(iIntValue);
                return 0;
            case 3:
                dc6Var.f397276e = aVar3.k(iIntValue);
                return 0;
            case 4:
                dc6Var.f397277f = aVar3.k(iIntValue);
                return 0;
            case 5:
                dc6Var.f397278g = aVar3.k(iIntValue);
                return 0;
            case 6:
                dc6Var.f397279h = aVar3.i(iIntValue);
                return 0;
            case 7:
                dc6Var.f397280i = aVar3.k(iIntValue);
                return 0;
            case 8:
                dc6Var.f397281m = aVar3.k(iIntValue);
                return 0;
            case 9:
                dc6Var.f397282n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
