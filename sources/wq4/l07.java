package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l07 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403640d;

    /* renamed from: e, reason: collision with root package name */
    public int f403641e;

    /* renamed from: f, reason: collision with root package name */
    public int f403642f;

    /* renamed from: g, reason: collision with root package name */
    public long f403643g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f403644h;

    /* renamed from: i, reason: collision with root package name */
    public String f403645i;

    /* renamed from: m, reason: collision with root package name */
    public d17 f403646m;

    /* renamed from: n, reason: collision with root package name */
    public String f403647n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l07)) {
            return false;
        }
        l07 l07Var = (l07) fVar;
        return oy0.f.a(this.f403640d, l07Var.f403640d) && oy0.f.a(Integer.valueOf(this.f403641e), Integer.valueOf(l07Var.f403641e)) && oy0.f.a(Integer.valueOf(this.f403642f), Integer.valueOf(l07Var.f403642f)) && oy0.f.a(Long.valueOf(this.f403643g), Long.valueOf(l07Var.f403643g)) && oy0.f.a(Boolean.valueOf(this.f403644h), Boolean.valueOf(l07Var.f403644h)) && oy0.f.a(this.f403645i, l07Var.f403645i) && oy0.f.a(this.f403646m, l07Var.f403646m) && oy0.f.a(this.f403647n, l07Var.f403647n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403640d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403641e);
            aVar.e(3, this.f403642f);
            aVar.h(4, this.f403643g);
            aVar.a(5, this.f403644h);
            String str2 = this.f403645i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            d17 d17Var = this.f403646m;
            if (d17Var != null) {
                aVar.i(10, d17Var.computeSize());
                this.f403646m.writeFields(aVar);
            }
            String str3 = this.f403647n;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f403640d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f403641e) + gl5.a.e(3, this.f403642f) + gl5.a.h(4, this.f403643g) + gl5.a.a(5, this.f403644h);
            String str5 = this.f403645i;
            if (str5 != null) {
                iJ += gl5.a.j(6, str5);
            }
            d17 d17Var2 = this.f403646m;
            if (d17Var2 != null) {
                iJ += gl5.a.i(10, d17Var2.computeSize());
            }
            String str6 = this.f403647n;
            return str6 != null ? iJ + gl5.a.j(11, str6) : iJ;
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
        l07 l07Var = (l07) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 10) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                d17 d17Var3 = new d17();
                if (bArr != null && bArr.length > 0) {
                    d17Var3.parseFrom(bArr);
                }
                l07Var.f403646m = d17Var3;
            }
            return 0;
        }
        if (iIntValue == 11) {
            l07Var.f403647n = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                l07Var.f403640d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l07Var.f403641e = aVar3.g(iIntValue);
                return 0;
            case 3:
                l07Var.f403642f = aVar3.g(iIntValue);
                return 0;
            case 4:
                l07Var.f403643g = aVar3.i(iIntValue);
                return 0;
            case 5:
                l07Var.f403644h = aVar3.c(iIntValue);
                return 0;
            case 6:
                l07Var.f403645i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
