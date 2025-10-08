package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zs extends com.tencent.mm.protobuf.f {
    public final boolean[] A = new boolean[24];

    /* renamed from: d, reason: collision with root package name */
    public String f246757d;

    /* renamed from: e, reason: collision with root package name */
    public int f246758e;

    /* renamed from: f, reason: collision with root package name */
    public int f246759f;

    /* renamed from: g, reason: collision with root package name */
    public int f246760g;

    /* renamed from: h, reason: collision with root package name */
    public int f246761h;

    /* renamed from: i, reason: collision with root package name */
    public ys f246762i;

    /* renamed from: m, reason: collision with root package name */
    public String f246763m;

    /* renamed from: n, reason: collision with root package name */
    public ws f246764n;

    /* renamed from: o, reason: collision with root package name */
    public String f246765o;

    /* renamed from: p, reason: collision with root package name */
    public int f246766p;

    /* renamed from: q, reason: collision with root package name */
    public long f246767q;

    /* renamed from: r, reason: collision with root package name */
    public int f246768r;

    /* renamed from: s, reason: collision with root package name */
    public int f246769s;

    /* renamed from: t, reason: collision with root package name */
    public String f246770t;

    /* renamed from: u, reason: collision with root package name */
    public String f246771u;

    /* renamed from: v, reason: collision with root package name */
    public String f246772v;

    /* renamed from: w, reason: collision with root package name */
    public int f246773w;

    /* renamed from: x, reason: collision with root package name */
    public xs f246774x;

    /* renamed from: y, reason: collision with root package name */
    public vs f246775y;

    /* renamed from: z, reason: collision with root package name */
    public int f246776z;

    static {
        new zs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zs parseFrom(byte[] bArr) {
        return (zs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zs)) {
            return false;
        }
        zs zsVar = (zs) fVar;
        return oy0.f.a(this.f246757d, zsVar.f246757d) && oy0.f.a(Integer.valueOf(this.f246758e), Integer.valueOf(zsVar.f246758e)) && oy0.f.a(Integer.valueOf(this.f246759f), Integer.valueOf(zsVar.f246759f)) && oy0.f.a(Integer.valueOf(this.f246760g), Integer.valueOf(zsVar.f246760g)) && oy0.f.a(Integer.valueOf(this.f246761h), Integer.valueOf(zsVar.f246761h)) && oy0.f.a(this.f246762i, zsVar.f246762i) && oy0.f.a(this.f246763m, zsVar.f246763m) && oy0.f.a(this.f246764n, zsVar.f246764n) && oy0.f.a(this.f246765o, zsVar.f246765o) && oy0.f.a(Integer.valueOf(this.f246766p), Integer.valueOf(zsVar.f246766p)) && oy0.f.a(Long.valueOf(this.f246767q), Long.valueOf(zsVar.f246767q)) && oy0.f.a(Integer.valueOf(this.f246768r), Integer.valueOf(zsVar.f246768r)) && oy0.f.a(Integer.valueOf(this.f246769s), Integer.valueOf(zsVar.f246769s)) && oy0.f.a(this.f246770t, zsVar.f246770t) && oy0.f.a(this.f246771u, zsVar.f246771u) && oy0.f.a(this.f246772v, zsVar.f246772v) && oy0.f.a(Integer.valueOf(this.f246773w), Integer.valueOf(zsVar.f246773w)) && oy0.f.a(this.f246774x, zsVar.f246774x) && oy0.f.a(this.f246775y, zsVar.f246775y) && oy0.f.a(Integer.valueOf(this.f246776z), Integer.valueOf(zsVar.f246776z));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246757d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246758e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246759f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246760g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246761h);
            }
            ys ysVar = this.f246762i;
            if (ysVar != null && zArr[6]) {
                aVar.i(6, ysVar.computeSize());
                this.f246762i.writeFields(aVar);
            }
            String str2 = this.f246763m;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            ws wsVar = this.f246764n;
            if (wsVar != null && zArr[8]) {
                aVar.i(8, wsVar.computeSize());
                this.f246764n.writeFields(aVar);
            }
            String str3 = this.f246765o;
            if (str3 != null && zArr[9]) {
                aVar.j(9, str3);
            }
            if (zArr[10]) {
                aVar.e(10, this.f246766p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f246767q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f246768r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f246769s);
            }
            String str4 = this.f246770t;
            if (str4 != null && zArr[14]) {
                aVar.j(14, str4);
            }
            String str5 = this.f246771u;
            if (str5 != null && zArr[15]) {
                aVar.j(15, str5);
            }
            String str6 = this.f246772v;
            if (str6 != null && zArr[16]) {
                aVar.j(16, str6);
            }
            if (zArr[17]) {
                aVar.e(17, this.f246773w);
            }
            xs xsVar = this.f246774x;
            if (xsVar != null && zArr[18]) {
                aVar.i(18, xsVar.computeSize());
                this.f246774x.writeFields(aVar);
            }
            vs vsVar = this.f246775y;
            if (vsVar != null && zArr[19]) {
                aVar.i(19, vsVar.computeSize());
                this.f246775y.writeFields(aVar);
            }
            if (zArr[23]) {
                aVar.e(23, this.f246776z);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f246757d;
            if (str7 != null && zArr[1]) {
                i17 = gl5.a.j(1, str7) + 0;
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f246758e);
            }
            if (zArr[3]) {
                i17 += gl5.a.e(3, this.f246759f);
            }
            if (zArr[4]) {
                i17 += gl5.a.e(4, this.f246760g);
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f246761h);
            }
            ys ysVar2 = this.f246762i;
            if (ysVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, ysVar2.computeSize());
            }
            String str8 = this.f246763m;
            if (str8 != null && zArr[7]) {
                i17 += gl5.a.j(7, str8);
            }
            ws wsVar2 = this.f246764n;
            if (wsVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, wsVar2.computeSize());
            }
            String str9 = this.f246765o;
            if (str9 != null && zArr[9]) {
                i17 += gl5.a.j(9, str9);
            }
            if (zArr[10]) {
                i17 += gl5.a.e(10, this.f246766p);
            }
            if (zArr[11]) {
                i17 += gl5.a.h(11, this.f246767q);
            }
            if (zArr[12]) {
                i17 += gl5.a.e(12, this.f246768r);
            }
            if (zArr[13]) {
                i17 += gl5.a.e(13, this.f246769s);
            }
            String str10 = this.f246770t;
            if (str10 != null && zArr[14]) {
                i17 += gl5.a.j(14, str10);
            }
            String str11 = this.f246771u;
            if (str11 != null && zArr[15]) {
                i17 += gl5.a.j(15, str11);
            }
            String str12 = this.f246772v;
            if (str12 != null && zArr[16]) {
                i17 += gl5.a.j(16, str12);
            }
            if (zArr[17]) {
                i17 += gl5.a.e(17, this.f246773w);
            }
            xs xsVar2 = this.f246774x;
            if (xsVar2 != null && zArr[18]) {
                i17 += gl5.a.i(18, xsVar2.computeSize());
            }
            vs vsVar2 = this.f246775y;
            if (vsVar2 != null && zArr[19]) {
                i17 += gl5.a.i(19, vsVar2.computeSize());
            }
            return zArr[23] ? i17 + gl5.a.e(23, this.f246776z) : i17;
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
        if (iIntValue == 23) {
            this.f246776z = aVar3.g(iIntValue);
            zArr[23] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f246757d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246758e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246759f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246760g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246761h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ys ysVar3 = new ys();
                    if (bArr != null && bArr.length > 0) {
                        ysVar3.parseFrom(bArr);
                    }
                    this.f246762i = ysVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f246763m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ws wsVar3 = new ws();
                    if (bArr2 != null && bArr2.length > 0) {
                        wsVar3.parseFrom(bArr2);
                    }
                    this.f246764n = wsVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f246765o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246766p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f246767q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f246768r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f246769s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f246770t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f246771u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f246772v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f246773w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xs xsVar3 = new xs();
                    if (bArr3 != null && bArr3.length > 0) {
                        xsVar3.parseFrom(bArr3);
                    }
                    this.f246774x = xsVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    vs vsVar3 = new vs();
                    if (bArr4 != null && bArr4.length > 0) {
                        vsVar3.parseFrom(bArr4);
                    }
                    this.f246775y = vsVar3;
                }
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
