package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kf extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f241637d;

    /* renamed from: e */
    public long f241638e;

    /* renamed from: f */
    public int f241639f;

    /* renamed from: g */
    public int f241640g;

    /* renamed from: i */
    public int f241642i;

    /* renamed from: m */
    public long f241643m;

    /* renamed from: n */
    public int f241644n;

    /* renamed from: p */
    public int f241646p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f241647q;

    /* renamed from: r */
    public ff f241648r;

    /* renamed from: s */
    public int f241649s;

    /* renamed from: t */
    public boolean f241650t;

    /* renamed from: u */
    public int f241651u;

    /* renamed from: v */
    public long f241652v;

    /* renamed from: w */
    public int f241653w;

    /* renamed from: h */
    public final LinkedList f241641h = new LinkedList();

    /* renamed from: o */
    public final LinkedList f241645o = new LinkedList();

    /* renamed from: x */
    public final boolean[] f241654x = new boolean[20];

    static {
        new kf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public kf parseFrom(byte[] bArr) {
        return (kf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kf)) {
            return false;
        }
        kf kfVar = (kf) fVar;
        return oy0.f.a(this.f241637d, kfVar.f241637d) && oy0.f.a(Long.valueOf(this.f241638e), Long.valueOf(kfVar.f241638e)) && oy0.f.a(Integer.valueOf(this.f241639f), Integer.valueOf(kfVar.f241639f)) && oy0.f.a(Integer.valueOf(this.f241640g), Integer.valueOf(kfVar.f241640g)) && oy0.f.a(this.f241641h, kfVar.f241641h) && oy0.f.a(Integer.valueOf(this.f241642i), Integer.valueOf(kfVar.f241642i)) && oy0.f.a(Long.valueOf(this.f241643m), Long.valueOf(kfVar.f241643m)) && oy0.f.a(Integer.valueOf(this.f241644n), Integer.valueOf(kfVar.f241644n)) && oy0.f.a(this.f241645o, kfVar.f241645o) && oy0.f.a(Integer.valueOf(this.f241646p), Integer.valueOf(kfVar.f241646p)) && oy0.f.a(this.f241647q, kfVar.f241647q) && oy0.f.a(this.f241648r, kfVar.f241648r) && oy0.f.a(Integer.valueOf(this.f241649s), Integer.valueOf(kfVar.f241649s)) && oy0.f.a(Boolean.valueOf(this.f241650t), Boolean.valueOf(kfVar.f241650t)) && oy0.f.a(Integer.valueOf(this.f241651u), Integer.valueOf(kfVar.f241651u)) && oy0.f.a(Long.valueOf(this.f241652v), Long.valueOf(kfVar.f241652v)) && oy0.f.a(Integer.valueOf(this.f241653w), Integer.valueOf(kfVar.f241653w));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241645o;
        LinkedList linkedList2 = this.f241641h;
        int iE = 0;
        boolean[] zArr = this.f241654x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241637d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241638e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241639f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241640g);
            }
            aVar.g(6, 8, linkedList2);
            if (zArr[7]) {
                aVar.e(7, this.f241642i);
            }
            if (zArr[8]) {
                aVar.h(8, this.f241643m);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241644n);
            }
            aVar.g(11, 8, linkedList);
            if (zArr[12]) {
                aVar.e(12, this.f241646p);
            }
            com.tencent.mm.protobuf.g gVar = this.f241647q;
            if (gVar != null && zArr[13]) {
                aVar.b(13, gVar);
            }
            ff ffVar = this.f241648r;
            if (ffVar != null && zArr[14]) {
                aVar.i(14, ffVar.computeSize());
                this.f241648r.writeFields(aVar);
            }
            if (zArr[15]) {
                aVar.e(15, this.f241649s);
            }
            if (zArr[16]) {
                aVar.a(16, this.f241650t);
            }
            if (zArr[17]) {
                aVar.e(17, this.f241651u);
            }
            if (zArr[18]) {
                aVar.h(18, this.f241652v);
            }
            if (zArr[19]) {
                aVar.e(19, this.f241653w);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241637d;
            if (str2 != null && zArr[1]) {
                iE = gl5.a.j(1, str2) + 0;
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f241638e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241639f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241640g);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList2);
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f241642i);
            }
            if (zArr[8]) {
                iG += gl5.a.h(8, this.f241643m);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f241644n);
            }
            int iG2 = iG + gl5.a.g(11, 8, linkedList);
            if (zArr[12]) {
                iG2 += gl5.a.e(12, this.f241646p);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241647q;
            if (gVar2 != null && zArr[13]) {
                iG2 += gl5.a.b(13, gVar2);
            }
            ff ffVar2 = this.f241648r;
            if (ffVar2 != null && zArr[14]) {
                iG2 += gl5.a.i(14, ffVar2.computeSize());
            }
            if (zArr[15]) {
                iG2 += gl5.a.e(15, this.f241649s);
            }
            if (zArr[16]) {
                iG2 += gl5.a.a(16, this.f241650t);
            }
            if (zArr[17]) {
                iG2 += gl5.a.e(17, this.f241651u);
            }
            if (zArr[18]) {
                iG2 += gl5.a.h(18, this.f241652v);
            }
            return zArr[19] ? iG2 + gl5.a.e(19, this.f241653w) : iG2;
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
                this.f241637d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241638e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241639f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241640g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
            case 9:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    hf hfVar = new hf();
                    if (bArr != null && bArr.length > 0) {
                        hfVar.parseFrom(bArr);
                    }
                    linkedList2.add(hfVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f241642i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241643m = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 10:
                this.f241644n = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    lh lhVar = new lh();
                    if (bArr2 != null && bArr2.length > 0) {
                        lhVar.parseFrom(bArr2);
                    }
                    linkedList.add(lhVar);
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f241646p = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241647q = aVar3.d(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ff ffVar3 = new ff();
                    if (bArr3 != null && bArr3.length > 0) {
                        ffVar3.parseFrom(bArr3);
                    }
                    this.f241648r = ffVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                this.f241649s = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241650t = aVar3.c(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241651u = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f241652v = aVar3.i(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f241653w = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
        }
    }
}
