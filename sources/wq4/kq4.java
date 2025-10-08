package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class kq4 extends yf5 {

    /* renamed from: d */
    public int f403355d;

    /* renamed from: e */
    public String f403356e;

    /* renamed from: f */
    public int f403357f;

    /* renamed from: g */
    public int f403358g;

    /* renamed from: h */
    public String f403359h;

    /* renamed from: i */
    public String f403360i;

    /* renamed from: m */
    public String f403361m;

    /* renamed from: n */
    public String f403362n;

    /* renamed from: o */
    public int f403363o;

    /* renamed from: p */
    public int f403364p;

    /* renamed from: q */
    public fl4 f403365q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kq4)) {
            return false;
        }
        kq4 kq4Var = (kq4) fVar;
        return oy0.f.a(this.BaseResponse, kq4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403355d), Integer.valueOf(kq4Var.f403355d)) && oy0.f.a(this.f403356e, kq4Var.f403356e) && oy0.f.a(Integer.valueOf(this.f403357f), Integer.valueOf(kq4Var.f403357f)) && oy0.f.a(Integer.valueOf(this.f403358g), Integer.valueOf(kq4Var.f403358g)) && oy0.f.a(this.f403359h, kq4Var.f403359h) && oy0.f.a(this.f403360i, kq4Var.f403360i) && oy0.f.a(this.f403361m, kq4Var.f403361m) && oy0.f.a(this.f403362n, kq4Var.f403362n) && oy0.f.a(Integer.valueOf(this.f403363o), Integer.valueOf(kq4Var.f403363o)) && oy0.f.a(Integer.valueOf(this.f403364p), Integer.valueOf(kq4Var.f403364p)) && oy0.f.a(this.f403365q, kq4Var.f403365q);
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
            aVar.e(2, this.f403355d);
            String str = this.f403356e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f403357f);
            aVar.e(5, this.f403358g);
            String str2 = this.f403359h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f403360i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f403361m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f403362n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f403363o);
            aVar.e(11, this.f403364p);
            fl4 fl4Var = this.f403365q;
            if (fl4Var != null) {
                aVar.i(12, fl4Var.computeSize());
                this.f403365q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403355d);
            String str6 = this.f403356e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f403357f) + gl5.a.e(5, this.f403358g);
            String str7 = this.f403359h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f403360i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f403361m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f403362n;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            int iE2 = iE + gl5.a.e(10, this.f403363o) + gl5.a.e(11, this.f403364p);
            fl4 fl4Var2 = this.f403365q;
            return fl4Var2 != null ? iE2 + gl5.a.i(12, fl4Var2.computeSize()) : iE2;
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
        kq4 kq4Var = (kq4) objArr[1];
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
                    kq4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                kq4Var.f403355d = aVar3.g(iIntValue);
                return 0;
            case 3:
                kq4Var.f403356e = aVar3.k(iIntValue);
                return 0;
            case 4:
                kq4Var.f403357f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kq4Var.f403358g = aVar3.g(iIntValue);
                return 0;
            case 6:
                kq4Var.f403359h = aVar3.k(iIntValue);
                return 0;
            case 7:
                kq4Var.f403360i = aVar3.k(iIntValue);
                return 0;
            case 8:
                kq4Var.f403361m = aVar3.k(iIntValue);
                return 0;
            case 9:
                kq4Var.f403362n = aVar3.k(iIntValue);
                return 0;
            case 10:
                kq4Var.f403363o = aVar3.g(iIntValue);
                return 0;
            case 11:
                kq4Var.f403364p = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fl4 fl4Var3 = new fl4();
                    if (bArr2 != null && bArr2.length > 0) {
                        fl4Var3.parseFrom(bArr2);
                    }
                    kq4Var.f403365q = fl4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
