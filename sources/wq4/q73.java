package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q73 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408081d;

    /* renamed from: e, reason: collision with root package name */
    public tl3 f408082e;

    /* renamed from: f, reason: collision with root package name */
    public String f408083f;

    /* renamed from: g, reason: collision with root package name */
    public int f408084g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q73)) {
            return false;
        }
        q73 q73Var = (q73) fVar;
        return oy0.f.a(Integer.valueOf(this.f408081d), Integer.valueOf(q73Var.f408081d)) && oy0.f.a(this.f408082e, q73Var.f408082e) && oy0.f.a(this.f408083f, q73Var.f408083f) && oy0.f.a(Integer.valueOf(this.f408084g), Integer.valueOf(q73Var.f408084g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408081d);
            tl3 tl3Var = this.f408082e;
            if (tl3Var != null) {
                aVar.i(2, tl3Var.computeSize());
                this.f408082e.writeFields(aVar);
            }
            String str = this.f408083f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f408084g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408081d) + 0;
            tl3 tl3Var2 = this.f408082e;
            if (tl3Var2 != null) {
                iE += gl5.a.i(2, tl3Var2.computeSize());
            }
            String str2 = this.f408083f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.e(4, this.f408084g);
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
        q73 q73Var = (q73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q73Var.f408081d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                q73Var.f408083f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            q73Var.f408084g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            tl3 tl3Var3 = new tl3();
            if (bArr != null && bArr.length > 0) {
                tl3Var3.parseFrom(bArr);
            }
            q73Var.f408082e = tl3Var3;
        }
        return 0;
    }
}
