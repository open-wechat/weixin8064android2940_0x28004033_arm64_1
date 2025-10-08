package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ps extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243454d;

    /* renamed from: e, reason: collision with root package name */
    public int f243455e;

    /* renamed from: f, reason: collision with root package name */
    public rs f243456f;

    /* renamed from: g, reason: collision with root package name */
    public int f243457g;

    /* renamed from: h, reason: collision with root package name */
    public int f243458h;

    /* renamed from: i, reason: collision with root package name */
    public int f243459i;

    /* renamed from: m, reason: collision with root package name */
    public int f243460m;

    /* renamed from: n, reason: collision with root package name */
    public int f243461n;

    /* renamed from: o, reason: collision with root package name */
    public int f243462o;

    /* renamed from: p, reason: collision with root package name */
    public String f243463p;

    /* renamed from: q, reason: collision with root package name */
    public long f243464q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f243465r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f243466s = new boolean[13];

    static {
        new ps();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ps parseFrom(byte[] bArr) {
        return (ps) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ps)) {
            return false;
        }
        ps psVar = (ps) fVar;
        return oy0.f.a(Long.valueOf(this.f243454d), Long.valueOf(psVar.f243454d)) && oy0.f.a(Integer.valueOf(this.f243455e), Integer.valueOf(psVar.f243455e)) && oy0.f.a(this.f243456f, psVar.f243456f) && oy0.f.a(Integer.valueOf(this.f243457g), Integer.valueOf(psVar.f243457g)) && oy0.f.a(Integer.valueOf(this.f243458h), Integer.valueOf(psVar.f243458h)) && oy0.f.a(Integer.valueOf(this.f243459i), Integer.valueOf(psVar.f243459i)) && oy0.f.a(Integer.valueOf(this.f243460m), Integer.valueOf(psVar.f243460m)) && oy0.f.a(Integer.valueOf(this.f243461n), Integer.valueOf(psVar.f243461n)) && oy0.f.a(Integer.valueOf(this.f243462o), Integer.valueOf(psVar.f243462o)) && oy0.f.a(this.f243463p, psVar.f243463p) && oy0.f.a(Long.valueOf(this.f243464q), Long.valueOf(psVar.f243464q)) && oy0.f.a(Boolean.valueOf(this.f243465r), Boolean.valueOf(psVar.f243465r));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ps();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243466s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243454d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243455e);
            }
            rs rsVar = this.f243456f;
            if (rsVar != null && zArr[3]) {
                aVar.i(3, rsVar.computeSize());
                this.f243456f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243457g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243458h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243459i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243460m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243461n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f243462o);
            }
            String str = this.f243463p;
            if (str != null && zArr[10]) {
                aVar.j(10, str);
            }
            if (zArr[11]) {
                aVar.h(11, this.f243464q);
            }
            if (zArr[12]) {
                aVar.a(12, this.f243465r);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f243454d) : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f243455e);
            }
            rs rsVar2 = this.f243456f;
            if (rsVar2 != null && zArr[3]) {
                iH += gl5.a.i(3, rsVar2.computeSize());
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f243457g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f243458h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f243459i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f243460m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f243461n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f243462o);
            }
            String str2 = this.f243463p;
            if (str2 != null && zArr[10]) {
                iH += gl5.a.j(10, str2);
            }
            if (zArr[11]) {
                iH += gl5.a.h(11, this.f243464q);
            }
            return zArr[12] ? iH + gl5.a.a(12, this.f243465r) : iH;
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
                this.f243454d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243455e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    rs rsVar3 = new rs();
                    if (bArr != null && bArr.length > 0) {
                        rsVar3.parseFrom(bArr);
                    }
                    this.f243456f = rsVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f243457g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243458h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243459i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243460m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243461n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243462o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243463p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243464q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243465r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
