package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238462d;

    /* renamed from: e, reason: collision with root package name */
    public String f238463e;

    /* renamed from: f, reason: collision with root package name */
    public int f238464f;

    /* renamed from: g, reason: collision with root package name */
    public int f238465g;

    /* renamed from: h, reason: collision with root package name */
    public String f238466h;

    /* renamed from: i, reason: collision with root package name */
    public String f238467i;

    /* renamed from: m, reason: collision with root package name */
    public oz f238468m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f238469n = new boolean[8];

    static {
        new b20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b20 parseFrom(byte[] bArr) {
        return (b20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b20)) {
            return false;
        }
        b20 b20Var = (b20) fVar;
        return oy0.f.a(Integer.valueOf(this.f238462d), Integer.valueOf(b20Var.f238462d)) && oy0.f.a(this.f238463e, b20Var.f238463e) && oy0.f.a(Integer.valueOf(this.f238464f), Integer.valueOf(b20Var.f238464f)) && oy0.f.a(Integer.valueOf(this.f238465g), Integer.valueOf(b20Var.f238465g)) && oy0.f.a(this.f238466h, b20Var.f238466h) && oy0.f.a(this.f238467i, b20Var.f238467i) && oy0.f.a(this.f238468m, b20Var.f238468m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238469n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238462d);
            }
            String str = this.f238463e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238464f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238465g);
            }
            String str2 = this.f238466h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f238467i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            oz ozVar = this.f238468m;
            if (ozVar != null && zArr[7]) {
                aVar.i(7, ozVar.computeSize());
                this.f238468m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238462d) : 0;
            String str4 = this.f238463e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238464f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238465g);
            }
            String str5 = this.f238466h;
            if (str5 != null && zArr[5]) {
                iE += gl5.a.j(5, str5);
            }
            String str6 = this.f238467i;
            if (str6 != null && zArr[6]) {
                iE += gl5.a.j(6, str6);
            }
            oz ozVar2 = this.f238468m;
            return (ozVar2 == null || !zArr[7]) ? iE : iE + gl5.a.i(7, ozVar2.computeSize());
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
                this.f238462d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238463e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238464f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238465g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238466h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238467i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oz ozVar3 = new oz();
                    if (bArr != null && bArr.length > 0) {
                        ozVar3.parseFrom(bArr);
                    }
                    this.f238468m = ozVar3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
