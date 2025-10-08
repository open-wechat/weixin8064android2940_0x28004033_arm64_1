package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lv3 extends yf5 {

    /* renamed from: d */
    public fv3 f404429d;

    /* renamed from: e */
    public hy f404430e;

    /* renamed from: f */
    public i07 f404431f;

    /* renamed from: g */
    public a35 f404432g;

    /* renamed from: h */
    public t1 f404433h;

    /* renamed from: i */
    public iq4 f404434i;

    /* renamed from: m */
    public String f404435m;

    /* renamed from: n */
    public String f404436n;

    /* renamed from: o */
    public String f404437o;

    /* renamed from: p */
    public m27 f404438p;

    /* renamed from: q */
    public int f404439q;

    /* renamed from: r */
    public String f404440r;

    /* renamed from: s */
    public boolean f404441s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lv3)) {
            return false;
        }
        lv3 lv3Var = (lv3) fVar;
        return oy0.f.a(this.BaseResponse, lv3Var.BaseResponse) && oy0.f.a(this.f404429d, lv3Var.f404429d) && oy0.f.a(this.f404430e, lv3Var.f404430e) && oy0.f.a(this.f404431f, lv3Var.f404431f) && oy0.f.a(this.f404432g, lv3Var.f404432g) && oy0.f.a(this.f404433h, lv3Var.f404433h) && oy0.f.a(this.f404434i, lv3Var.f404434i) && oy0.f.a(this.f404435m, lv3Var.f404435m) && oy0.f.a(this.f404436n, lv3Var.f404436n) && oy0.f.a(this.f404437o, lv3Var.f404437o) && oy0.f.a(this.f404438p, lv3Var.f404438p) && oy0.f.a(Integer.valueOf(this.f404439q), Integer.valueOf(lv3Var.f404439q)) && oy0.f.a(this.f404440r, lv3Var.f404440r) && oy0.f.a(Boolean.valueOf(this.f404441s), Boolean.valueOf(lv3Var.f404441s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fv3 fv3Var = this.f404429d;
            if (fv3Var != null) {
                aVar.i(2, fv3Var.computeSize());
                this.f404429d.writeFields(aVar);
            }
            hy hyVar = this.f404430e;
            if (hyVar != null) {
                aVar.i(3, hyVar.computeSize());
                this.f404430e.writeFields(aVar);
            }
            i07 i07Var = this.f404431f;
            if (i07Var != null) {
                aVar.i(4, i07Var.computeSize());
                this.f404431f.writeFields(aVar);
            }
            a35 a35Var = this.f404432g;
            if (a35Var != null) {
                aVar.i(5, a35Var.computeSize());
                this.f404432g.writeFields(aVar);
            }
            t1 t1Var = this.f404433h;
            if (t1Var != null) {
                aVar.i(6, t1Var.computeSize());
                this.f404433h.writeFields(aVar);
            }
            iq4 iq4Var = this.f404434i;
            if (iq4Var != null) {
                aVar.i(7, iq4Var.computeSize());
                this.f404434i.writeFields(aVar);
            }
            String str = this.f404435m;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f404436n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f404437o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            m27 m27Var = this.f404438p;
            if (m27Var != null) {
                aVar.i(11, m27Var.computeSize());
                this.f404438p.writeFields(aVar);
            }
            aVar.e(12, this.f404439q);
            String str4 = this.f404440r;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            aVar.a(14, this.f404441s);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            fv3 fv3Var2 = this.f404429d;
            if (fv3Var2 != null) {
                i17 += gl5.a.i(2, fv3Var2.computeSize());
            }
            hy hyVar2 = this.f404430e;
            if (hyVar2 != null) {
                i17 += gl5.a.i(3, hyVar2.computeSize());
            }
            i07 i07Var2 = this.f404431f;
            if (i07Var2 != null) {
                i17 += gl5.a.i(4, i07Var2.computeSize());
            }
            a35 a35Var2 = this.f404432g;
            if (a35Var2 != null) {
                i17 += gl5.a.i(5, a35Var2.computeSize());
            }
            t1 t1Var2 = this.f404433h;
            if (t1Var2 != null) {
                i17 += gl5.a.i(6, t1Var2.computeSize());
            }
            iq4 iq4Var2 = this.f404434i;
            if (iq4Var2 != null) {
                i17 += gl5.a.i(7, iq4Var2.computeSize());
            }
            String str5 = this.f404435m;
            if (str5 != null) {
                i17 += gl5.a.j(8, str5);
            }
            String str6 = this.f404436n;
            if (str6 != null) {
                i17 += gl5.a.j(9, str6);
            }
            String str7 = this.f404437o;
            if (str7 != null) {
                i17 += gl5.a.j(10, str7);
            }
            m27 m27Var2 = this.f404438p;
            if (m27Var2 != null) {
                i17 += gl5.a.i(11, m27Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(12, this.f404439q);
            String str8 = this.f404440r;
            if (str8 != null) {
                iE += gl5.a.j(13, str8);
            }
            return iE + gl5.a.a(14, this.f404441s);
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
        lv3 lv3Var = (lv3) objArr[1];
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
                    lv3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fv3 fv3Var3 = new fv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        fv3Var3.parseFrom(bArr2);
                    }
                    lv3Var.f404429d = fv3Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    hy hyVar3 = new hy();
                    if (bArr3 != null && bArr3.length > 0) {
                        hyVar3.parseFrom(bArr3);
                    }
                    lv3Var.f404430e = hyVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    i07 i07Var3 = new i07();
                    if (bArr4 != null && bArr4.length > 0) {
                        i07Var3.parseFrom(bArr4);
                    }
                    lv3Var.f404431f = i07Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    a35 a35Var3 = new a35();
                    if (bArr5 != null && bArr5.length > 0) {
                        a35Var3.parseFrom(bArr5);
                    }
                    lv3Var.f404432g = a35Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    t1 t1Var3 = new t1();
                    if (bArr6 != null && bArr6.length > 0) {
                        t1Var3.parseFrom(bArr6);
                    }
                    lv3Var.f404433h = t1Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    iq4 iq4Var3 = new iq4();
                    if (bArr7 != null && bArr7.length > 0) {
                        iq4Var3.parseFrom(bArr7);
                    }
                    lv3Var.f404434i = iq4Var3;
                }
                return 0;
            case 8:
                lv3Var.f404435m = aVar3.k(iIntValue);
                return 0;
            case 9:
                lv3Var.f404436n = aVar3.k(iIntValue);
                return 0;
            case 10:
                lv3Var.f404437o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    m27 m27Var3 = new m27();
                    if (bArr8 != null && bArr8.length > 0) {
                        m27Var3.parseFrom(bArr8);
                    }
                    lv3Var.f404438p = m27Var3;
                }
                return 0;
            case 12:
                lv3Var.f404439q = aVar3.g(iIntValue);
                return 0;
            case 13:
                lv3Var.f404440r = aVar3.k(iIntValue);
                return 0;
            case 14:
                lv3Var.f404441s = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
