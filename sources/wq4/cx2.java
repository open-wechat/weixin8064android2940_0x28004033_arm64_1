package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cx2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396849d;

    /* renamed from: e, reason: collision with root package name */
    public String f396850e;

    /* renamed from: f, reason: collision with root package name */
    public String f396851f;

    /* renamed from: g, reason: collision with root package name */
    public String f396852g;

    /* renamed from: h, reason: collision with root package name */
    public String f396853h;

    /* renamed from: i, reason: collision with root package name */
    public mx2 f396854i;

    /* renamed from: m, reason: collision with root package name */
    public int f396855m;

    /* renamed from: n, reason: collision with root package name */
    public String f396856n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cx2)) {
            return false;
        }
        cx2 cx2Var = (cx2) fVar;
        return oy0.f.a(this.f396849d, cx2Var.f396849d) && oy0.f.a(this.f396850e, cx2Var.f396850e) && oy0.f.a(this.f396851f, cx2Var.f396851f) && oy0.f.a(this.f396852g, cx2Var.f396852g) && oy0.f.a(this.f396853h, cx2Var.f396853h) && oy0.f.a(this.f396854i, cx2Var.f396854i) && oy0.f.a(Integer.valueOf(this.f396855m), Integer.valueOf(cx2Var.f396855m)) && oy0.f.a(this.f396856n, cx2Var.f396856n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396849d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396850e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396851f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396852g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f396853h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            mx2 mx2Var = this.f396854i;
            if (mx2Var != null) {
                aVar.i(6, mx2Var.computeSize());
                this.f396854i.writeFields(aVar);
            }
            aVar.e(7, this.f396855m);
            String str6 = this.f396856n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f396849d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f396850e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f396851f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f396852g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f396853h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            mx2 mx2Var2 = this.f396854i;
            if (mx2Var2 != null) {
                iJ += gl5.a.i(6, mx2Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(7, this.f396855m);
            String str12 = this.f396856n;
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
        cx2 cx2Var = (cx2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cx2Var.f396849d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cx2Var.f396850e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cx2Var.f396851f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cx2Var.f396852g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cx2Var.f396853h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mx2 mx2Var3 = new mx2();
                    if (bArr != null && bArr.length > 0) {
                        mx2Var3.parseFrom(bArr);
                    }
                    cx2Var.f396854i = mx2Var3;
                }
                return 0;
            case 7:
                cx2Var.f396855m = aVar3.g(iIntValue);
                return 0;
            case 8:
                cx2Var.f396856n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
