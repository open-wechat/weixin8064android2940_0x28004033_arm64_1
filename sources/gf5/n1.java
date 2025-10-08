package gf5;

import java.util.LinkedList;
import wq4.nh5;

/* loaded from: classes4.dex */
public class n1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242575d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f242576e;

    /* renamed from: f, reason: collision with root package name */
    public String f242577f;

    /* renamed from: g, reason: collision with root package name */
    public int f242578g;

    /* renamed from: h, reason: collision with root package name */
    public String f242579h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242580i = new boolean[6];

    static {
        new n1();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) fVar;
        return oy0.f.a(Integer.valueOf(this.f242575d), Integer.valueOf(n1Var.f242575d)) && oy0.f.a(this.f242576e, n1Var.f242576e) && oy0.f.a(this.f242577f, n1Var.f242577f) && oy0.f.a(Integer.valueOf(this.f242578g), Integer.valueOf(n1Var.f242578g)) && oy0.f.a(this.f242579h, n1Var.f242579h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242580i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242575d);
            }
            nh5 nh5Var = this.f242576e;
            if (nh5Var != null && zArr[2]) {
                aVar.i(2, nh5Var.computeSize());
                this.f242576e.writeFields(aVar);
            }
            String str = this.f242577f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242578g);
            }
            String str2 = this.f242579h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242575d) : 0;
            nh5 nh5Var2 = this.f242576e;
            if (nh5Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, nh5Var2.computeSize());
            }
            String str3 = this.f242577f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f242578g);
            }
            String str4 = this.f242579h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
        if (iIntValue == 1) {
            this.f242575d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f242577f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f242578g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f242579h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            this.f242576e = nh5Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (n1) super.parseFrom(bArr);
    }
}
