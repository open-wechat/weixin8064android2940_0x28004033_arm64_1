package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ew extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f239728d;

    /* renamed from: e */
    public po f239729e;

    /* renamed from: f */
    public int f239730f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f239731g;

    /* renamed from: h */
    public xn f239732h;

    /* renamed from: i */
    public int f239733i;

    /* renamed from: m */
    public String f239734m;

    /* renamed from: n */
    public int f239735n;

    /* renamed from: o */
    public final boolean[] f239736o = new boolean[9];

    static {
        new ew();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ew)) {
            return false;
        }
        ew ewVar = (ew) fVar;
        return oy0.f.a(Long.valueOf(this.f239728d), Long.valueOf(ewVar.f239728d)) && oy0.f.a(this.f239729e, ewVar.f239729e) && oy0.f.a(Integer.valueOf(this.f239730f), Integer.valueOf(ewVar.f239730f)) && oy0.f.a(this.f239731g, ewVar.f239731g) && oy0.f.a(this.f239732h, ewVar.f239732h) && oy0.f.a(Integer.valueOf(this.f239733i), Integer.valueOf(ewVar.f239733i)) && oy0.f.a(this.f239734m, ewVar.f239734m) && oy0.f.a(Integer.valueOf(this.f239735n), Integer.valueOf(ewVar.f239735n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ew();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239736o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f239728d);
            }
            po poVar = this.f239729e;
            if (poVar != null && zArr[2]) {
                aVar.i(2, poVar.computeSize());
                this.f239729e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239730f);
            }
            com.tencent.mm.protobuf.g gVar = this.f239731g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            xn xnVar = this.f239732h;
            if (xnVar != null && zArr[5]) {
                aVar.i(5, xnVar.computeSize());
                this.f239732h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239733i);
            }
            String str = this.f239734m;
            if (str != null && zArr[7]) {
                aVar.j(7, str);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239735n);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f239728d) : 0;
            po poVar2 = this.f239729e;
            if (poVar2 != null && zArr[2]) {
                iH += gl5.a.i(2, poVar2.computeSize());
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f239730f);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239731g;
            if (gVar2 != null && zArr[4]) {
                iH += gl5.a.b(4, gVar2);
            }
            xn xnVar2 = this.f239732h;
            if (xnVar2 != null && zArr[5]) {
                iH += gl5.a.i(5, xnVar2.computeSize());
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f239733i);
            }
            String str2 = this.f239734m;
            if (str2 != null && zArr[7]) {
                iH += gl5.a.j(7, str2);
            }
            return zArr[8] ? iH + gl5.a.e(8, this.f239735n) : iH;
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
                this.f239728d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    po poVar3 = new po();
                    if (bArr != null && bArr.length > 0) {
                        poVar3.parseFrom(bArr);
                    }
                    this.f239729e = poVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f239730f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239731g = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xn xnVar3 = new xn();
                    if (bArr2 != null && bArr2.length > 0) {
                        xnVar3.parseFrom(bArr2);
                    }
                    this.f239732h = xnVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f239733i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239734m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239735n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ew) super.parseFrom(bArr);
    }
}
