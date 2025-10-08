package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public wq4.jd f245547d;

    /* renamed from: e, reason: collision with root package name */
    public a8 f245548e;

    /* renamed from: f, reason: collision with root package name */
    public long f245549f;

    /* renamed from: g, reason: collision with root package name */
    public String f245550g;

    /* renamed from: h, reason: collision with root package name */
    public int f245551h;

    /* renamed from: i, reason: collision with root package name */
    public String f245552i;

    /* renamed from: m, reason: collision with root package name */
    public String f245553m;

    /* renamed from: o, reason: collision with root package name */
    public String f245555o;

    /* renamed from: q, reason: collision with root package name */
    public String f245557q;

    /* renamed from: s, reason: collision with root package name */
    public int f245559s;

    /* renamed from: t, reason: collision with root package name */
    public int f245560t;

    /* renamed from: u, reason: collision with root package name */
    public oj f245561u;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f245554n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f245556p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f245558r = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f245562v = new boolean[16];

    static {
        new vk();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vk)) {
            return false;
        }
        vk vkVar = (vk) fVar;
        return oy0.f.a(this.f245547d, vkVar.f245547d) && oy0.f.a(this.f245548e, vkVar.f245548e) && oy0.f.a(Long.valueOf(this.f245549f), Long.valueOf(vkVar.f245549f)) && oy0.f.a(this.f245550g, vkVar.f245550g) && oy0.f.a(Integer.valueOf(this.f245551h), Integer.valueOf(vkVar.f245551h)) && oy0.f.a(this.f245552i, vkVar.f245552i) && oy0.f.a(this.f245553m, vkVar.f245553m) && oy0.f.a(this.f245554n, vkVar.f245554n) && oy0.f.a(this.f245555o, vkVar.f245555o) && oy0.f.a(this.f245556p, vkVar.f245556p) && oy0.f.a(this.f245557q, vkVar.f245557q) && oy0.f.a(this.f245558r, vkVar.f245558r) && oy0.f.a(Integer.valueOf(this.f245559s), Integer.valueOf(vkVar.f245559s)) && oy0.f.a(Integer.valueOf(this.f245560t), Integer.valueOf(vkVar.f245560t)) && oy0.f.a(this.f245561u, vkVar.f245561u);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f245562v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.f245547d;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.f245547d.writeFields(aVar);
            }
            a8 a8Var = this.f245548e;
            if (a8Var != null && zArr[2]) {
                aVar.i(2, a8Var.computeSize());
                this.f245548e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245549f);
            }
            String str = this.f245550g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245551h);
            }
            String str2 = this.f245552i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f245553m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            aVar.g(8, 1, this.f245554n);
            String str4 = this.f245555o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            aVar.g(10, 8, this.f245556p);
            String str5 = this.f245557q;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            aVar.g(12, 1, this.f245558r);
            if (zArr[13]) {
                aVar.e(13, this.f245559s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f245560t);
            }
            oj ojVar = this.f245561u;
            if (ojVar != null && zArr[15]) {
                aVar.i(15, ojVar.computeSize());
                this.f245561u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.f245547d;
            if (jdVar2 != null && zArr[1]) {
                iJ = gl5.a.i(1, jdVar2.computeSize()) + 0;
            }
            a8 a8Var2 = this.f245548e;
            if (a8Var2 != null && zArr[2]) {
                iJ += gl5.a.i(2, a8Var2.computeSize());
            }
            if (zArr[3]) {
                iJ += gl5.a.h(3, this.f245549f);
            }
            String str6 = this.f245550g;
            if (str6 != null && zArr[4]) {
                iJ += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f245551h);
            }
            String str7 = this.f245552i;
            if (str7 != null && zArr[6]) {
                iJ += gl5.a.j(6, str7);
            }
            String str8 = this.f245553m;
            if (str8 != null && zArr[7]) {
                iJ += gl5.a.j(7, str8);
            }
            int iG = iJ + gl5.a.g(8, 1, this.f245554n);
            String str9 = this.f245555o;
            if (str9 != null && zArr[9]) {
                iG += gl5.a.j(9, str9);
            }
            int iG2 = iG + gl5.a.g(10, 8, this.f245556p);
            String str10 = this.f245557q;
            if (str10 != null && zArr[11]) {
                iG2 += gl5.a.j(11, str10);
            }
            int iG3 = iG2 + gl5.a.g(12, 1, this.f245558r);
            if (zArr[13]) {
                iG3 += gl5.a.e(13, this.f245559s);
            }
            if (zArr[14]) {
                iG3 += gl5.a.e(14, this.f245560t);
            }
            oj ojVar2 = this.f245561u;
            return (ojVar2 == null || !zArr[15]) ? iG3 : iG3 + gl5.a.i(15, ojVar2.computeSize());
        }
        if (i16 == 2) {
            this.f245554n.clear();
            this.f245556p.clear();
            this.f245558r.clear();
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
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.f245547d = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a8 a8Var3 = new a8();
                    if (bArr2 != null && bArr2.length > 0) {
                        a8Var3.parseFrom(bArr2);
                    }
                    this.f245548e = a8Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f245549f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245550g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245551h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245552i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245553m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245554n.add(aVar3.k(iIntValue));
                zArr[8] = true;
                return 0;
            case 9:
                this.f245555o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    yo yoVar = new yo();
                    if (bArr3 != null && bArr3.length > 0) {
                        yoVar.parseFrom(bArr3);
                    }
                    this.f245556p.add(yoVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f245557q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f245558r.add(aVar3.k(iIntValue));
                zArr[12] = true;
                return 0;
            case 13:
                this.f245559s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245560t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oj ojVar3 = new oj();
                    if (bArr4 != null && bArr4.length > 0) {
                        ojVar3.parseFrom(bArr4);
                    }
                    this.f245561u = ojVar3;
                }
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (vk) super.parseFrom(bArr);
    }
}
