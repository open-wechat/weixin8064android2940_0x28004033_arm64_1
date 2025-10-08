package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ba extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public aa f238534d;

    /* renamed from: e, reason: collision with root package name */
    public int f238535e;

    /* renamed from: f, reason: collision with root package name */
    public String f238536f;

    /* renamed from: g, reason: collision with root package name */
    public int f238537g;

    /* renamed from: h, reason: collision with root package name */
    public int f238538h;

    /* renamed from: i, reason: collision with root package name */
    public int f238539i;

    /* renamed from: m, reason: collision with root package name */
    public int f238540m;

    /* renamed from: n, reason: collision with root package name */
    public int f238541n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f238542o = new boolean[9];

    static {
        new ba();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ba parseFrom(byte[] bArr) {
        return (ba) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ba)) {
            return false;
        }
        ba baVar = (ba) fVar;
        return oy0.f.a(this.f238534d, baVar.f238534d) && oy0.f.a(Integer.valueOf(this.f238535e), Integer.valueOf(baVar.f238535e)) && oy0.f.a(this.f238536f, baVar.f238536f) && oy0.f.a(Integer.valueOf(this.f238537g), Integer.valueOf(baVar.f238537g)) && oy0.f.a(Integer.valueOf(this.f238538h), Integer.valueOf(baVar.f238538h)) && oy0.f.a(Integer.valueOf(this.f238539i), Integer.valueOf(baVar.f238539i)) && oy0.f.a(Integer.valueOf(this.f238540m), Integer.valueOf(baVar.f238540m)) && oy0.f.a(Integer.valueOf(this.f238541n), Integer.valueOf(baVar.f238541n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ba();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238542o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aa aaVar = this.f238534d;
            if (aaVar != null && zArr[1]) {
                aVar.i(1, aaVar.computeSize());
                this.f238534d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238535e);
            }
            String str = this.f238536f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238537g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238538h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238539i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238540m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238541n);
            }
            return 0;
        }
        if (i16 == 1) {
            aa aaVar2 = this.f238534d;
            if (aaVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, aaVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f238535e);
            }
            String str2 = this.f238536f;
            if (str2 != null && zArr[3]) {
                iE += gl5.a.j(3, str2);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238537g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f238538h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f238539i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f238540m);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f238541n) : iE;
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    aa aaVar3 = new aa();
                    if (bArr != null && bArr.length > 0) {
                        aaVar3.parseFrom(bArr);
                    }
                    this.f238534d = aaVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f238535e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238536f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238537g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238538h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238539i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238540m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238541n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
