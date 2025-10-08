package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: r, reason: collision with root package name */
    public static final n f202883r = new n();

    /* renamed from: d, reason: collision with root package name */
    public long f202884d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f202885e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f202886f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f202887g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f202888h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f202889i = 0;

    /* renamed from: m, reason: collision with root package name */
    public a0 f202890m = new a0();

    /* renamed from: n, reason: collision with root package name */
    public long f202891n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f202892o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f202893p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f202894q = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(Long.valueOf(this.f202884d), Long.valueOf(nVar.f202884d)) && oy0.f.a(Integer.valueOf(this.f202885e), Integer.valueOf(nVar.f202885e)) && oy0.f.a(Integer.valueOf(this.f202886f), Integer.valueOf(nVar.f202886f)) && oy0.f.a(Integer.valueOf(this.f202887g), Integer.valueOf(nVar.f202887g)) && oy0.f.a(Integer.valueOf(this.f202888h), Integer.valueOf(nVar.f202888h)) && oy0.f.a(Integer.valueOf(this.f202889i), Integer.valueOf(nVar.f202889i)) && oy0.f.a(this.f202890m, nVar.f202890m) && oy0.f.a(Long.valueOf(this.f202891n), Long.valueOf(nVar.f202891n)) && oy0.f.a(Long.valueOf(this.f202892o), Long.valueOf(nVar.f202892o)) && oy0.f.a(Long.valueOf(this.f202893p), Long.valueOf(nVar.f202893p)) && oy0.f.a(Long.valueOf(this.f202894q), Long.valueOf(nVar.f202894q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202884d);
            aVar.e(2, this.f202885e);
            aVar.e(3, this.f202886f);
            aVar.e(4, this.f202887g);
            aVar.e(5, this.f202888h);
            aVar.e(6, this.f202889i);
            a0 a0Var = this.f202890m;
            if (a0Var != null) {
                aVar.i(7, a0Var.computeSize());
                this.f202890m.writeFields(aVar);
            }
            aVar.h(8, this.f202891n);
            aVar.h(9, this.f202892o);
            aVar.h(10, this.f202893p);
            aVar.h(11, this.f202894q);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202884d) + 0 + gl5.a.e(2, this.f202885e) + gl5.a.e(3, this.f202886f) + gl5.a.e(4, this.f202887g) + gl5.a.e(5, this.f202888h) + gl5.a.e(6, this.f202889i);
            a0 a0Var2 = this.f202890m;
            if (a0Var2 != null) {
                iH += gl5.a.i(7, a0Var2.computeSize());
            }
            return iH + gl5.a.h(8, this.f202891n) + gl5.a.h(9, this.f202892o) + gl5.a.h(10, this.f202893p) + gl5.a.h(11, this.f202894q);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f202884d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f202885e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f202886f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f202887g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f202888h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f202889i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a0 a0Var3 = new a0();
                    if (bArr != null && bArr.length > 0) {
                        a0Var3.parseFrom(bArr);
                    }
                    this.f202890m = a0Var3;
                }
                return 0;
            case 8:
                this.f202891n = aVar3.i(iIntValue);
                return 0;
            case 9:
                this.f202892o = aVar3.i(iIntValue);
                return 0;
            case 10:
                this.f202893p = aVar3.i(iIntValue);
                return 0;
            case 11:
                this.f202894q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (n) super.parseFrom(bArr);
    }
}
