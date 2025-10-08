package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239568d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239569e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239570f = new boolean[3];

    static {
        new e8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e8 parseFrom(byte[] bArr) {
        return (e8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e8)) {
            return false;
        }
        e8 e8Var = (e8) fVar;
        return oy0.f.a(this.f239568d, e8Var.f239568d) && oy0.f.a(this.f239569e, e8Var.f239569e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239569e;
        LinkedList linkedList2 = this.f239568d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
        boolean[] zArr = this.f239570f;
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                d8 d8Var = new d8();
                if (bArr != null && bArr.length > 0) {
                    d8Var.parseFrom(bArr);
                }
                linkedList2.add(d8Var);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            tk tkVar = new tk();
            if (bArr2 != null && bArr2.length > 0) {
                tkVar.parseFrom(bArr2);
            }
            linkedList.add(tkVar);
        }
        zArr[2] = true;
        return 0;
    }
}
