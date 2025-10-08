package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245622d;

    /* renamed from: e, reason: collision with root package name */
    public e30 f245623e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245624f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f245625g;

    /* renamed from: h, reason: collision with root package name */
    public int f245626h;

    /* renamed from: i, reason: collision with root package name */
    public int f245627i;

    /* renamed from: m, reason: collision with root package name */
    public String f245628m;

    /* renamed from: n, reason: collision with root package name */
    public int f245629n;

    /* renamed from: o, reason: collision with root package name */
    public sx f245630o;

    /* renamed from: p, reason: collision with root package name */
    public int f245631p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f245632q = new boolean[11];

    static {
        new vx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vx parseFrom(byte[] bArr) {
        return (vx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vx)) {
            return false;
        }
        vx vxVar = (vx) fVar;
        return oy0.f.a(Long.valueOf(this.f245622d), Long.valueOf(vxVar.f245622d)) && oy0.f.a(this.f245623e, vxVar.f245623e) && oy0.f.a(Boolean.valueOf(this.f245624f), Boolean.valueOf(vxVar.f245624f)) && oy0.f.a(Boolean.valueOf(this.f245625g), Boolean.valueOf(vxVar.f245625g)) && oy0.f.a(Integer.valueOf(this.f245626h), Integer.valueOf(vxVar.f245626h)) && oy0.f.a(Integer.valueOf(this.f245627i), Integer.valueOf(vxVar.f245627i)) && oy0.f.a(this.f245628m, vxVar.f245628m) && oy0.f.a(Integer.valueOf(this.f245629n), Integer.valueOf(vxVar.f245629n)) && oy0.f.a(this.f245630o, vxVar.f245630o) && oy0.f.a(Integer.valueOf(this.f245631p), Integer.valueOf(vxVar.f245631p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245632q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245622d);
            }
            e30 e30Var = this.f245623e;
            if (e30Var != null && zArr[2]) {
                aVar.i(2, e30Var.computeSize());
                this.f245623e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.a(3, this.f245624f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f245625g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245626h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245627i);
            }
            String str = this.f245628m;
            if (str != null && zArr[7]) {
                aVar.j(7, str);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245629n);
            }
            sx sxVar = this.f245630o;
            if (sxVar != null && zArr[9]) {
                aVar.i(9, sxVar.computeSize());
                this.f245630o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f245631p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245622d) : 0;
            e30 e30Var2 = this.f245623e;
            if (e30Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, e30Var2.computeSize());
            }
            if (zArr[3]) {
                iH += gl5.a.a(3, this.f245624f);
            }
            if (zArr[4]) {
                iH += gl5.a.a(4, this.f245625g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f245626h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f245627i);
            }
            String str2 = this.f245628m;
            if (str2 != null && zArr[7]) {
                iH += gl5.a.j(7, str2);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f245629n);
            }
            sx sxVar2 = this.f245630o;
            if (sxVar2 != null && zArr[9]) {
                iH += gl5.a.i(9, sxVar2.computeSize());
            }
            return zArr[10] ? iH + gl5.a.e(10, this.f245631p) : iH;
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
                this.f245622d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e30 e30Var3 = new e30();
                    if (bArr != null && bArr.length > 0) {
                        e30Var3.parseFrom(bArr);
                    }
                    this.f245623e = e30Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f245624f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245625g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245626h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245627i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245628m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245629n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sx sxVar3 = new sx();
                    if (bArr2 != null && bArr2.length > 0) {
                        sxVar3.parseFrom(bArr2);
                    }
                    this.f245630o = sxVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f245631p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
