package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f396118d;

    /* renamed from: e, reason: collision with root package name */
    public long f396119e;

    /* renamed from: f, reason: collision with root package name */
    public int f396120f;

    /* renamed from: g, reason: collision with root package name */
    public int f396121g;

    /* renamed from: h, reason: collision with root package name */
    public int f396122h;

    /* renamed from: i, reason: collision with root package name */
    public oh5 f396123i;

    /* renamed from: m, reason: collision with root package name */
    public int f396124m;

    /* renamed from: n, reason: collision with root package name */
    public int f396125n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) fVar;
        return oy0.f.a(this.f396118d, c4Var.f396118d) && oy0.f.a(Long.valueOf(this.f396119e), Long.valueOf(c4Var.f396119e)) && oy0.f.a(Integer.valueOf(this.f396120f), Integer.valueOf(c4Var.f396120f)) && oy0.f.a(Integer.valueOf(this.f396121g), Integer.valueOf(c4Var.f396121g)) && oy0.f.a(Integer.valueOf(this.f396122h), Integer.valueOf(c4Var.f396122h)) && oy0.f.a(this.f396123i, c4Var.f396123i) && oy0.f.a(Integer.valueOf(this.f396124m), Integer.valueOf(c4Var.f396124m)) && oy0.f.a(Integer.valueOf(this.f396125n), Integer.valueOf(c4Var.f396125n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f396118d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f396118d.writeFields(aVar);
            }
            aVar.h(2, this.f396119e);
            aVar.e(3, this.f396120f);
            aVar.e(4, this.f396121g);
            aVar.e(5, this.f396122h);
            oh5 oh5Var2 = this.f396123i;
            if (oh5Var2 != null) {
                aVar.i(6, oh5Var2.computeSize());
                this.f396123i.writeFields(aVar);
            }
            aVar.e(7, this.f396124m);
            aVar.e(8, this.f396125n);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f396118d;
            int i17 = (oh5Var3 != null ? 0 + gl5.a.i(1, oh5Var3.computeSize()) : 0) + gl5.a.h(2, this.f396119e) + gl5.a.e(3, this.f396120f) + gl5.a.e(4, this.f396121g) + gl5.a.e(5, this.f396122h);
            oh5 oh5Var4 = this.f396123i;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(6, oh5Var4.computeSize());
            }
            return i17 + gl5.a.e(7, this.f396124m) + gl5.a.e(8, this.f396125n);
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
        c4 c4Var = (c4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var5 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var5.b(bArr);
                    }
                    c4Var.f396118d = oh5Var5;
                }
                return 0;
            case 2:
                c4Var.f396119e = aVar3.i(iIntValue);
                return 0;
            case 3:
                c4Var.f396120f = aVar3.g(iIntValue);
                return 0;
            case 4:
                c4Var.f396121g = aVar3.g(iIntValue);
                return 0;
            case 5:
                c4Var.f396122h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var6 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var6.b(bArr2);
                    }
                    c4Var.f396123i = oh5Var6;
                }
                return 0;
            case 7:
                c4Var.f396124m = aVar3.g(iIntValue);
                return 0;
            case 8:
                c4Var.f396125n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
