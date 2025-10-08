package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ru4 extends yf5 {

    /* renamed from: d */
    public int f409292d;

    /* renamed from: e */
    public String f409293e;

    /* renamed from: f */
    public yt6 f409294f;

    /* renamed from: g */
    public tt6 f409295g;

    /* renamed from: h */
    public mt6 f409296h;

    /* renamed from: i */
    public wt6 f409297i;

    /* renamed from: m */
    public int f409298m;

    /* renamed from: n */
    public boolean f409299n;

    /* renamed from: o */
    public String f409300o;

    /* renamed from: p */
    public final LinkedList f409301p = new LinkedList();

    /* renamed from: q */
    public qt6 f409302q;

    /* renamed from: r */
    public ey4 f409303r;

    /* renamed from: s */
    public ut6 f409304s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ru4)) {
            return false;
        }
        ru4 ru4Var = (ru4) fVar;
        return oy0.f.a(this.BaseResponse, ru4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409292d), Integer.valueOf(ru4Var.f409292d)) && oy0.f.a(this.f409293e, ru4Var.f409293e) && oy0.f.a(this.f409294f, ru4Var.f409294f) && oy0.f.a(this.f409295g, ru4Var.f409295g) && oy0.f.a(this.f409296h, ru4Var.f409296h) && oy0.f.a(this.f409297i, ru4Var.f409297i) && oy0.f.a(Integer.valueOf(this.f409298m), Integer.valueOf(ru4Var.f409298m)) && oy0.f.a(Boolean.valueOf(this.f409299n), Boolean.valueOf(ru4Var.f409299n)) && oy0.f.a(this.f409300o, ru4Var.f409300o) && oy0.f.a(this.f409301p, ru4Var.f409301p) && oy0.f.a(this.f409302q, ru4Var.f409302q) && oy0.f.a(this.f409303r, ru4Var.f409303r) && oy0.f.a(this.f409304s, ru4Var.f409304s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409301p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409292d);
            String str = this.f409293e;
            if (str != null) {
                aVar.j(3, str);
            }
            yt6 yt6Var = this.f409294f;
            if (yt6Var != null) {
                aVar.i(4, yt6Var.computeSize());
                this.f409294f.writeFields(aVar);
            }
            tt6 tt6Var = this.f409295g;
            if (tt6Var != null) {
                aVar.i(5, tt6Var.computeSize());
                this.f409295g.writeFields(aVar);
            }
            mt6 mt6Var = this.f409296h;
            if (mt6Var != null) {
                aVar.i(6, mt6Var.computeSize());
                this.f409296h.writeFields(aVar);
            }
            wt6 wt6Var = this.f409297i;
            if (wt6Var != null) {
                aVar.i(7, wt6Var.computeSize());
                this.f409297i.writeFields(aVar);
            }
            aVar.e(8, this.f409298m);
            aVar.a(9, this.f409299n);
            String str2 = this.f409300o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            aVar.g(11, 1, linkedList);
            qt6 qt6Var = this.f409302q;
            if (qt6Var != null) {
                aVar.i(12, qt6Var.computeSize());
                this.f409302q.writeFields(aVar);
            }
            ey4 ey4Var = this.f409303r;
            if (ey4Var != null) {
                aVar.i(13, ey4Var.computeSize());
                this.f409303r.writeFields(aVar);
            }
            ut6 ut6Var = this.f409304s;
            if (ut6Var != null) {
                aVar.i(14, ut6Var.computeSize());
                this.f409304s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f409292d);
            String str3 = this.f409293e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            yt6 yt6Var2 = this.f409294f;
            if (yt6Var2 != null) {
                i17 += gl5.a.i(4, yt6Var2.computeSize());
            }
            tt6 tt6Var2 = this.f409295g;
            if (tt6Var2 != null) {
                i17 += gl5.a.i(5, tt6Var2.computeSize());
            }
            mt6 mt6Var2 = this.f409296h;
            if (mt6Var2 != null) {
                i17 += gl5.a.i(6, mt6Var2.computeSize());
            }
            wt6 wt6Var2 = this.f409297i;
            if (wt6Var2 != null) {
                i17 += gl5.a.i(7, wt6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(8, this.f409298m) + gl5.a.a(9, this.f409299n);
            String str4 = this.f409300o;
            if (str4 != null) {
                iE += gl5.a.j(10, str4);
            }
            int iG = iE + gl5.a.g(11, 1, linkedList);
            qt6 qt6Var2 = this.f409302q;
            if (qt6Var2 != null) {
                iG += gl5.a.i(12, qt6Var2.computeSize());
            }
            ey4 ey4Var2 = this.f409303r;
            if (ey4Var2 != null) {
                iG += gl5.a.i(13, ey4Var2.computeSize());
            }
            ut6 ut6Var2 = this.f409304s;
            return ut6Var2 != null ? iG + gl5.a.i(14, ut6Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ru4 ru4Var = (ru4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ru4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ru4Var.f409292d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ru4Var.f409293e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yt6 yt6Var3 = new yt6();
                    if (bArr3 != null && bArr3.length > 0) {
                        yt6Var3.parseFrom(bArr3);
                    }
                    ru4Var.f409294f = yt6Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    tt6 tt6Var3 = new tt6();
                    if (bArr4 != null && bArr4.length > 0) {
                        tt6Var3.parseFrom(bArr4);
                    }
                    ru4Var.f409295g = tt6Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    mt6 mt6Var3 = new mt6();
                    if (bArr5 != null && bArr5.length > 0) {
                        mt6Var3.parseFrom(bArr5);
                    }
                    ru4Var.f409296h = mt6Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    wt6 wt6Var3 = new wt6();
                    if (bArr6 != null && bArr6.length > 0) {
                        wt6Var3.parseFrom(bArr6);
                    }
                    ru4Var.f409297i = wt6Var3;
                }
                return 0;
            case 8:
                ru4Var.f409298m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ru4Var.f409299n = aVar3.c(iIntValue);
                return 0;
            case 10:
                ru4Var.f409300o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ru4Var.f409301p.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    qt6 qt6Var3 = new qt6();
                    if (bArr7 != null && bArr7.length > 0) {
                        qt6Var3.parseFrom(bArr7);
                    }
                    ru4Var.f409302q = qt6Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    ey4 ey4Var3 = new ey4();
                    if (bArr8 != null && bArr8.length > 0) {
                        ey4Var3.parseFrom(bArr8);
                    }
                    ru4Var.f409303r = ey4Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    ut6 ut6Var3 = new ut6();
                    if (bArr9 != null && bArr9.length > 0) {
                        ut6Var3.parseFrom(bArr9);
                    }
                    ru4Var.f409304s = ut6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
