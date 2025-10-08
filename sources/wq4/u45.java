package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411319d;

    /* renamed from: e, reason: collision with root package name */
    public String f411320e;

    /* renamed from: f, reason: collision with root package name */
    public int f411321f;

    /* renamed from: g, reason: collision with root package name */
    public String f411322g;

    /* renamed from: h, reason: collision with root package name */
    public String f411323h;

    /* renamed from: i, reason: collision with root package name */
    public ok3 f411324i;

    /* renamed from: m, reason: collision with root package name */
    public String f411325m;

    /* renamed from: n, reason: collision with root package name */
    public String f411326n;

    /* renamed from: o, reason: collision with root package name */
    public qi4 f411327o;

    /* renamed from: p, reason: collision with root package name */
    public e34 f411328p;

    /* renamed from: q, reason: collision with root package name */
    public String f411329q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u45)) {
            return false;
        }
        u45 u45Var = (u45) fVar;
        return oy0.f.a(this.BaseResponse, u45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411319d), Integer.valueOf(u45Var.f411319d)) && oy0.f.a(this.f411320e, u45Var.f411320e) && oy0.f.a(Integer.valueOf(this.f411321f), Integer.valueOf(u45Var.f411321f)) && oy0.f.a(this.f411322g, u45Var.f411322g) && oy0.f.a(this.f411323h, u45Var.f411323h) && oy0.f.a(this.f411324i, u45Var.f411324i) && oy0.f.a(this.f411325m, u45Var.f411325m) && oy0.f.a(this.f411326n, u45Var.f411326n) && oy0.f.a(this.f411327o, u45Var.f411327o) && oy0.f.a(this.f411328p, u45Var.f411328p) && oy0.f.a(this.f411329q, u45Var.f411329q);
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
            aVar.e(2, this.f411319d);
            String str = this.f411320e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f411321f);
            String str2 = this.f411322g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f411323h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            ok3 ok3Var = this.f411324i;
            if (ok3Var != null) {
                aVar.i(7, ok3Var.computeSize());
                this.f411324i.writeFields(aVar);
            }
            String str4 = this.f411325m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f411326n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            qi4 qi4Var = this.f411327o;
            if (qi4Var != null) {
                aVar.i(10, qi4Var.computeSize());
                this.f411327o.writeFields(aVar);
            }
            e34 e34Var = this.f411328p;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f411328p.writeFields(aVar);
            }
            String str6 = this.f411329q;
            if (str6 != null) {
                aVar.j(100, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411319d);
            String str7 = this.f411320e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iE = i17 + gl5.a.e(4, this.f411321f);
            String str8 = this.f411322g;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f411323h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            ok3 ok3Var2 = this.f411324i;
            if (ok3Var2 != null) {
                iE += gl5.a.i(7, ok3Var2.computeSize());
            }
            String str10 = this.f411325m;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            String str11 = this.f411326n;
            if (str11 != null) {
                iE += gl5.a.j(9, str11);
            }
            qi4 qi4Var2 = this.f411327o;
            if (qi4Var2 != null) {
                iE += gl5.a.i(10, qi4Var2.computeSize());
            }
            e34 e34Var2 = this.f411328p;
            if (e34Var2 != null) {
                iE += gl5.a.i(99, e34Var2.computeSize());
            }
            String str12 = this.f411329q;
            return str12 != null ? iE + gl5.a.j(100, str12) : iE;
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
        u45 u45Var = (u45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 99) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                e34 e34Var3 = new e34();
                if (bArr != null && bArr.length > 0) {
                    e34Var3.parseFrom(bArr);
                }
                u45Var.f411328p = e34Var3;
            }
            return 0;
        }
        if (iIntValue == 100) {
            u45Var.f411329q = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    u45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                u45Var.f411319d = aVar3.g(iIntValue);
                return 0;
            case 3:
                u45Var.f411320e = aVar3.k(iIntValue);
                return 0;
            case 4:
                u45Var.f411321f = aVar3.g(iIntValue);
                return 0;
            case 5:
                u45Var.f411322g = aVar3.k(iIntValue);
                return 0;
            case 6:
                u45Var.f411323h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ok3 ok3Var3 = new ok3();
                    if (bArr3 != null && bArr3.length > 0) {
                        ok3Var3.parseFrom(bArr3);
                    }
                    u45Var.f411324i = ok3Var3;
                }
                return 0;
            case 8:
                u45Var.f411325m = aVar3.k(iIntValue);
                return 0;
            case 9:
                u45Var.f411326n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    qi4 qi4Var3 = new qi4();
                    if (bArr4 != null && bArr4.length > 0) {
                        qi4Var3.parseFrom(bArr4);
                    }
                    u45Var.f411327o = qi4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
