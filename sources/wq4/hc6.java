package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hc6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400734d;

    /* renamed from: e, reason: collision with root package name */
    public String f400735e;

    /* renamed from: f, reason: collision with root package name */
    public String f400736f;

    /* renamed from: g, reason: collision with root package name */
    public String f400737g;

    /* renamed from: h, reason: collision with root package name */
    public int f400738h;

    /* renamed from: i, reason: collision with root package name */
    public String f400739i;

    /* renamed from: m, reason: collision with root package name */
    public String f400740m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hc6)) {
            return false;
        }
        hc6 hc6Var = (hc6) fVar;
        return oy0.f.a(this.BaseRequest, hc6Var.BaseRequest) && oy0.f.a(this.f400734d, hc6Var.f400734d) && oy0.f.a(this.f400735e, hc6Var.f400735e) && oy0.f.a(this.f400736f, hc6Var.f400736f) && oy0.f.a(this.f400737g, hc6Var.f400737g) && oy0.f.a(Integer.valueOf(this.f400738h), Integer.valueOf(hc6Var.f400738h)) && oy0.f.a(this.f400739i, hc6Var.f400739i) && oy0.f.a(this.f400740m, hc6Var.f400740m);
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
            String str = this.f400734d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400735e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f400736f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f400737g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f400738h);
            String str5 = this.f400739i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f400740m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f400734d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f400735e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f400736f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f400737g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            int iE = i17 + gl5.a.e(6, this.f400738h);
            String str11 = this.f400739i;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f400740m;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        hc6 hc6Var = (hc6) objArr[1];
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
                    hc6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                hc6Var.f400734d = aVar3.k(iIntValue);
                return 0;
            case 3:
                hc6Var.f400735e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hc6Var.f400736f = aVar3.k(iIntValue);
                return 0;
            case 5:
                hc6Var.f400737g = aVar3.k(iIntValue);
                return 0;
            case 6:
                hc6Var.f400738h = aVar3.g(iIntValue);
                return 0;
            case 7:
                hc6Var.f400739i = aVar3.k(iIntValue);
                return 0;
            case 8:
                hc6Var.f400740m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
