package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f413985d;

    /* renamed from: e, reason: collision with root package name */
    public int f413986e;

    /* renamed from: f, reason: collision with root package name */
    public int f413987f;

    /* renamed from: g, reason: collision with root package name */
    public String f413988g;

    /* renamed from: h, reason: collision with root package name */
    public String f413989h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f413990i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f413991m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f413992n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) fVar;
        return oy0.f.a(Long.valueOf(this.f413985d), Long.valueOf(x40Var.f413985d)) && oy0.f.a(Integer.valueOf(this.f413986e), Integer.valueOf(x40Var.f413986e)) && oy0.f.a(Integer.valueOf(this.f413987f), Integer.valueOf(x40Var.f413987f)) && oy0.f.a(this.f413988g, x40Var.f413988g) && oy0.f.a(this.f413989h, x40Var.f413989h) && oy0.f.a(this.f413990i, x40Var.f413990i) && oy0.f.a(this.f413991m, x40Var.f413991m) && oy0.f.a(Boolean.valueOf(this.f413992n), Boolean.valueOf(x40Var.f413992n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413990i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f413985d);
            aVar.e(2, this.f413986e);
            aVar.e(3, this.f413987f);
            String str = this.f413988g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f413989h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.g(6, 1, linkedList);
            String str3 = this.f413991m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.a(8, this.f413992n);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f413985d) + 0 + gl5.a.e(2, this.f413986e) + gl5.a.e(3, this.f413987f);
            String str4 = this.f413988g;
            if (str4 != null) {
                iH += gl5.a.j(4, str4);
            }
            String str5 = this.f413989h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            int iG = iH + gl5.a.g(6, 1, linkedList);
            String str6 = this.f413991m;
            if (str6 != null) {
                iG += gl5.a.j(7, str6);
            }
            return iG + gl5.a.a(8, this.f413992n);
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
        x40 x40Var = (x40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x40Var.f413985d = aVar3.i(iIntValue);
                return 0;
            case 2:
                x40Var.f413986e = aVar3.g(iIntValue);
                return 0;
            case 3:
                x40Var.f413987f = aVar3.g(iIntValue);
                return 0;
            case 4:
                x40Var.f413988g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x40Var.f413989h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x40Var.f413990i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                x40Var.f413991m = aVar3.k(iIntValue);
                return 0;
            case 8:
                x40Var.f413992n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
