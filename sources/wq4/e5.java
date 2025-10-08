package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public b5 f397929d;

    /* renamed from: e */
    public LinkedList f397930e = new LinkedList();

    /* renamed from: f */
    public String f397931f;

    static {
        new e5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public e5 parseFrom(byte[] bArr) {
        return (e5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) fVar;
        return oy0.f.a(this.f397929d, e5Var.f397929d) && oy0.f.a(this.f397930e, e5Var.f397930e) && oy0.f.a(this.f397931f, e5Var.f397931f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b5 b5Var = this.f397929d;
            if (b5Var != null) {
                aVar.i(1, b5Var.computeSize());
                this.f397929d.writeFields(aVar);
            }
            aVar.g(2, 8, this.f397930e);
            String str = this.f397931f;
            if (str != null) {
                aVar.j(6, str);
            }
            return 0;
        }
        if (i16 == 1) {
            b5 b5Var2 = this.f397929d;
            int i17 = (b5Var2 != null ? 0 + gl5.a.i(1, b5Var2.computeSize()) : 0) + gl5.a.g(2, 8, this.f397930e);
            String str2 = this.f397931f;
            return str2 != null ? i17 + gl5.a.j(6, str2) : i17;
        }
        if (i16 == 2) {
            this.f397930e.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                b5 b5Var3 = new b5();
                if (bArr != null && bArr.length > 0) {
                    b5Var3.parseFrom(bArr);
                }
                this.f397929d = b5Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 6) {
                return -1;
            }
            this.f397931f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            d5 d5Var = new d5();
            if (bArr2 != null && bArr2.length > 0) {
                d5Var.parseFrom(bArr2);
            }
            this.f397930e.add(d5Var);
        }
        return 0;
    }
}
