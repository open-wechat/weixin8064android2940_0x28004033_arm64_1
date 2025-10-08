package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vj0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412567d;

    /* renamed from: e, reason: collision with root package name */
    public String f412568e;

    /* renamed from: f, reason: collision with root package name */
    public String f412569f;

    /* renamed from: g, reason: collision with root package name */
    public String f412570g;

    /* renamed from: h, reason: collision with root package name */
    public String f412571h;

    /* renamed from: i, reason: collision with root package name */
    public long f412572i;

    /* renamed from: m, reason: collision with root package name */
    public double f412573m;

    /* renamed from: n, reason: collision with root package name */
    public double f412574n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412575o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vj0)) {
            return false;
        }
        vj0 vj0Var = (vj0) fVar;
        return oy0.f.a(this.BaseRequest, vj0Var.BaseRequest) && oy0.f.a(this.f412567d, vj0Var.f412567d) && oy0.f.a(this.f412568e, vj0Var.f412568e) && oy0.f.a(this.f412569f, vj0Var.f412569f) && oy0.f.a(this.f412570g, vj0Var.f412570g) && oy0.f.a(this.f412571h, vj0Var.f412571h) && oy0.f.a(Long.valueOf(this.f412572i), Long.valueOf(vj0Var.f412572i)) && oy0.f.a(Double.valueOf(this.f412573m), Double.valueOf(vj0Var.f412573m)) && oy0.f.a(Double.valueOf(this.f412574n), Double.valueOf(vj0Var.f412574n)) && oy0.f.a(this.f412575o, vj0Var.f412575o);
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
            String str = this.f412567d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412568e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412569f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412570g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412571h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.h(7, this.f412572i);
            aVar.c(8, this.f412573m);
            aVar.c(9, this.f412574n);
            com.tencent.mm.protobuf.g gVar = this.f412575o;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f412567d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f412568e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f412569f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f412570g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f412571h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iH = i17 + gl5.a.h(7, this.f412572i) + gl5.a.c(8, this.f412573m) + gl5.a.c(9, this.f412574n);
            com.tencent.mm.protobuf.g gVar2 = this.f412575o;
            return gVar2 != null ? iH + gl5.a.b(10, gVar2) : iH;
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
        vj0 vj0Var = (vj0) objArr[1];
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
                    vj0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vj0Var.f412567d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vj0Var.f412568e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vj0Var.f412569f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vj0Var.f412570g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vj0Var.f412571h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vj0Var.f412572i = aVar3.i(iIntValue);
                return 0;
            case 8:
                vj0Var.f412573m = aVar3.e(iIntValue);
                return 0;
            case 9:
                vj0Var.f412574n = aVar3.e(iIntValue);
                return 0;
            case 10:
                vj0Var.f412575o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
