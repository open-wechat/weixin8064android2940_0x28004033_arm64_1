package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class yg extends yf5 {

    /* renamed from: d */
    public String f415148d;

    /* renamed from: e */
    public nh5 f415149e;

    /* renamed from: f */
    public int f415150f;

    /* renamed from: g */
    public int f415151g;

    /* renamed from: h */
    public String f415152h;

    /* renamed from: i */
    public int f415153i;

    /* renamed from: m */
    public String f415154m;

    /* renamed from: n */
    public oh5 f415155n;

    /* renamed from: o */
    public nh5 f415156o;

    /* renamed from: p */
    public nh5 f415157p;

    /* renamed from: q */
    public sh5 f415158q;

    /* renamed from: r */
    public int f415159r;

    /* renamed from: s */
    public nh5 f415160s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yg)) {
            return false;
        }
        yg ygVar = (yg) fVar;
        return oy0.f.a(this.BaseResponse, ygVar.BaseResponse) && oy0.f.a(this.f415148d, ygVar.f415148d) && oy0.f.a(this.f415149e, ygVar.f415149e) && oy0.f.a(Integer.valueOf(this.f415150f), Integer.valueOf(ygVar.f415150f)) && oy0.f.a(Integer.valueOf(this.f415151g), Integer.valueOf(ygVar.f415151g)) && oy0.f.a(this.f415152h, ygVar.f415152h) && oy0.f.a(Integer.valueOf(this.f415153i), Integer.valueOf(ygVar.f415153i)) && oy0.f.a(this.f415154m, ygVar.f415154m) && oy0.f.a(this.f415155n, ygVar.f415155n) && oy0.f.a(this.f415156o, ygVar.f415156o) && oy0.f.a(this.f415157p, ygVar.f415157p) && oy0.f.a(this.f415158q, ygVar.f415158q) && oy0.f.a(Integer.valueOf(this.f415159r), Integer.valueOf(ygVar.f415159r)) && oy0.f.a(this.f415160s, ygVar.f415160s);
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
            String str = this.f415148d;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f415149e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f415149e.writeFields(aVar);
            }
            aVar.e(4, this.f415150f);
            aVar.e(5, this.f415151g);
            String str2 = this.f415152h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f415153i);
            String str3 = this.f415154m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            oh5 oh5Var = this.f415155n;
            if (oh5Var != null) {
                aVar.i(9, oh5Var.computeSize());
                this.f415155n.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f415156o;
            if (nh5Var2 != null) {
                aVar.i(10, nh5Var2.computeSize());
                this.f415156o.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f415157p;
            if (nh5Var3 != null) {
                aVar.i(11, nh5Var3.computeSize());
                this.f415157p.writeFields(aVar);
            }
            sh5 sh5Var = this.f415158q;
            if (sh5Var != null) {
                aVar.i(12, sh5Var.computeSize());
                this.f415158q.writeFields(aVar);
            }
            aVar.e(13, this.f415159r);
            nh5 nh5Var4 = this.f415160s;
            if (nh5Var4 != null) {
                aVar.i(14, nh5Var4.computeSize());
                this.f415160s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str4 = this.f415148d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            nh5 nh5Var5 = this.f415149e;
            if (nh5Var5 != null) {
                i17 += gl5.a.i(3, nh5Var5.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f415150f) + gl5.a.e(5, this.f415151g);
            String str5 = this.f415152h;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            int iE2 = iE + gl5.a.e(7, this.f415153i);
            String str6 = this.f415154m;
            if (str6 != null) {
                iE2 += gl5.a.j(8, str6);
            }
            oh5 oh5Var2 = this.f415155n;
            if (oh5Var2 != null) {
                iE2 += gl5.a.i(9, oh5Var2.computeSize());
            }
            nh5 nh5Var6 = this.f415156o;
            if (nh5Var6 != null) {
                iE2 += gl5.a.i(10, nh5Var6.computeSize());
            }
            nh5 nh5Var7 = this.f415157p;
            if (nh5Var7 != null) {
                iE2 += gl5.a.i(11, nh5Var7.computeSize());
            }
            sh5 sh5Var2 = this.f415158q;
            if (sh5Var2 != null) {
                iE2 += gl5.a.i(12, sh5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(13, this.f415159r);
            nh5 nh5Var8 = this.f415160s;
            return nh5Var8 != null ? iE3 + gl5.a.i(14, nh5Var8.computeSize()) : iE3;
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
        yg ygVar = (yg) objArr[1];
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
                    ygVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ygVar.f415148d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var9 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var9.b(bArr2);
                    }
                    ygVar.f415149e = nh5Var9;
                }
                return 0;
            case 4:
                ygVar.f415150f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ygVar.f415151g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ygVar.f415152h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ygVar.f415153i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ygVar.f415154m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var3 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var3.b(bArr3);
                    }
                    ygVar.f415155n = oh5Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var10 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var10.b(bArr4);
                    }
                    ygVar.f415156o = nh5Var10;
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var11 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var11.b(bArr5);
                    }
                    ygVar.f415157p = nh5Var11;
                }
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    sh5 sh5Var3 = new sh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        sh5Var3.parseFrom(bArr6);
                    }
                    ygVar.f415158q = sh5Var3;
                }
                return 0;
            case 13:
                ygVar.f415159r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var12 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var12.b(bArr7);
                    }
                    ygVar.f415160s = nh5Var12;
                }
                return 0;
            default:
                return -1;
        }
    }
}
