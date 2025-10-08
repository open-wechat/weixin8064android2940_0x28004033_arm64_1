package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239240d;

    /* renamed from: e, reason: collision with root package name */
    public String f239241e;

    /* renamed from: f, reason: collision with root package name */
    public String f239242f;

    /* renamed from: g, reason: collision with root package name */
    public int f239243g;

    /* renamed from: h, reason: collision with root package name */
    public int f239244h;

    /* renamed from: i, reason: collision with root package name */
    public c8 f239245i;

    /* renamed from: m, reason: collision with root package name */
    public String f239246m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f239247n = new boolean[8];

    static {
        new d8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d8 parseFrom(byte[] bArr) {
        return (d8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) fVar;
        return oy0.f.a(this.f239240d, d8Var.f239240d) && oy0.f.a(this.f239241e, d8Var.f239241e) && oy0.f.a(this.f239242f, d8Var.f239242f) && oy0.f.a(Integer.valueOf(this.f239243g), Integer.valueOf(d8Var.f239243g)) && oy0.f.a(Integer.valueOf(this.f239244h), Integer.valueOf(d8Var.f239244h)) && oy0.f.a(this.f239245i, d8Var.f239245i) && oy0.f.a(this.f239246m, d8Var.f239246m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f239247n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239240d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239241e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239242f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239243g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239244h);
            }
            c8 c8Var = this.f239245i;
            if (c8Var != null && zArr[6]) {
                aVar.i(6, c8Var.computeSize());
                this.f239245i.writeFields(aVar);
            }
            String str4 = this.f239246m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f239240d;
            if (str5 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f239241e;
            if (str6 != null && zArr[2]) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f239242f;
            if (str7 != null && zArr[3]) {
                i17 += gl5.a.j(3, str7);
            }
            if (zArr[4]) {
                i17 += gl5.a.e(4, this.f239243g);
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f239244h);
            }
            c8 c8Var2 = this.f239245i;
            if (c8Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, c8Var2.computeSize());
            }
            String str8 = this.f239246m;
            return (str8 == null || !zArr[7]) ? i17 : i17 + gl5.a.j(7, str8);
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
                this.f239240d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239241e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239242f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239243g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239244h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    c8 c8Var3 = new c8();
                    if (bArr != null && bArr.length > 0) {
                        c8Var3.parseFrom(bArr);
                    }
                    this.f239245i = c8Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f239246m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
