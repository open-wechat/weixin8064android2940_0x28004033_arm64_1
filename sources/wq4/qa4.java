package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class qa4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408159d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f408160e;

    /* renamed from: f, reason: collision with root package name */
    public int f408161f;

    /* renamed from: g, reason: collision with root package name */
    public int f408162g;

    /* renamed from: h, reason: collision with root package name */
    public int f408163h;

    /* renamed from: i, reason: collision with root package name */
    public int f408164i;

    /* renamed from: m, reason: collision with root package name */
    public int f408165m;

    /* renamed from: n, reason: collision with root package name */
    public long f408166n;

    /* renamed from: o, reason: collision with root package name */
    public String f408167o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qa4)) {
            return false;
        }
        qa4 qa4Var = (qa4) fVar;
        return oy0.f.a(Integer.valueOf(this.f408159d), Integer.valueOf(qa4Var.f408159d)) && oy0.f.a(this.f408160e, qa4Var.f408160e) && oy0.f.a(Integer.valueOf(this.f408161f), Integer.valueOf(qa4Var.f408161f)) && oy0.f.a(Integer.valueOf(this.f408162g), Integer.valueOf(qa4Var.f408162g)) && oy0.f.a(Integer.valueOf(this.f408163h), Integer.valueOf(qa4Var.f408163h)) && oy0.f.a(Integer.valueOf(this.f408164i), Integer.valueOf(qa4Var.f408164i)) && oy0.f.a(Integer.valueOf(this.f408165m), Integer.valueOf(qa4Var.f408165m)) && oy0.f.a(Long.valueOf(this.f408166n), Long.valueOf(qa4Var.f408166n)) && oy0.f.a(this.f408167o, qa4Var.f408167o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408159d);
            oh5 oh5Var = this.f408160e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f408160e.writeFields(aVar);
            }
            aVar.e(3, this.f408161f);
            aVar.e(4, this.f408162g);
            aVar.e(5, this.f408163h);
            aVar.e(6, this.f408164i);
            aVar.e(7, this.f408165m);
            aVar.h(8, this.f408166n);
            String str = this.f408167o;
            if (str != null) {
                aVar.j(9, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408159d) + 0;
            oh5 oh5Var2 = this.f408160e;
            if (oh5Var2 != null) {
                iE += gl5.a.i(2, oh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f408161f) + gl5.a.e(4, this.f408162g) + gl5.a.e(5, this.f408163h) + gl5.a.e(6, this.f408164i) + gl5.a.e(7, this.f408165m) + gl5.a.h(8, this.f408166n);
            String str2 = this.f408167o;
            return str2 != null ? iE2 + gl5.a.j(9, str2) : iE2;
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
        qa4 qa4Var = (qa4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qa4Var.f408159d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var3 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var3.b(bArr);
                    }
                    qa4Var.f408160e = oh5Var3;
                }
                return 0;
            case 3:
                qa4Var.f408161f = aVar3.g(iIntValue);
                return 0;
            case 4:
                qa4Var.f408162g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qa4Var.f408163h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qa4Var.f408164i = aVar3.g(iIntValue);
                return 0;
            case 7:
                qa4Var.f408165m = aVar3.g(iIntValue);
                return 0;
            case 8:
                qa4Var.f408166n = aVar3.i(iIntValue);
                return 0;
            case 9:
                qa4Var.f408167o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
