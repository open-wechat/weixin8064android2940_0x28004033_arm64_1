package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415276d;

    /* renamed from: e, reason: collision with root package name */
    public String f415277e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f415278f;

    /* renamed from: g, reason: collision with root package name */
    public long f415279g;

    static {
        new yj5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yj5)) {
            return false;
        }
        yj5 yj5Var = (yj5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415276d), Integer.valueOf(yj5Var.f415276d)) && oy0.f.a(this.f415277e, yj5Var.f415277e) && oy0.f.a(this.f415278f, yj5Var.f415278f) && oy0.f.a(Long.valueOf(this.f415279g), Long.valueOf(yj5Var.f415279g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yj5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415276d);
            String str = this.f415277e;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f415278f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f415278f.writeFields(aVar);
            }
            aVar.h(4, this.f415279g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415276d) + 0;
            String str2 = this.f415277e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            nh5 nh5Var2 = this.f415278f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            return iE + gl5.a.h(4, this.f415279g);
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
            this.f415276d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f415277e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f415279g = aVar3.i(iIntValue);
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
            this.f415278f = nh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (yj5) super.parseFrom(bArr);
    }
}
