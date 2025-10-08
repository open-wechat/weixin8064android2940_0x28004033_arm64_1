package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class gq1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public sq1 f400144d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f400145e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f400146f;

    /* renamed from: g, reason: collision with root package name */
    public int f400147g;

    /* renamed from: h, reason: collision with root package name */
    public kq1 f400148h;

    /* renamed from: i, reason: collision with root package name */
    public long f400149i;

    /* renamed from: m, reason: collision with root package name */
    public int f400150m;

    /* renamed from: n, reason: collision with root package name */
    public String f400151n;

    /* renamed from: o, reason: collision with root package name */
    public int f400152o;

    /* renamed from: p, reason: collision with root package name */
    public cp1 f400153p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gq1)) {
            return false;
        }
        gq1 gq1Var = (gq1) fVar;
        return oy0.f.a(this.BaseResponse, gq1Var.BaseResponse) && oy0.f.a(this.f400144d, gq1Var.f400144d) && oy0.f.a(this.f400145e, gq1Var.f400145e) && oy0.f.a(Integer.valueOf(this.f400146f), Integer.valueOf(gq1Var.f400146f)) && oy0.f.a(Integer.valueOf(this.f400147g), Integer.valueOf(gq1Var.f400147g)) && oy0.f.a(this.f400148h, gq1Var.f400148h) && oy0.f.a(Long.valueOf(this.f400149i), Long.valueOf(gq1Var.f400149i)) && oy0.f.a(Integer.valueOf(this.f400150m), Integer.valueOf(gq1Var.f400150m)) && oy0.f.a(this.f400151n, gq1Var.f400151n) && oy0.f.a(Integer.valueOf(this.f400152o), Integer.valueOf(gq1Var.f400152o)) && oy0.f.a(this.f400153p, gq1Var.f400153p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400145e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            sq1 sq1Var = this.f400144d;
            if (sq1Var != null) {
                aVar.i(2, sq1Var.computeSize());
                this.f400144d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f400146f);
            aVar.e(5, this.f400147g);
            kq1 kq1Var = this.f400148h;
            if (kq1Var != null) {
                aVar.i(6, kq1Var.computeSize());
                this.f400148h.writeFields(aVar);
            }
            aVar.h(7, this.f400149i);
            aVar.e(8, this.f400150m);
            String str = this.f400151n;
            if (str != null) {
                aVar.j(9, str);
            }
            aVar.e(10, this.f400152o);
            cp1 cp1Var = this.f400153p;
            if (cp1Var != null) {
                aVar.i(11, cp1Var.computeSize());
                this.f400153p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            sq1 sq1Var2 = this.f400144d;
            if (sq1Var2 != null) {
                i17 += gl5.a.i(2, sq1Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f400146f) + gl5.a.e(5, this.f400147g);
            kq1 kq1Var2 = this.f400148h;
            if (kq1Var2 != null) {
                iG += gl5.a.i(6, kq1Var2.computeSize());
            }
            int iH = iG + gl5.a.h(7, this.f400149i) + gl5.a.e(8, this.f400150m);
            String str2 = this.f400151n;
            if (str2 != null) {
                iH += gl5.a.j(9, str2);
            }
            int iE = iH + gl5.a.e(10, this.f400152o);
            cp1 cp1Var2 = this.f400153p;
            return cp1Var2 != null ? iE + gl5.a.i(11, cp1Var2.computeSize()) : iE;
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
        gq1 gq1Var = (gq1) objArr[1];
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
                    gq1Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sq1 sq1Var3 = new sq1();
                    if (bArr3 != null && bArr3.length > 0) {
                        sq1Var3.parseFrom(bArr3);
                    }
                    gq1Var.f400144d = sq1Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    sq1 sq1Var4 = new sq1();
                    if (bArr4 != null && bArr4.length > 0) {
                        sq1Var4.parseFrom(bArr4);
                    }
                    gq1Var.f400145e.add(sq1Var4);
                }
                return 0;
            case 4:
                gq1Var.f400146f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gq1Var.f400147g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    kq1 kq1Var3 = new kq1();
                    if (bArr5 != null && bArr5.length > 0) {
                        kq1Var3.parseFrom(bArr5);
                    }
                    gq1Var.f400148h = kq1Var3;
                }
                return 0;
            case 7:
                gq1Var.f400149i = aVar3.i(iIntValue);
                return 0;
            case 8:
                gq1Var.f400150m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gq1Var.f400151n = aVar3.k(iIntValue);
                return 0;
            case 10:
                gq1Var.f400152o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    cp1 cp1Var3 = new cp1();
                    if (bArr6 != null && bArr6.length > 0) {
                        cp1Var3.parseFrom(bArr6);
                    }
                    gq1Var.f400153p = cp1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
