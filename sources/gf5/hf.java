package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240697d;

    /* renamed from: e, reason: collision with root package name */
    public long f240698e;

    /* renamed from: f, reason: collision with root package name */
    public int f240699f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f240700g;

    /* renamed from: h, reason: collision with root package name */
    public gf f240701h;

    /* renamed from: i, reason: collision with root package name */
    public long f240702i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f240703m;

    /* renamed from: n, reason: collision with root package name */
    public long f240704n;

    /* renamed from: o, reason: collision with root package name */
    public String f240705o;

    /* renamed from: p, reason: collision with root package name */
    public int f240706p;

    /* renamed from: q, reason: collision with root package name */
    public String f240707q;

    /* renamed from: r, reason: collision with root package name */
    public int f240708r;

    /* renamed from: s, reason: collision with root package name */
    public String f240709s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f240710t = new boolean[14];

    static {
        new hf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hf parseFrom(byte[] bArr) {
        return (hf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hf)) {
            return false;
        }
        hf hfVar = (hf) fVar;
        return oy0.f.a(this.f240697d, hfVar.f240697d) && oy0.f.a(Long.valueOf(this.f240698e), Long.valueOf(hfVar.f240698e)) && oy0.f.a(Integer.valueOf(this.f240699f), Integer.valueOf(hfVar.f240699f)) && oy0.f.a(Boolean.valueOf(this.f240700g), Boolean.valueOf(hfVar.f240700g)) && oy0.f.a(this.f240701h, hfVar.f240701h) && oy0.f.a(Long.valueOf(this.f240702i), Long.valueOf(hfVar.f240702i)) && oy0.f.a(Boolean.valueOf(this.f240703m), Boolean.valueOf(hfVar.f240703m)) && oy0.f.a(Long.valueOf(this.f240704n), Long.valueOf(hfVar.f240704n)) && oy0.f.a(this.f240705o, hfVar.f240705o) && oy0.f.a(Integer.valueOf(this.f240706p), Integer.valueOf(hfVar.f240706p)) && oy0.f.a(this.f240707q, hfVar.f240707q) && oy0.f.a(Integer.valueOf(this.f240708r), Integer.valueOf(hfVar.f240708r)) && oy0.f.a(this.f240709s, hfVar.f240709s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240710t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240697d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f240698e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240699f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f240700g);
            }
            gf gfVar = this.f240701h;
            if (gfVar != null && zArr[5]) {
                aVar.i(5, gfVar.computeSize());
                this.f240701h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.h(6, this.f240702i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f240703m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f240704n);
            }
            String str2 = this.f240705o;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240706p);
            }
            String str3 = this.f240707q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240708r);
            }
            String str4 = this.f240709s;
            if (str4 == null || !zArr[13]) {
                return 0;
            }
            aVar.j(13, str4);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240697d;
            int iJ = (str5 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str5);
            if (zArr[2]) {
                iJ += gl5.a.h(2, this.f240698e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240699f);
            }
            if (zArr[4]) {
                iJ += gl5.a.a(4, this.f240700g);
            }
            gf gfVar2 = this.f240701h;
            if (gfVar2 != null && zArr[5]) {
                iJ += gl5.a.i(5, gfVar2.computeSize());
            }
            if (zArr[6]) {
                iJ += gl5.a.h(6, this.f240702i);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f240703m);
            }
            if (zArr[8]) {
                iJ += gl5.a.h(8, this.f240704n);
            }
            String str6 = this.f240705o;
            if (str6 != null && zArr[9]) {
                iJ += gl5.a.j(9, str6);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f240706p);
            }
            String str7 = this.f240707q;
            if (str7 != null && zArr[11]) {
                iJ += gl5.a.j(11, str7);
            }
            if (zArr[12]) {
                iJ += gl5.a.e(12, this.f240708r);
            }
            String str8 = this.f240709s;
            return (str8 == null || !zArr[13]) ? iJ : iJ + gl5.a.j(13, str8);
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
                this.f240697d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240698e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240699f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240700g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    gf gfVar3 = new gf();
                    if (bArr != null && bArr.length > 0) {
                        gfVar3.parseFrom(bArr);
                    }
                    this.f240701h = gfVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f240702i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240703m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240704n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240705o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240706p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240707q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240708r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240709s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
