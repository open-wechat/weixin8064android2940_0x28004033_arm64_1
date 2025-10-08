package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pb3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407258d;

    /* renamed from: e, reason: collision with root package name */
    public String f407259e;

    /* renamed from: f, reason: collision with root package name */
    public String f407260f;

    /* renamed from: g, reason: collision with root package name */
    public String f407261g;

    /* renamed from: h, reason: collision with root package name */
    public String f407262h;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f407264m;

    /* renamed from: o, reason: collision with root package name */
    public ja0 f407266o;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f407269r;

    /* renamed from: s, reason: collision with root package name */
    public int f407270s;

    /* renamed from: t, reason: collision with root package name */
    public int f407271t;

    /* renamed from: u, reason: collision with root package name */
    public zv4 f407272u;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f407263i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f407265n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f407267p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f407268q = new LinkedList();

    static {
        new pb3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pb3)) {
            return false;
        }
        pb3 pb3Var = (pb3) fVar;
        return oy0.f.a(this.BaseResponse, pb3Var.BaseResponse) && oy0.f.a(this.f407258d, pb3Var.f407258d) && oy0.f.a(this.f407259e, pb3Var.f407259e) && oy0.f.a(this.f407260f, pb3Var.f407260f) && oy0.f.a(this.f407261g, pb3Var.f407261g) && oy0.f.a(this.f407262h, pb3Var.f407262h) && oy0.f.a(this.f407263i, pb3Var.f407263i) && oy0.f.a(this.f407264m, pb3Var.f407264m) && oy0.f.a(this.f407265n, pb3Var.f407265n) && oy0.f.a(this.f407266o, pb3Var.f407266o) && oy0.f.a(this.f407267p, pb3Var.f407267p) && oy0.f.a(this.f407268q, pb3Var.f407268q) && oy0.f.a(this.f407269r, pb3Var.f407269r) && oy0.f.a(Integer.valueOf(this.f407270s), Integer.valueOf(pb3Var.f407270s)) && oy0.f.a(Integer.valueOf(this.f407271t), Integer.valueOf(pb3Var.f407271t)) && oy0.f.a(this.f407272u, pb3Var.f407272u);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pb3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407268q;
        LinkedList linkedList2 = this.f407267p;
        LinkedList linkedList3 = this.f407265n;
        LinkedList linkedList4 = this.f407263i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f407258d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407259e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f407260f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f407261g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f407262h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.g(7, 8, linkedList4);
            nh5 nh5Var = this.f407264m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f407264m.writeFields(aVar);
            }
            aVar.g(9, 8, linkedList3);
            ja0 ja0Var = this.f407266o;
            if (ja0Var != null) {
                aVar.i(10, ja0Var.computeSize());
                this.f407266o.writeFields(aVar);
            }
            aVar.g(11, 8, linkedList2);
            aVar.g(12, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f407269r;
            if (gVar != null) {
                aVar.b(13, gVar);
            }
            aVar.e(14, this.f407270s);
            aVar.e(15, this.f407271t);
            zv4 zv4Var = this.f407272u;
            if (zv4Var != null) {
                aVar.i(16, zv4Var.computeSize());
                this.f407272u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str6 = this.f407258d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f407259e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f407260f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f407261g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f407262h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            int iG = i17 + gl5.a.g(7, 8, linkedList4);
            nh5 nh5Var2 = this.f407264m;
            if (nh5Var2 != null) {
                iG += gl5.a.i(8, nh5Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(9, 8, linkedList3);
            ja0 ja0Var2 = this.f407266o;
            if (ja0Var2 != null) {
                iG2 += gl5.a.i(10, ja0Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(11, 8, linkedList2) + gl5.a.g(12, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f407269r;
            if (gVar2 != null) {
                iG3 += gl5.a.b(13, gVar2);
            }
            int iE = iG3 + gl5.a.e(14, this.f407270s) + gl5.a.e(15, this.f407271t);
            zv4 zv4Var2 = this.f407272u;
            return zv4Var2 != null ? iE + gl5.a.i(16, zv4Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            linkedList4.clear();
            linkedList3.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                this.f407258d = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f407259e = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f407260f = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f407261g = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f407262h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    gg0 gg0Var = new gg0();
                    if (bArr2 != null && bArr2.length > 0) {
                        gg0Var.parseFrom(bArr2);
                    }
                    linkedList4.add(gg0Var);
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    this.f407264m = nh5Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    af0 af0Var = new af0();
                    if (bArr4 != null && bArr4.length > 0) {
                        af0Var.parseFrom(bArr4);
                    }
                    linkedList3.add(af0Var);
                }
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ja0 ja0Var3 = new ja0();
                    if (bArr5 != null && bArr5.length > 0) {
                        ja0Var3.parseFrom(bArr5);
                    }
                    this.f407266o = ja0Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    rf0 rf0Var = new rf0();
                    if (bArr6 != null && bArr6.length > 0) {
                        rf0Var.parseFrom(bArr6);
                    }
                    linkedList2.add(rf0Var);
                }
                return 0;
            case 12:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    fa0 fa0Var = new fa0();
                    if (bArr7 != null && bArr7.length > 0) {
                        fa0Var.parseFrom(bArr7);
                    }
                    linkedList.add(fa0Var);
                }
                return 0;
            case 13:
                this.f407269r = aVar3.d(iIntValue);
                return 0;
            case 14:
                this.f407270s = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f407271t = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    zv4 zv4Var3 = new zv4();
                    if (bArr8 != null && bArr8.length > 0) {
                        zv4Var3.parseFrom(bArr8);
                    }
                    this.f407272u = zv4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (pb3) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
