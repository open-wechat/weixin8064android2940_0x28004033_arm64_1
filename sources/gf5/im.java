package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class im extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241052d;

    /* renamed from: e, reason: collision with root package name */
    public String f241053e;

    /* renamed from: f, reason: collision with root package name */
    public String f241054f;

    /* renamed from: g, reason: collision with root package name */
    public int f241055g;

    /* renamed from: h, reason: collision with root package name */
    public fa f241056h;

    /* renamed from: i, reason: collision with root package name */
    public long f241057i;

    /* renamed from: m, reason: collision with root package name */
    public String f241058m;

    /* renamed from: n, reason: collision with root package name */
    public int f241059n;

    /* renamed from: o, reason: collision with root package name */
    public String f241060o;

    /* renamed from: p, reason: collision with root package name */
    public int f241061p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f241062q = new boolean[12];

    static {
        new im();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public im parseFrom(byte[] bArr) {
        return (im) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof im)) {
            return false;
        }
        im imVar = (im) fVar;
        return oy0.f.a(Long.valueOf(this.f241052d), Long.valueOf(imVar.f241052d)) && oy0.f.a(this.f241053e, imVar.f241053e) && oy0.f.a(this.f241054f, imVar.f241054f) && oy0.f.a(Integer.valueOf(this.f241055g), Integer.valueOf(imVar.f241055g)) && oy0.f.a(this.f241056h, imVar.f241056h) && oy0.f.a(Long.valueOf(this.f241057i), Long.valueOf(imVar.f241057i)) && oy0.f.a(this.f241058m, imVar.f241058m) && oy0.f.a(Integer.valueOf(this.f241059n), Integer.valueOf(imVar.f241059n)) && oy0.f.a(this.f241060o, imVar.f241060o) && oy0.f.a(Integer.valueOf(this.f241061p), Integer.valueOf(imVar.f241061p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new im();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241062q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241052d);
            }
            String str = this.f241053e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241054f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241055g);
            }
            fa faVar = this.f241056h;
            if (faVar != null && zArr[5]) {
                aVar.i(5, faVar.computeSize());
                this.f241056h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.h(6, this.f241057i);
            }
            String str3 = this.f241058m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.e(8, this.f241059n);
            }
            String str4 = this.f241060o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241061p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241052d) : 0;
            String str5 = this.f241053e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            String str6 = this.f241054f;
            if (str6 != null && zArr[3]) {
                iH += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f241055g);
            }
            fa faVar2 = this.f241056h;
            if (faVar2 != null && zArr[5]) {
                iH += gl5.a.i(5, faVar2.computeSize());
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f241057i);
            }
            String str7 = this.f241058m;
            if (str7 != null && zArr[7]) {
                iH += gl5.a.j(7, str7);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f241059n);
            }
            String str8 = this.f241060o;
            if (str8 != null && zArr[9]) {
                iH += gl5.a.j(9, str8);
            }
            return zArr[11] ? iH + gl5.a.e(11, this.f241061p) : iH;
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
                this.f241052d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241053e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241054f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241055g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fa faVar3 = new fa();
                    if (bArr != null && bArr.length > 0) {
                        faVar3.parseFrom(bArr);
                    }
                    this.f241056h = faVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f241057i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241058m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241059n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241060o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
            default:
                return -1;
            case 11:
                this.f241061p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
        }
    }
}
