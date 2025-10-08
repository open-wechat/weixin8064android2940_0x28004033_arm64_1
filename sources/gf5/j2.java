package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c2 f241173d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f241174e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241175f = new boolean[4];

    static {
        new j2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j2 parseFrom(byte[] bArr) {
        return (j2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) fVar;
        return oy0.f.a(this.f241173d, j2Var.f241173d) && oy0.f.a(this.f241174e, j2Var.f241174e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241175f;
        LinkedList linkedList = this.f241174e;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c2 c2Var = this.f241173d;
            if (c2Var != null && zArr[2]) {
                aVar.i(2, c2Var.computeSize());
                this.f241173d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            c2 c2Var2 = this.f241173d;
            if (c2Var2 != null && zArr[2]) {
                i17 = 0 + gl5.a.i(2, c2Var2.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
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
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                c2 c2Var3 = new c2();
                if (bArr != null && bArr.length > 0) {
                    c2Var3.parseFrom(bArr);
                }
                this.f241173d = c2Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            a2 a2Var = new a2();
            if (bArr2 != null && bArr2.length > 0) {
                a2Var.parseFrom(bArr2);
            }
            linkedList.add(a2Var);
        }
        zArr[3] = true;
        return 0;
    }
}
