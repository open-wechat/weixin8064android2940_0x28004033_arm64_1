package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ci4 f398839d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398840e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398841f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f398842g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f70)) {
            return false;
        }
        f70 f70Var = (f70) fVar;
        return oy0.f.a(this.f398839d, f70Var.f398839d) && oy0.f.a(this.f398840e, f70Var.f398840e) && oy0.f.a(this.f398841f, f70Var.f398841f) && oy0.f.a(this.f398842g, f70Var.f398842g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398841f;
        LinkedList linkedList2 = this.f398840e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ci4 ci4Var = this.f398839d;
            if (ci4Var != null) {
                aVar.i(1, ci4Var.computeSize());
                this.f398839d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            String str = this.f398842g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ci4 ci4Var2 = this.f398839d;
            int i17 = (ci4Var2 != null ? 0 + gl5.a.i(1, ci4Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f398842g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        f70 f70Var = (f70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                ci4 ci4Var3 = new ci4();
                if (bArr2 != null && bArr2.length > 0) {
                    ci4Var3.parseFrom(bArr2);
                }
                f70Var.f398839d = ci4Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                wa0 wa0Var = new wa0();
                if (bArr3 != null && bArr3.length > 0) {
                    wa0Var.parseFrom(bArr3);
                }
                f70Var.f398840e.add(wa0Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            f70Var.f398842g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            nm6 nm6Var = new nm6();
            if (bArr4 != null && bArr4.length > 0) {
                nm6Var.parseFrom(bArr4);
            }
            f70Var.f398841f.add(nm6Var);
        }
        return 0;
    }
}
