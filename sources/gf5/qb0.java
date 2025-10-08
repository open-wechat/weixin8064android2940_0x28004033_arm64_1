package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class qb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public t00 f243655d;

    /* renamed from: e, reason: collision with root package name */
    public kb0 f243656e;

    /* renamed from: f, reason: collision with root package name */
    public String f243657f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243658g = new boolean[4];

    static {
        new qb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qb0 parseFrom(byte[] bArr) {
        return (qb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qb0)) {
            return false;
        }
        qb0 qb0Var = (qb0) fVar;
        return oy0.f.a(this.f243655d, qb0Var.f243655d) && oy0.f.a(this.f243656e, qb0Var.f243656e) && oy0.f.a(this.f243657f, qb0Var.f243657f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243658g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t00 t00Var = this.f243655d;
            if (t00Var != null && zArr[1]) {
                aVar.i(1, t00Var.computeSize());
                this.f243655d.writeFields(aVar);
            }
            kb0 kb0Var = this.f243656e;
            if (kb0Var != null && zArr[2]) {
                aVar.i(2, kb0Var.computeSize());
                this.f243656e.writeFields(aVar);
            }
            String str = this.f243657f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            t00 t00Var2 = this.f243655d;
            if (t00Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, t00Var2.computeSize());
            }
            kb0 kb0Var2 = this.f243656e;
            if (kb0Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, kb0Var2.computeSize());
            }
            String str2 = this.f243657f;
            return (str2 == null || !zArr[3]) ? i17 : i17 + gl5.a.j(3, str2);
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
                t00 t00Var3 = new t00();
                if (bArr != null && bArr.length > 0) {
                    t00Var3.parseFrom(bArr);
                }
                this.f243655d = t00Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f243657f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            kb0 kb0Var3 = new kb0();
            if (bArr2 != null && bArr2.length > 0) {
                kb0Var3.parseFrom(bArr2);
            }
            this.f243656e = kb0Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
