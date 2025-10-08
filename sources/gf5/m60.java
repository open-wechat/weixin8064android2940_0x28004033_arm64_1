package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242226d;

    /* renamed from: e, reason: collision with root package name */
    public String f242227e;

    /* renamed from: f, reason: collision with root package name */
    public String f242228f;

    /* renamed from: g, reason: collision with root package name */
    public String f242229g;

    /* renamed from: h, reason: collision with root package name */
    public String f242230h;

    /* renamed from: i, reason: collision with root package name */
    public String f242231i;

    /* renamed from: m, reason: collision with root package name */
    public x5 f242232m;

    /* renamed from: n, reason: collision with root package name */
    public int f242233n;

    /* renamed from: o, reason: collision with root package name */
    public String f242234o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f242235p = new boolean[10];

    static {
        new m60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m60 parseFrom(byte[] bArr) {
        return (m60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) fVar;
        return oy0.f.a(Integer.valueOf(this.f242226d), Integer.valueOf(m60Var.f242226d)) && oy0.f.a(this.f242227e, m60Var.f242227e) && oy0.f.a(this.f242228f, m60Var.f242228f) && oy0.f.a(this.f242229g, m60Var.f242229g) && oy0.f.a(this.f242230h, m60Var.f242230h) && oy0.f.a(this.f242231i, m60Var.f242231i) && oy0.f.a(this.f242232m, m60Var.f242232m) && oy0.f.a(Integer.valueOf(this.f242233n), Integer.valueOf(m60Var.f242233n)) && oy0.f.a(this.f242234o, m60Var.f242234o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242235p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242226d);
            }
            String str = this.f242227e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f242228f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f242229g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f242230h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f242231i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            x5 x5Var = this.f242232m;
            if (x5Var != null && zArr[7]) {
                aVar.i(7, x5Var.computeSize());
                this.f242232m.writeFields(aVar);
            }
            if (zArr[8]) {
                aVar.e(8, this.f242233n);
            }
            String str6 = this.f242234o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242226d) : 0;
            String str7 = this.f242227e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f242228f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f242229g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f242230h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f242231i;
            if (str11 != null && zArr[6]) {
                iE += gl5.a.j(6, str11);
            }
            x5 x5Var2 = this.f242232m;
            if (x5Var2 != null && zArr[7]) {
                iE += gl5.a.i(7, x5Var2.computeSize());
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f242233n);
            }
            String str12 = this.f242234o;
            return (str12 == null || !zArr[9]) ? iE : iE + gl5.a.j(9, str12);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242226d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242227e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242228f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242229g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242230h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242231i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x5 x5Var3 = new x5();
                    if (bArr != null && bArr.length > 0) {
                        x5Var3.parseFrom(bArr);
                    }
                    this.f242232m = x5Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f242233n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242234o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
