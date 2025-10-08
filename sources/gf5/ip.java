package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ip extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241069d;

    /* renamed from: e, reason: collision with root package name */
    public String f241070e;

    /* renamed from: f, reason: collision with root package name */
    public int f241071f;

    /* renamed from: g, reason: collision with root package name */
    public long f241072g;

    /* renamed from: h, reason: collision with root package name */
    public jp f241073h;

    /* renamed from: i, reason: collision with root package name */
    public int f241074i;

    /* renamed from: m, reason: collision with root package name */
    public String f241075m;

    /* renamed from: n, reason: collision with root package name */
    public hp f241076n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f241077o = new boolean[10];

    static {
        new ip();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ip parseFrom(byte[] bArr) {
        return (ip) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) fVar;
        return oy0.f.a(Integer.valueOf(this.f241069d), Integer.valueOf(ipVar.f241069d)) && oy0.f.a(this.f241070e, ipVar.f241070e) && oy0.f.a(Integer.valueOf(this.f241071f), Integer.valueOf(ipVar.f241071f)) && oy0.f.a(Long.valueOf(this.f241072g), Long.valueOf(ipVar.f241072g)) && oy0.f.a(this.f241073h, ipVar.f241073h) && oy0.f.a(Integer.valueOf(this.f241074i), Integer.valueOf(ipVar.f241074i)) && oy0.f.a(this.f241075m, ipVar.f241075m) && oy0.f.a(this.f241076n, ipVar.f241076n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ip();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241077o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241069d);
            }
            String str = this.f241070e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241071f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241072g);
            }
            jp jpVar = this.f241073h;
            if (jpVar != null && zArr[5]) {
                aVar.i(5, jpVar.computeSize());
                this.f241073h.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241074i);
            }
            String str2 = this.f241075m;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            hp hpVar = this.f241076n;
            if (hpVar != null && zArr[9]) {
                aVar.i(9, hpVar.computeSize());
                this.f241076n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241069d) : 0;
            String str3 = this.f241070e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241071f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f241072g);
            }
            jp jpVar2 = this.f241073h;
            if (jpVar2 != null && zArr[5]) {
                iE += gl5.a.i(5, jpVar2.computeSize());
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f241074i);
            }
            String str4 = this.f241075m;
            if (str4 != null && zArr[8]) {
                iE += gl5.a.j(8, str4);
            }
            hp hpVar2 = this.f241076n;
            return (hpVar2 == null || !zArr[9]) ? iE : iE + gl5.a.i(9, hpVar2.computeSize());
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
                this.f241069d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241070e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241071f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241072g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jp jpVar3 = new jp();
                    if (bArr != null && bArr.length > 0) {
                        jpVar3.parseFrom(bArr);
                    }
                    this.f241073h = jpVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                this.f241074i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241075m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    hp hpVar3 = new hp();
                    if (bArr2 != null && bArr2.length > 0) {
                        hpVar3.parseFrom(bArr2);
                    }
                    this.f241076n = hpVar3;
                }
                zArr[9] = true;
                return 0;
        }
    }
}
