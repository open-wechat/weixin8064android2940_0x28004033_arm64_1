package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f408713d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f408714e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f408715f;

    /* renamed from: g, reason: collision with root package name */
    public int f408716g;

    /* renamed from: h, reason: collision with root package name */
    public String f408717h;

    /* renamed from: i, reason: collision with root package name */
    public String f408718i;

    /* renamed from: m, reason: collision with root package name */
    public long f408719m;

    /* renamed from: n, reason: collision with root package name */
    public String f408720n;

    /* renamed from: o, reason: collision with root package name */
    public String f408721o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) fVar;
        return oy0.f.a(this.f408713d, r40Var.f408713d) && oy0.f.a(Integer.valueOf(this.f408714e), Integer.valueOf(r40Var.f408714e)) && oy0.f.a(Boolean.valueOf(this.f408715f), Boolean.valueOf(r40Var.f408715f)) && oy0.f.a(Integer.valueOf(this.f408716g), Integer.valueOf(r40Var.f408716g)) && oy0.f.a(this.f408717h, r40Var.f408717h) && oy0.f.a(this.f408718i, r40Var.f408718i) && oy0.f.a(Long.valueOf(this.f408719m), Long.valueOf(r40Var.f408719m)) && oy0.f.a(this.f408720n, r40Var.f408720n) && oy0.f.a(this.f408721o, r40Var.f408721o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, this.f408713d);
            aVar.e(2, this.f408714e);
            aVar.a(3, this.f408715f);
            aVar.e(4, this.f408716g);
            String str = this.f408717h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f408718i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.h(7, this.f408719m);
            String str3 = this.f408720n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f408721o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, this.f408713d) + 0 + gl5.a.e(2, this.f408714e) + gl5.a.a(3, this.f408715f) + gl5.a.e(4, this.f408716g);
            String str5 = this.f408717h;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            String str6 = this.f408718i;
            if (str6 != null) {
                iG += gl5.a.j(6, str6);
            }
            int iH = iG + gl5.a.h(7, this.f408719m);
            String str7 = this.f408720n;
            if (str7 != null) {
                iH += gl5.a.j(8, str7);
            }
            String str8 = this.f408721o;
            return str8 != null ? iH + gl5.a.j(9, str8) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408713d.clear();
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
        r40 r40Var = (r40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r40Var.f408713d.add(aVar3.k(iIntValue));
                return 0;
            case 2:
                r40Var.f408714e = aVar3.g(iIntValue);
                return 0;
            case 3:
                r40Var.f408715f = aVar3.c(iIntValue);
                return 0;
            case 4:
                r40Var.f408716g = aVar3.g(iIntValue);
                return 0;
            case 5:
                r40Var.f408717h = aVar3.k(iIntValue);
                return 0;
            case 6:
                r40Var.f408718i = aVar3.k(iIntValue);
                return 0;
            case 7:
                r40Var.f408719m = aVar3.i(iIntValue);
                return 0;
            case 8:
                r40Var.f408720n = aVar3.k(iIntValue);
                return 0;
            case 9:
                r40Var.f408721o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
