package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gc6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399799d;

    /* renamed from: e, reason: collision with root package name */
    public String f399800e;

    /* renamed from: f, reason: collision with root package name */
    public int f399801f;

    /* renamed from: g, reason: collision with root package name */
    public mc5 f399802g;

    /* renamed from: h, reason: collision with root package name */
    public int f399803h;

    /* renamed from: i, reason: collision with root package name */
    public mc5 f399804i;

    /* renamed from: m, reason: collision with root package name */
    public h00 f399805m;

    /* renamed from: n, reason: collision with root package name */
    public lc5 f399806n;

    /* renamed from: o, reason: collision with root package name */
    public String f399807o;

    /* renamed from: p, reason: collision with root package name */
    public String f399808p;

    /* renamed from: q, reason: collision with root package name */
    public String f399809q;

    /* renamed from: r, reason: collision with root package name */
    public String f399810r;

    /* renamed from: s, reason: collision with root package name */
    public String f399811s;

    /* renamed from: t, reason: collision with root package name */
    public String f399812t;

    /* renamed from: u, reason: collision with root package name */
    public String f399813u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc6)) {
            return false;
        }
        gc6 gc6Var = (gc6) fVar;
        return oy0.f.a(this.BaseResponse, gc6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399799d), Integer.valueOf(gc6Var.f399799d)) && oy0.f.a(this.f399800e, gc6Var.f399800e) && oy0.f.a(Integer.valueOf(this.f399801f), Integer.valueOf(gc6Var.f399801f)) && oy0.f.a(this.f399802g, gc6Var.f399802g) && oy0.f.a(Integer.valueOf(this.f399803h), Integer.valueOf(gc6Var.f399803h)) && oy0.f.a(this.f399804i, gc6Var.f399804i) && oy0.f.a(this.f399805m, gc6Var.f399805m) && oy0.f.a(this.f399806n, gc6Var.f399806n) && oy0.f.a(this.f399807o, gc6Var.f399807o) && oy0.f.a(this.f399808p, gc6Var.f399808p) && oy0.f.a(this.f399809q, gc6Var.f399809q) && oy0.f.a(this.f399810r, gc6Var.f399810r) && oy0.f.a(this.f399811s, gc6Var.f399811s) && oy0.f.a(this.f399812t, gc6Var.f399812t) && oy0.f.a(this.f399813u, gc6Var.f399813u);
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
            aVar.e(2, this.f399799d);
            String str = this.f399800e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f399801f);
            mc5 mc5Var = this.f399802g;
            if (mc5Var != null) {
                aVar.i(5, mc5Var.computeSize());
                this.f399802g.writeFields(aVar);
            }
            aVar.e(6, this.f399803h);
            mc5 mc5Var2 = this.f399804i;
            if (mc5Var2 != null) {
                aVar.i(7, mc5Var2.computeSize());
                this.f399804i.writeFields(aVar);
            }
            h00 h00Var = this.f399805m;
            if (h00Var != null) {
                aVar.i(8, h00Var.computeSize());
                this.f399805m.writeFields(aVar);
            }
            lc5 lc5Var = this.f399806n;
            if (lc5Var != null) {
                aVar.i(9, lc5Var.computeSize());
                this.f399806n.writeFields(aVar);
            }
            String str2 = this.f399807o;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            String str3 = this.f399808p;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f399809q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f399810r;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f399811s;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f399812t;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f399813u;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f399799d);
            String str9 = this.f399800e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iE = i17 + gl5.a.e(4, this.f399801f);
            mc5 mc5Var3 = this.f399802g;
            if (mc5Var3 != null) {
                iE += gl5.a.i(5, mc5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f399803h);
            mc5 mc5Var4 = this.f399804i;
            if (mc5Var4 != null) {
                iE2 += gl5.a.i(7, mc5Var4.computeSize());
            }
            h00 h00Var2 = this.f399805m;
            if (h00Var2 != null) {
                iE2 += gl5.a.i(8, h00Var2.computeSize());
            }
            lc5 lc5Var2 = this.f399806n;
            if (lc5Var2 != null) {
                iE2 += gl5.a.i(9, lc5Var2.computeSize());
            }
            String str10 = this.f399807o;
            if (str10 != null) {
                iE2 += gl5.a.j(10, str10);
            }
            String str11 = this.f399808p;
            if (str11 != null) {
                iE2 += gl5.a.j(11, str11);
            }
            String str12 = this.f399809q;
            if (str12 != null) {
                iE2 += gl5.a.j(12, str12);
            }
            String str13 = this.f399810r;
            if (str13 != null) {
                iE2 += gl5.a.j(13, str13);
            }
            String str14 = this.f399811s;
            if (str14 != null) {
                iE2 += gl5.a.j(14, str14);
            }
            String str15 = this.f399812t;
            if (str15 != null) {
                iE2 += gl5.a.j(15, str15);
            }
            String str16 = this.f399813u;
            return str16 != null ? iE2 + gl5.a.j(16, str16) : iE2;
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
        gc6 gc6Var = (gc6) objArr[1];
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
                    gc6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gc6Var.f399799d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gc6Var.f399800e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gc6Var.f399801f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    mc5 mc5Var5 = new mc5();
                    if (bArr2 != null && bArr2.length > 0) {
                        mc5Var5.parseFrom(bArr2);
                    }
                    gc6Var.f399802g = mc5Var5;
                }
                return 0;
            case 6:
                gc6Var.f399803h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    mc5 mc5Var6 = new mc5();
                    if (bArr3 != null && bArr3.length > 0) {
                        mc5Var6.parseFrom(bArr3);
                    }
                    gc6Var.f399804i = mc5Var6;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    h00 h00Var3 = new h00();
                    if (bArr4 != null && bArr4.length > 0) {
                        h00Var3.parseFrom(bArr4);
                    }
                    gc6Var.f399805m = h00Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    lc5 lc5Var3 = new lc5();
                    if (bArr5 != null && bArr5.length > 0) {
                        lc5Var3.parseFrom(bArr5);
                    }
                    gc6Var.f399806n = lc5Var3;
                }
                return 0;
            case 10:
                gc6Var.f399807o = aVar3.k(iIntValue);
                return 0;
            case 11:
                gc6Var.f399808p = aVar3.k(iIntValue);
                return 0;
            case 12:
                gc6Var.f399809q = aVar3.k(iIntValue);
                return 0;
            case 13:
                gc6Var.f399810r = aVar3.k(iIntValue);
                return 0;
            case 14:
                gc6Var.f399811s = aVar3.k(iIntValue);
                return 0;
            case 15:
                gc6Var.f399812t = aVar3.k(iIntValue);
                return 0;
            case 16:
                gc6Var.f399813u = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
