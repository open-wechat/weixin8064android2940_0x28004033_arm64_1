package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f407138d;

    /* renamed from: e, reason: collision with root package name */
    public long f407139e;

    /* renamed from: f, reason: collision with root package name */
    public int f407140f;

    /* renamed from: g, reason: collision with root package name */
    public int f407141g;

    /* renamed from: h, reason: collision with root package name */
    public int f407142h;

    /* renamed from: i, reason: collision with root package name */
    public long f407143i;

    /* renamed from: m, reason: collision with root package name */
    public long f407144m;

    /* renamed from: n, reason: collision with root package name */
    public long f407145n;

    /* renamed from: o, reason: collision with root package name */
    public int f407146o;

    /* renamed from: p, reason: collision with root package name */
    public yk0 f407147p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p63)) {
            return false;
        }
        p63 p63Var = (p63) fVar;
        return oy0.f.a(this.BaseResponse, p63Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f407138d), Long.valueOf(p63Var.f407138d)) && oy0.f.a(Long.valueOf(this.f407139e), Long.valueOf(p63Var.f407139e)) && oy0.f.a(Integer.valueOf(this.f407140f), Integer.valueOf(p63Var.f407140f)) && oy0.f.a(Integer.valueOf(this.f407141g), Integer.valueOf(p63Var.f407141g)) && oy0.f.a(Integer.valueOf(this.f407142h), Integer.valueOf(p63Var.f407142h)) && oy0.f.a(Long.valueOf(this.f407143i), Long.valueOf(p63Var.f407143i)) && oy0.f.a(Long.valueOf(this.f407144m), Long.valueOf(p63Var.f407144m)) && oy0.f.a(Long.valueOf(this.f407145n), Long.valueOf(p63Var.f407145n)) && oy0.f.a(Integer.valueOf(this.f407146o), Integer.valueOf(p63Var.f407146o)) && oy0.f.a(this.f407147p, p63Var.f407147p);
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
            aVar.h(2, this.f407138d);
            aVar.h(3, this.f407139e);
            aVar.e(4, this.f407140f);
            aVar.e(5, this.f407141g);
            aVar.e(6, this.f407142h);
            aVar.h(7, this.f407143i);
            aVar.h(8, this.f407144m);
            aVar.h(9, this.f407145n);
            aVar.e(10, this.f407146o);
            yk0 yk0Var = this.f407147p;
            if (yk0Var != null) {
                aVar.i(11, yk0Var.computeSize());
                this.f407147p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f407138d) + gl5.a.h(3, this.f407139e) + gl5.a.e(4, this.f407140f) + gl5.a.e(5, this.f407141g) + gl5.a.e(6, this.f407142h) + gl5.a.h(7, this.f407143i) + gl5.a.h(8, this.f407144m) + gl5.a.h(9, this.f407145n) + gl5.a.e(10, this.f407146o);
            yk0 yk0Var2 = this.f407147p;
            return yk0Var2 != null ? i17 + gl5.a.i(11, yk0Var2.computeSize()) : i17;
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
        p63 p63Var = (p63) objArr[1];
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
                    p63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p63Var.f407138d = aVar3.i(iIntValue);
                return 0;
            case 3:
                p63Var.f407139e = aVar3.i(iIntValue);
                return 0;
            case 4:
                p63Var.f407140f = aVar3.g(iIntValue);
                return 0;
            case 5:
                p63Var.f407141g = aVar3.g(iIntValue);
                return 0;
            case 6:
                p63Var.f407142h = aVar3.g(iIntValue);
                return 0;
            case 7:
                p63Var.f407143i = aVar3.i(iIntValue);
                return 0;
            case 8:
                p63Var.f407144m = aVar3.i(iIntValue);
                return 0;
            case 9:
                p63Var.f407145n = aVar3.i(iIntValue);
                return 0;
            case 10:
                p63Var.f407146o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yk0 yk0Var3 = new yk0();
                    if (bArr2 != null && bArr2.length > 0) {
                        yk0Var3.parseFrom(bArr2);
                    }
                    p63Var.f407147p = yk0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
