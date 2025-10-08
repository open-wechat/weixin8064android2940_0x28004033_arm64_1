package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407714d;

    /* renamed from: e, reason: collision with root package name */
    public int f407715e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f407716f;

    /* renamed from: g, reason: collision with root package name */
    public int f407717g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pw2)) {
            return false;
        }
        pw2 pw2Var = (pw2) fVar;
        return oy0.f.a(Integer.valueOf(this.f407714d), Integer.valueOf(pw2Var.f407714d)) && oy0.f.a(Integer.valueOf(this.f407715e), Integer.valueOf(pw2Var.f407715e)) && oy0.f.a(this.f407716f, pw2Var.f407716f) && oy0.f.a(Integer.valueOf(this.f407717g), Integer.valueOf(pw2Var.f407717g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407714d);
            aVar.e(2, this.f407715e);
            nh5 nh5Var = this.f407716f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f407716f.writeFields(aVar);
            }
            aVar.e(4, this.f407717g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407714d) + 0 + gl5.a.e(2, this.f407715e);
            nh5 nh5Var2 = this.f407716f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(3, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(4, this.f407717g);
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
        pw2 pw2Var = (pw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pw2Var.f407714d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pw2Var.f407715e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            pw2Var.f407717g = aVar3.g(iIntValue);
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
            pw2Var.f407716f = nh5Var3;
        }
        return 0;
    }
}
