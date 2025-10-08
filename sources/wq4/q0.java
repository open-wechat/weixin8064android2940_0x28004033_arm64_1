package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407848d;

    /* renamed from: e, reason: collision with root package name */
    public int f407849e;

    /* renamed from: g, reason: collision with root package name */
    public int f407851g;

    /* renamed from: h, reason: collision with root package name */
    public int f407852h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f407850f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f407853i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) fVar;
        return oy0.f.a(Integer.valueOf(this.f407848d), Integer.valueOf(q0Var.f407848d)) && oy0.f.a(Integer.valueOf(this.f407849e), Integer.valueOf(q0Var.f407849e)) && oy0.f.a(this.f407850f, q0Var.f407850f) && oy0.f.a(Integer.valueOf(this.f407851g), Integer.valueOf(q0Var.f407851g)) && oy0.f.a(Integer.valueOf(this.f407852h), Integer.valueOf(q0Var.f407852h)) && oy0.f.a(this.f407853i, q0Var.f407853i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407853i;
        LinkedList linkedList2 = this.f407850f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407848d);
            aVar.e(2, this.f407849e);
            aVar.g(3, 8, linkedList2);
            aVar.e(4, this.f407851g);
            aVar.e(5, this.f407852h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f407848d) + 0 + gl5.a.e(2, this.f407849e) + gl5.a.g(3, 8, linkedList2) + gl5.a.e(4, this.f407851g) + gl5.a.e(5, this.f407852h) + gl5.a.g(6, 8, linkedList);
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
        q0 q0Var = (q0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q0Var.f407848d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q0Var.f407849e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o0 o0Var = new o0();
                    if (bArr2 != null && bArr2.length > 0) {
                        o0Var.parseFrom(bArr2);
                    }
                    q0Var.f407850f.add(o0Var);
                }
                return 0;
            case 4:
                q0Var.f407851g = aVar3.g(iIntValue);
                return 0;
            case 5:
                q0Var.f407852h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    o0 o0Var2 = new o0();
                    if (bArr3 != null && bArr3.length > 0) {
                        o0Var2.parseFrom(bArr3);
                    }
                    q0Var.f407853i.add(o0Var2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
