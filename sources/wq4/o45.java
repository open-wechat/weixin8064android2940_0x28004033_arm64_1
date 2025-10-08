package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o45 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406265d;

    /* renamed from: e, reason: collision with root package name */
    public String f406266e;

    /* renamed from: f, reason: collision with root package name */
    public String f406267f;

    /* renamed from: g, reason: collision with root package name */
    public long f406268g;

    /* renamed from: h, reason: collision with root package name */
    public long f406269h;

    /* renamed from: i, reason: collision with root package name */
    public tg5 f406270i;

    /* renamed from: m, reason: collision with root package name */
    public p96 f406271m;

    /* renamed from: n, reason: collision with root package name */
    public String f406272n;

    /* renamed from: o, reason: collision with root package name */
    public int f406273o;

    /* renamed from: p, reason: collision with root package name */
    public String f406274p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o45)) {
            return false;
        }
        o45 o45Var = (o45) fVar;
        return oy0.f.a(this.BaseResponse, o45Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406265d), Integer.valueOf(o45Var.f406265d)) && oy0.f.a(this.f406266e, o45Var.f406266e) && oy0.f.a(this.f406267f, o45Var.f406267f) && oy0.f.a(Long.valueOf(this.f406268g), Long.valueOf(o45Var.f406268g)) && oy0.f.a(Long.valueOf(this.f406269h), Long.valueOf(o45Var.f406269h)) && oy0.f.a(this.f406270i, o45Var.f406270i) && oy0.f.a(this.f406271m, o45Var.f406271m) && oy0.f.a(this.f406272n, o45Var.f406272n) && oy0.f.a(Integer.valueOf(this.f406273o), Integer.valueOf(o45Var.f406273o)) && oy0.f.a(this.f406274p, o45Var.f406274p);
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
            aVar.e(2, this.f406265d);
            String str = this.f406266e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f406267f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f406268g);
            aVar.h(6, this.f406269h);
            tg5 tg5Var = this.f406270i;
            if (tg5Var != null) {
                aVar.i(7, tg5Var.computeSize());
                this.f406270i.writeFields(aVar);
            }
            p96 p96Var = this.f406271m;
            if (p96Var != null) {
                aVar.i(8, p96Var.computeSize());
                this.f406271m.writeFields(aVar);
            }
            String str3 = this.f406272n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f406273o);
            String str4 = this.f406274p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406265d);
            String str5 = this.f406266e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f406267f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iH = i17 + gl5.a.h(5, this.f406268g) + gl5.a.h(6, this.f406269h);
            tg5 tg5Var2 = this.f406270i;
            if (tg5Var2 != null) {
                iH += gl5.a.i(7, tg5Var2.computeSize());
            }
            p96 p96Var2 = this.f406271m;
            if (p96Var2 != null) {
                iH += gl5.a.i(8, p96Var2.computeSize());
            }
            String str7 = this.f406272n;
            if (str7 != null) {
                iH += gl5.a.j(9, str7);
            }
            int iE = iH + gl5.a.e(10, this.f406273o);
            String str8 = this.f406274p;
            return str8 != null ? iE + gl5.a.j(11, str8) : iE;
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
        o45 o45Var = (o45) objArr[1];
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
                    o45Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                o45Var.f406265d = aVar3.g(iIntValue);
                return 0;
            case 3:
                o45Var.f406266e = aVar3.k(iIntValue);
                return 0;
            case 4:
                o45Var.f406267f = aVar3.k(iIntValue);
                return 0;
            case 5:
                o45Var.f406268g = aVar3.i(iIntValue);
                return 0;
            case 6:
                o45Var.f406269h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    tg5 tg5Var3 = new tg5();
                    if (bArr2 != null && bArr2.length > 0) {
                        tg5Var3.parseFrom(bArr2);
                    }
                    o45Var.f406270i = tg5Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    p96 p96Var3 = new p96();
                    if (bArr3 != null && bArr3.length > 0) {
                        p96Var3.parseFrom(bArr3);
                    }
                    o45Var.f406271m = p96Var3;
                }
                return 0;
            case 9:
                o45Var.f406272n = aVar3.k(iIntValue);
                return 0;
            case 10:
                o45Var.f406273o = aVar3.g(iIntValue);
                return 0;
            case 11:
                o45Var.f406274p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
