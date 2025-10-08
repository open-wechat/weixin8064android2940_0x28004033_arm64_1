package vv2;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l5 f386688d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386689e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f386690f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f386691g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f386692h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) fVar;
        return oy0.f.a(this.f386688d, q0Var.f386688d) && oy0.f.a(this.f386689e, q0Var.f386689e) && oy0.f.a(Boolean.valueOf(this.f386690f), Boolean.valueOf(q0Var.f386690f)) && oy0.f.a(Boolean.valueOf(this.f386691g), Boolean.valueOf(q0Var.f386691g)) && oy0.f.a(Boolean.valueOf(this.f386692h), Boolean.valueOf(q0Var.f386692h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386689e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l5 l5Var = this.f386688d;
            if (l5Var != null) {
                aVar.i(1, l5Var.computeSize());
                this.f386688d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f386690f);
            aVar.a(4, this.f386691g);
            aVar.a(5, this.f386692h);
            return 0;
        }
        if (i16 == 1) {
            l5 l5Var2 = this.f386688d;
            return (l5Var2 != null ? 0 + gl5.a.i(1, l5Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f386690f) + gl5.a.a(4, this.f386691g) + gl5.a.a(5, this.f386692h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        q0 q0Var = (q0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                l5 l5Var3 = new l5();
                if (bArr2 != null && bArr2.length > 0) {
                    l5Var3.parseFrom(bArr2);
                }
                q0Var.f386688d = l5Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                q0Var.f386690f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                q0Var.f386691g = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            q0Var.f386692h = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            s5 s5Var = new s5();
            if (bArr3 != null && bArr3.length > 0) {
                s5Var.parseFrom(bArr3);
            }
            q0Var.f386689e.add(s5Var);
        }
        return 0;
    }
}
