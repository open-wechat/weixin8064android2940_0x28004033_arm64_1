package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t5 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final t5 f410500f = new t5();

    /* renamed from: d, reason: collision with root package name */
    public h5 f410501d;

    /* renamed from: e, reason: collision with root package name */
    public u5 f410502e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) fVar;
        return oy0.f.a(this.f410501d, t5Var.f410501d) && oy0.f.a(this.f410502e, t5Var.f410502e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h5 h5Var = this.f410501d;
            if (h5Var != null) {
                aVar.i(1, h5Var.computeSize());
                this.f410501d.writeFields(aVar);
            }
            u5 u5Var = this.f410502e;
            if (u5Var != null) {
                aVar.i(2, u5Var.computeSize());
                this.f410502e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            h5 h5Var2 = this.f410501d;
            int i17 = h5Var2 != null ? 0 + gl5.a.i(1, h5Var2.computeSize()) : 0;
            u5 u5Var2 = this.f410502e;
            return u5Var2 != null ? i17 + gl5.a.i(2, u5Var2.computeSize()) : i17;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                h5 h5Var3 = new h5();
                if (bArr != null && bArr.length > 0) {
                    h5Var3.parseFrom(bArr);
                }
                this.f410501d = h5Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            u5 u5Var3 = new u5();
            if (bArr2 != null && bArr2.length > 0) {
                u5Var3.parseFrom(bArr2);
            }
            this.f410502e = u5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t5) super.parseFrom(bArr);
    }
}
