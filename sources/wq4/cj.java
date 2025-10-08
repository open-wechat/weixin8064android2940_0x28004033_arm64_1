package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396447d;

    /* renamed from: e, reason: collision with root package name */
    public String f396448e;

    /* renamed from: f, reason: collision with root package name */
    public int f396449f;

    /* renamed from: g, reason: collision with root package name */
    public String f396450g;

    /* renamed from: h, reason: collision with root package name */
    public int f396451h;

    /* renamed from: i, reason: collision with root package name */
    public String f396452i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f396453m;

    /* renamed from: n, reason: collision with root package name */
    public du6 f396454n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cj)) {
            return false;
        }
        cj cjVar = (cj) fVar;
        return oy0.f.a(this.f396447d, cjVar.f396447d) && oy0.f.a(this.f396448e, cjVar.f396448e) && oy0.f.a(Integer.valueOf(this.f396449f), Integer.valueOf(cjVar.f396449f)) && oy0.f.a(this.f396450g, cjVar.f396450g) && oy0.f.a(Integer.valueOf(this.f396451h), Integer.valueOf(cjVar.f396451h)) && oy0.f.a(this.f396452i, cjVar.f396452i) && oy0.f.a(Boolean.valueOf(this.f396453m), Boolean.valueOf(cjVar.f396453m)) && oy0.f.a(this.f396454n, cjVar.f396454n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396447d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396448e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f396449f);
            String str3 = this.f396450g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f396451h);
            String str4 = this.f396452i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.f396453m);
            du6 du6Var = this.f396454n;
            if (du6Var != null) {
                aVar.i(8, du6Var.computeSize());
                this.f396454n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f396447d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f396448e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f396449f);
            String str7 = this.f396450g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iE2 = iE + gl5.a.e(5, this.f396451h);
            String str8 = this.f396452i;
            if (str8 != null) {
                iE2 += gl5.a.j(6, str8);
            }
            int iA = iE2 + gl5.a.a(7, this.f396453m);
            du6 du6Var2 = this.f396454n;
            return du6Var2 != null ? iA + gl5.a.i(8, du6Var2.computeSize()) : iA;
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
        cj cjVar = (cj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cjVar.f396447d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cjVar.f396448e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cjVar.f396449f = aVar3.g(iIntValue);
                return 0;
            case 4:
                cjVar.f396450g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cjVar.f396451h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cjVar.f396452i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cjVar.f396453m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    du6 du6Var3 = new du6();
                    if (bArr != null && bArr.length > 0) {
                        du6Var3.parseFrom(bArr);
                    }
                    cjVar.f396454n = du6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
