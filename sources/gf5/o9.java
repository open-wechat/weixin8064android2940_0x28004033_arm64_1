package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public f9 f242961d;

    /* renamed from: e, reason: collision with root package name */
    public String f242962e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242963f = new boolean[3];

    static {
        new o9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o9 parseFrom(byte[] bArr) {
        return (o9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o9)) {
            return false;
        }
        o9 o9Var = (o9) fVar;
        return oy0.f.a(this.f242961d, o9Var.f242961d) && oy0.f.a(this.f242962e, o9Var.f242962e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242963f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f9 f9Var = this.f242961d;
            if (f9Var != null && zArr[1]) {
                aVar.i(1, f9Var.computeSize());
                this.f242961d.writeFields(aVar);
            }
            String str = this.f242962e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            f9 f9Var2 = this.f242961d;
            if (f9Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, f9Var2.computeSize());
            }
            String str2 = this.f242962e;
            return (str2 == null || !zArr[2]) ? i17 : i17 + gl5.a.j(2, str2);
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.f242962e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            f9 f9Var3 = new f9();
            if (bArr != null && bArr.length > 0) {
                f9Var3.parseFrom(bArr);
            }
            this.f242961d = f9Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
