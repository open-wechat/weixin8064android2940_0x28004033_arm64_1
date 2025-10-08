package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240868d;

    /* renamed from: f, reason: collision with root package name */
    public String f240870f;

    /* renamed from: g, reason: collision with root package name */
    public int f240871g;

    /* renamed from: h, reason: collision with root package name */
    public long f240872h;

    /* renamed from: i, reason: collision with root package name */
    public int f240873i;

    /* renamed from: m, reason: collision with root package name */
    public int f240874m;

    /* renamed from: n, reason: collision with root package name */
    public String f240875n;

    /* renamed from: o, reason: collision with root package name */
    public String f240876o;

    /* renamed from: p, reason: collision with root package name */
    public d70 f240877p;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f240869e = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f240878q = new boolean[11];

    static {
        new i30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i30 parseFrom(byte[] bArr) {
        return (i30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i30)) {
            return false;
        }
        i30 i30Var = (i30) fVar;
        return oy0.f.a(this.f240868d, i30Var.f240868d) && oy0.f.a(this.f240869e, i30Var.f240869e) && oy0.f.a(this.f240870f, i30Var.f240870f) && oy0.f.a(Integer.valueOf(this.f240871g), Integer.valueOf(i30Var.f240871g)) && oy0.f.a(Long.valueOf(this.f240872h), Long.valueOf(i30Var.f240872h)) && oy0.f.a(Integer.valueOf(this.f240873i), Integer.valueOf(i30Var.f240873i)) && oy0.f.a(Integer.valueOf(this.f240874m), Integer.valueOf(i30Var.f240874m)) && oy0.f.a(this.f240875n, i30Var.f240875n) && oy0.f.a(this.f240876o, i30Var.f240876o) && oy0.f.a(this.f240877p, i30Var.f240877p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240878q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240868d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f240869e);
            String str2 = this.f240870f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240871g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f240872h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240873i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240874m);
            }
            String str3 = this.f240875n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            String str4 = this.f240876o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            d70 d70Var = this.f240877p;
            if (d70Var != null && zArr[10]) {
                aVar.i(10, d70Var.computeSize());
                this.f240877p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240868d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            int iG = iJ + gl5.a.g(2, 8, this.f240869e);
            String str6 = this.f240870f;
            if (str6 != null && zArr[3]) {
                iG += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f240871g);
            }
            if (zArr[5]) {
                iG += gl5.a.h(5, this.f240872h);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f240873i);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f240874m);
            }
            String str7 = this.f240875n;
            if (str7 != null && zArr[8]) {
                iG += gl5.a.j(8, str7);
            }
            String str8 = this.f240876o;
            if (str8 != null && zArr[9]) {
                iG += gl5.a.j(9, str8);
            }
            d70 d70Var2 = this.f240877p;
            return (d70Var2 == null || !zArr[10]) ? iG : iG + gl5.a.i(10, d70Var2.computeSize());
        }
        if (i16 == 2) {
            this.f240869e.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f240868d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l30 l30Var = new l30();
                    if (bArr != null && bArr.length > 0) {
                        l30Var.parseFrom(bArr);
                    }
                    this.f240869e.add(l30Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f240870f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240871g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240872h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240873i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240874m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240875n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240876o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    d70 d70Var3 = new d70();
                    if (bArr2 != null && bArr2.length > 0) {
                        d70Var3.parseFrom(bArr2);
                    }
                    this.f240877p = d70Var3;
                }
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
