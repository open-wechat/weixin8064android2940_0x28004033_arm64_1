package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397817d;

    /* renamed from: e, reason: collision with root package name */
    public int f397818e;

    /* renamed from: f, reason: collision with root package name */
    public zv5 f397819f;

    /* renamed from: g, reason: collision with root package name */
    public int f397820g;

    /* renamed from: h, reason: collision with root package name */
    public int f397821h;

    /* renamed from: i, reason: collision with root package name */
    public int f397822i;

    /* renamed from: m, reason: collision with root package name */
    public String f397823m;

    /* renamed from: n, reason: collision with root package name */
    public String f397824n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e06)) {
            return false;
        }
        e06 e06Var = (e06) fVar;
        return oy0.f.a(Integer.valueOf(this.f397817d), Integer.valueOf(e06Var.f397817d)) && oy0.f.a(Integer.valueOf(this.f397818e), Integer.valueOf(e06Var.f397818e)) && oy0.f.a(this.f397819f, e06Var.f397819f) && oy0.f.a(Integer.valueOf(this.f397820g), Integer.valueOf(e06Var.f397820g)) && oy0.f.a(Integer.valueOf(this.f397821h), Integer.valueOf(e06Var.f397821h)) && oy0.f.a(Integer.valueOf(this.f397822i), Integer.valueOf(e06Var.f397822i)) && oy0.f.a(this.f397823m, e06Var.f397823m) && oy0.f.a(this.f397824n, e06Var.f397824n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397817d);
            aVar.e(2, this.f397818e);
            zv5 zv5Var = this.f397819f;
            if (zv5Var != null) {
                aVar.i(5, zv5Var.computeSize());
                this.f397819f.writeFields(aVar);
            }
            aVar.e(6, this.f397820g);
            aVar.e(8, this.f397821h);
            aVar.e(9, this.f397822i);
            String str = this.f397823m;
            if (str != null) {
                aVar.j(10, str);
            }
            String str2 = this.f397824n;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397817d) + 0 + gl5.a.e(2, this.f397818e);
            zv5 zv5Var2 = this.f397819f;
            if (zv5Var2 != null) {
                iE += gl5.a.i(5, zv5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f397820g) + gl5.a.e(8, this.f397821h) + gl5.a.e(9, this.f397822i);
            String str3 = this.f397823m;
            if (str3 != null) {
                iE2 += gl5.a.j(10, str3);
            }
            String str4 = this.f397824n;
            return str4 != null ? iE2 + gl5.a.j(11, str4) : iE2;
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
        e06 e06Var = (e06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            e06Var.f397817d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            e06Var.f397818e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                zv5 zv5Var3 = new zv5();
                if (bArr != null && bArr.length > 0) {
                    zv5Var3.parseFrom(bArr);
                }
                e06Var.f397819f = zv5Var3;
            }
            return 0;
        }
        if (iIntValue == 6) {
            e06Var.f397820g = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 8:
                e06Var.f397821h = aVar3.g(iIntValue);
                return 0;
            case 9:
                e06Var.f397822i = aVar3.g(iIntValue);
                return 0;
            case 10:
                e06Var.f397823m = aVar3.k(iIntValue);
                return 0;
            case 11:
                e06Var.f397824n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
