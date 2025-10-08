package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f411099d;

    /* renamed from: e */
    public nh5 f411100e;

    /* renamed from: f */
    public int f411101f;

    /* renamed from: g */
    public int f411102g;

    /* renamed from: h */
    public int f411103h;

    /* renamed from: i */
    public String f411104i;

    /* renamed from: m */
    public int f411105m;

    /* renamed from: n */
    public int f411106n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tv5)) {
            return false;
        }
        tv5 tv5Var = (tv5) fVar;
        return oy0.f.a(this.f411099d, tv5Var.f411099d) && oy0.f.a(this.f411100e, tv5Var.f411100e) && oy0.f.a(Integer.valueOf(this.f411101f), Integer.valueOf(tv5Var.f411101f)) && oy0.f.a(Integer.valueOf(this.f411102g), Integer.valueOf(tv5Var.f411102g)) && oy0.f.a(Integer.valueOf(this.f411103h), Integer.valueOf(tv5Var.f411103h)) && oy0.f.a(this.f411104i, tv5Var.f411104i) && oy0.f.a(Integer.valueOf(this.f411105m), Integer.valueOf(tv5Var.f411105m)) && oy0.f.a(Integer.valueOf(this.f411106n), Integer.valueOf(tv5Var.f411106n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411099d;
            if (str != null) {
                aVar.j(1, str);
            }
            nh5 nh5Var = this.f411100e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f411100e.writeFields(aVar);
            }
            aVar.e(3, this.f411101f);
            aVar.e(4, this.f411102g);
            aVar.e(5, this.f411103h);
            String str2 = this.f411104i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f411105m);
            aVar.e(8, this.f411106n);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411099d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            nh5 nh5Var2 = this.f411100e;
            if (nh5Var2 != null) {
                iJ += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(3, this.f411101f) + gl5.a.e(4, this.f411102g) + gl5.a.e(5, this.f411103h);
            String str4 = this.f411104i;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.e(7, this.f411105m) + gl5.a.e(8, this.f411106n);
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
        tv5 tv5Var = (tv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tv5Var.f411099d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    tv5Var.f411100e = nh5Var3;
                }
                return 0;
            case 3:
                tv5Var.f411101f = aVar3.g(iIntValue);
                return 0;
            case 4:
                tv5Var.f411102g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tv5Var.f411103h = aVar3.g(iIntValue);
                return 0;
            case 6:
                tv5Var.f411104i = aVar3.k(iIntValue);
                return 0;
            case 7:
                tv5Var.f411105m = aVar3.g(iIntValue);
                return 0;
            case 8:
                tv5Var.f411106n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
