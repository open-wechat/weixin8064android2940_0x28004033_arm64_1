package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fl extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f240054d;

    /* renamed from: e */
    public String f240055e;

    /* renamed from: g */
    public al f240057g;

    /* renamed from: h */
    public int f240058h;

    /* renamed from: i */
    public int f240059i;

    /* renamed from: m */
    public hl f240060m;

    /* renamed from: n */
    public String f240061n;

    /* renamed from: o */
    public int f240062o;

    /* renamed from: p */
    public int f240063p;

    /* renamed from: q */
    public int f240064q;

    /* renamed from: r */
    public int f240065r;

    /* renamed from: s */
    public String f240066s;

    /* renamed from: t */
    public long f240067t;

    /* renamed from: u */
    public int f240068u;

    /* renamed from: v */
    public int f240069v;

    /* renamed from: w */
    public int f240070w;

    /* renamed from: x */
    public String f240071x;

    /* renamed from: y */
    public l50 f240072y;

    /* renamed from: f */
    public final LinkedList f240056f = new LinkedList();

    /* renamed from: z */
    public final boolean[] f240073z = new boolean[20];

    static {
        new fl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public fl parseFrom(byte[] bArr) {
        return (fl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fl)) {
            return false;
        }
        fl flVar = (fl) fVar;
        return oy0.f.a(Long.valueOf(this.f240054d), Long.valueOf(flVar.f240054d)) && oy0.f.a(this.f240055e, flVar.f240055e) && oy0.f.a(this.f240056f, flVar.f240056f) && oy0.f.a(this.f240057g, flVar.f240057g) && oy0.f.a(Integer.valueOf(this.f240058h), Integer.valueOf(flVar.f240058h)) && oy0.f.a(Integer.valueOf(this.f240059i), Integer.valueOf(flVar.f240059i)) && oy0.f.a(this.f240060m, flVar.f240060m) && oy0.f.a(this.f240061n, flVar.f240061n) && oy0.f.a(Integer.valueOf(this.f240062o), Integer.valueOf(flVar.f240062o)) && oy0.f.a(Integer.valueOf(this.f240063p), Integer.valueOf(flVar.f240063p)) && oy0.f.a(Integer.valueOf(this.f240064q), Integer.valueOf(flVar.f240064q)) && oy0.f.a(Integer.valueOf(this.f240065r), Integer.valueOf(flVar.f240065r)) && oy0.f.a(this.f240066s, flVar.f240066s) && oy0.f.a(Long.valueOf(this.f240067t), Long.valueOf(flVar.f240067t)) && oy0.f.a(Integer.valueOf(this.f240068u), Integer.valueOf(flVar.f240068u)) && oy0.f.a(Integer.valueOf(this.f240069v), Integer.valueOf(flVar.f240069v)) && oy0.f.a(Integer.valueOf(this.f240070w), Integer.valueOf(flVar.f240070w)) && oy0.f.a(this.f240071x, flVar.f240071x) && oy0.f.a(this.f240072y, flVar.f240072y);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240056f;
        boolean[] zArr = this.f240073z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240054d);
            }
            String str = this.f240055e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            al alVar = this.f240057g;
            if (alVar != null && zArr[4]) {
                aVar.i(4, alVar.computeSize());
                this.f240057g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240058h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240059i);
            }
            hl hlVar = this.f240060m;
            if (hlVar != null && zArr[7]) {
                aVar.i(7, hlVar.computeSize());
                this.f240060m.writeFields(aVar);
            }
            String str2 = this.f240061n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            if (zArr[9]) {
                aVar.e(9, this.f240062o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240063p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f240064q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240065r);
            }
            String str3 = this.f240066s;
            if (str3 != null && zArr[13]) {
                aVar.j(13, str3);
            }
            if (zArr[14]) {
                aVar.h(14, this.f240067t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f240068u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f240069v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f240070w);
            }
            String str4 = this.f240071x;
            if (str4 != null && zArr[18]) {
                aVar.j(18, str4);
            }
            l50 l50Var = this.f240072y;
            if (l50Var != null && zArr[19]) {
                aVar.i(19, l50Var.computeSize());
                this.f240072y.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f240054d) + 0 : 0;
            String str5 = this.f240055e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            int iG = iH + gl5.a.g(3, 8, linkedList);
            al alVar2 = this.f240057g;
            if (alVar2 != null && zArr[4]) {
                iG += gl5.a.i(4, alVar2.computeSize());
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f240058h);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f240059i);
            }
            hl hlVar2 = this.f240060m;
            if (hlVar2 != null && zArr[7]) {
                iG += gl5.a.i(7, hlVar2.computeSize());
            }
            String str6 = this.f240061n;
            if (str6 != null && zArr[8]) {
                iG += gl5.a.j(8, str6);
            }
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f240062o);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f240063p);
            }
            if (zArr[11]) {
                iG += gl5.a.e(11, this.f240064q);
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f240065r);
            }
            String str7 = this.f240066s;
            if (str7 != null && zArr[13]) {
                iG += gl5.a.j(13, str7);
            }
            if (zArr[14]) {
                iG += gl5.a.h(14, this.f240067t);
            }
            if (zArr[15]) {
                iG += gl5.a.e(15, this.f240068u);
            }
            if (zArr[16]) {
                iG += gl5.a.e(16, this.f240069v);
            }
            if (zArr[17]) {
                iG += gl5.a.e(17, this.f240070w);
            }
            String str8 = this.f240071x;
            if (str8 != null && zArr[18]) {
                iG += gl5.a.j(18, str8);
            }
            l50 l50Var2 = this.f240072y;
            return (l50Var2 == null || !zArr[19]) ? iG : iG + gl5.a.i(19, l50Var2.computeSize());
        }
        if (i16 == 2) {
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
                this.f240054d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240055e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bp bpVar = new bp();
                    if (bArr != null && bArr.length > 0) {
                        bpVar.parseFrom(bArr);
                    }
                    linkedList.add(bpVar);
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    al alVar3 = new al();
                    if (bArr2 != null && bArr2.length > 0) {
                        alVar3.parseFrom(bArr2);
                    }
                    this.f240057g = alVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f240058h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240059i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    hl hlVar3 = new hl();
                    if (bArr3 != null && bArr3.length > 0) {
                        hlVar3.parseFrom(bArr3);
                    }
                    this.f240060m = hlVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f240061n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240062o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240063p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240064q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240065r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240066s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240067t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240068u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f240069v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f240070w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f240071x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    l50 l50Var3 = new l50();
                    if (bArr4 != null && bArr4.length > 0) {
                        l50Var3.parseFrom(bArr4);
                    }
                    this.f240072y = l50Var3;
                }
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
