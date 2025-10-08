package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vo extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f245575d;

    /* renamed from: e */
    public String f245576e;

    /* renamed from: f */
    public String f245577f;

    /* renamed from: g */
    public int f245578g;

    /* renamed from: h */
    public int f245579h;

    /* renamed from: i */
    public String f245580i;

    /* renamed from: m */
    public String f245581m;

    /* renamed from: n */
    public String f245582n;

    /* renamed from: o */
    public int f245583o;

    /* renamed from: p */
    public cb f245584p;

    /* renamed from: q */
    public rp f245585q;

    /* renamed from: r */
    public bb f245586r;

    /* renamed from: s */
    public int f245587s;

    /* renamed from: t */
    public final boolean[] f245588t = new boolean[14];

    static {
        new vo();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public vo parseFrom(byte[] bArr) {
        return (vo) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vo)) {
            return false;
        }
        vo voVar = (vo) fVar;
        return oy0.f.a(this.f245575d, voVar.f245575d) && oy0.f.a(this.f245576e, voVar.f245576e) && oy0.f.a(this.f245577f, voVar.f245577f) && oy0.f.a(Integer.valueOf(this.f245578g), Integer.valueOf(voVar.f245578g)) && oy0.f.a(Integer.valueOf(this.f245579h), Integer.valueOf(voVar.f245579h)) && oy0.f.a(this.f245580i, voVar.f245580i) && oy0.f.a(this.f245581m, voVar.f245581m) && oy0.f.a(this.f245582n, voVar.f245582n) && oy0.f.a(Integer.valueOf(this.f245583o), Integer.valueOf(voVar.f245583o)) && oy0.f.a(this.f245584p, voVar.f245584p) && oy0.f.a(this.f245585q, voVar.f245585q) && oy0.f.a(this.f245586r, voVar.f245586r) && oy0.f.a(Integer.valueOf(this.f245587s), Integer.valueOf(voVar.f245587s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245588t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245575d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245576e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f245577f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245578g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245579h);
            }
            String str4 = this.f245580i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f245581m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f245582n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[9]) {
                aVar.e(9, this.f245583o);
            }
            cb cbVar = this.f245584p;
            if (cbVar != null && zArr[10]) {
                aVar.i(10, cbVar.computeSize());
                this.f245584p.writeFields(aVar);
            }
            rp rpVar = this.f245585q;
            if (rpVar != null && zArr[11]) {
                aVar.i(11, rpVar.computeSize());
                this.f245585q.writeFields(aVar);
            }
            bb bbVar = this.f245586r;
            if (bbVar != null && zArr[12]) {
                aVar.i(12, bbVar.computeSize());
                this.f245586r.writeFields(aVar);
            }
            if (!zArr[13]) {
                return 0;
            }
            aVar.e(13, this.f245587s);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f245575d;
            int iJ = (str7 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str7);
            String str8 = this.f245576e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f245577f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f245578g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f245579h);
            }
            String str10 = this.f245580i;
            if (str10 != null && zArr[6]) {
                iJ += gl5.a.j(6, str10);
            }
            String str11 = this.f245581m;
            if (str11 != null && zArr[7]) {
                iJ += gl5.a.j(7, str11);
            }
            String str12 = this.f245582n;
            if (str12 != null && zArr[8]) {
                iJ += gl5.a.j(8, str12);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f245583o);
            }
            cb cbVar2 = this.f245584p;
            if (cbVar2 != null && zArr[10]) {
                iJ += gl5.a.i(10, cbVar2.computeSize());
            }
            rp rpVar2 = this.f245585q;
            if (rpVar2 != null && zArr[11]) {
                iJ += gl5.a.i(11, rpVar2.computeSize());
            }
            bb bbVar2 = this.f245586r;
            if (bbVar2 != null && zArr[12]) {
                iJ += gl5.a.i(12, bbVar2.computeSize());
            }
            return zArr[13] ? iJ + gl5.a.e(13, this.f245587s) : iJ;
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
                this.f245575d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245576e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245577f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245578g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245579h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245580i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245581m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245582n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245583o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    cb cbVar3 = new cb();
                    if (bArr != null && bArr.length > 0) {
                        cbVar3.parseFrom(bArr);
                    }
                    this.f245584p = cbVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    rp rpVar3 = new rp();
                    if (bArr2 != null && bArr2.length > 0) {
                        rpVar3.parseFrom(bArr2);
                    }
                    this.f245585q = rpVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    bb bbVar3 = new bb();
                    if (bArr3 != null && bArr3.length > 0) {
                        bbVar3.parseFrom(bArr3);
                    }
                    this.f245586r = bbVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f245587s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
