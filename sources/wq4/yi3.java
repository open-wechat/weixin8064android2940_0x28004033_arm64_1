package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yi3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f415239d;

    /* renamed from: e, reason: collision with root package name */
    public String f415240e;

    /* renamed from: f, reason: collision with root package name */
    public int f415241f;

    /* renamed from: g, reason: collision with root package name */
    public String f415242g;

    /* renamed from: h, reason: collision with root package name */
    public yr4 f415243h;

    /* renamed from: m, reason: collision with root package name */
    public String f415245m;

    /* renamed from: n, reason: collision with root package name */
    public String f415246n;

    /* renamed from: o, reason: collision with root package name */
    public int f415247o;

    /* renamed from: p, reason: collision with root package name */
    public String f415248p;

    /* renamed from: q, reason: collision with root package name */
    public String f415249q;

    /* renamed from: r, reason: collision with root package name */
    public String f415250r;

    /* renamed from: s, reason: collision with root package name */
    public String f415251s;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f415244i = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f415252t = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yi3)) {
            return false;
        }
        yi3 yi3Var = (yi3) fVar;
        return oy0.f.a(this.BaseResponse, yi3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415239d), Integer.valueOf(yi3Var.f415239d)) && oy0.f.a(this.f415240e, yi3Var.f415240e) && oy0.f.a(Integer.valueOf(this.f415241f), Integer.valueOf(yi3Var.f415241f)) && oy0.f.a(this.f415242g, yi3Var.f415242g) && oy0.f.a(this.f415243h, yi3Var.f415243h) && oy0.f.a(this.f415244i, yi3Var.f415244i) && oy0.f.a(this.f415245m, yi3Var.f415245m) && oy0.f.a(this.f415246n, yi3Var.f415246n) && oy0.f.a(Integer.valueOf(this.f415247o), Integer.valueOf(yi3Var.f415247o)) && oy0.f.a(this.f415248p, yi3Var.f415248p) && oy0.f.a(this.f415249q, yi3Var.f415249q) && oy0.f.a(this.f415250r, yi3Var.f415250r) && oy0.f.a(this.f415251s, yi3Var.f415251s) && oy0.f.a(this.f415252t, yi3Var.f415252t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415252t;
        LinkedList linkedList2 = this.f415244i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415239d);
            String str = this.f415240e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f415241f);
            String str2 = this.f415242g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            yr4 yr4Var = this.f415243h;
            if (yr4Var != null) {
                aVar.i(6, yr4Var.computeSize());
                this.f415243h.writeFields(aVar);
            }
            aVar.g(7, 8, linkedList2);
            String str3 = this.f415245m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f415246n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f415247o);
            String str5 = this.f415248p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f415249q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f415250r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f415251s;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.g(16, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f415239d);
            String str9 = this.f415240e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iE = i17 + gl5.a.e(4, this.f415241f);
            String str10 = this.f415242g;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            yr4 yr4Var2 = this.f415243h;
            if (yr4Var2 != null) {
                iE += gl5.a.i(6, yr4Var2.computeSize());
            }
            int iG = iE + gl5.a.g(7, 8, linkedList2);
            String str11 = this.f415245m;
            if (str11 != null) {
                iG += gl5.a.j(8, str11);
            }
            String str12 = this.f415246n;
            if (str12 != null) {
                iG += gl5.a.j(9, str12);
            }
            int iE2 = iG + gl5.a.e(10, this.f415247o);
            String str13 = this.f415248p;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            String str14 = this.f415249q;
            if (str14 != null) {
                iE2 += gl5.a.j(12, str14);
            }
            String str15 = this.f415250r;
            if (str15 != null) {
                iE2 += gl5.a.j(13, str15);
            }
            String str16 = this.f415251s;
            if (str16 != null) {
                iE2 += gl5.a.j(14, str16);
            }
            return iE2 + gl5.a.g(16, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        yi3 yi3Var = (yi3) objArr[1];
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
                    yi3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                yi3Var.f415239d = aVar3.g(iIntValue);
                return 0;
            case 3:
                yi3Var.f415240e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yi3Var.f415241f = aVar3.g(iIntValue);
                return 0;
            case 5:
                yi3Var.f415242g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yr4 yr4Var3 = new yr4();
                    if (bArr3 != null && bArr3.length > 0) {
                        yr4Var3.parseFrom(bArr3);
                    }
                    yi3Var.f415243h = yr4Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    we4 we4Var = new we4();
                    if (bArr4 != null && bArr4.length > 0) {
                        we4Var.parseFrom(bArr4);
                    }
                    yi3Var.f415244i.add(we4Var);
                }
                return 0;
            case 8:
                yi3Var.f415245m = aVar3.k(iIntValue);
                return 0;
            case 9:
                yi3Var.f415246n = aVar3.k(iIntValue);
                return 0;
            case 10:
                yi3Var.f415247o = aVar3.g(iIntValue);
                return 0;
            case 11:
                yi3Var.f415248p = aVar3.k(iIntValue);
                return 0;
            case 12:
                yi3Var.f415249q = aVar3.k(iIntValue);
                return 0;
            case 13:
                yi3Var.f415250r = aVar3.k(iIntValue);
                return 0;
            case 14:
                yi3Var.f415251s = aVar3.k(iIntValue);
                return 0;
            case 15:
            default:
                return -1;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    z17 z17Var = new z17();
                    if (bArr5 != null && bArr5.length > 0) {
                        z17Var.parseFrom(bArr5);
                    }
                    yi3Var.f415252t.add(z17Var);
                }
                return 0;
        }
    }
}
