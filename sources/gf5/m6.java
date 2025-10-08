package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l6 f242223d;

    /* renamed from: e, reason: collision with root package name */
    public l6 f242224e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242225f = new boolean[3];

    static {
        new m6();
    }

    public l6 b() {
        return this.f242225f[2] ? this.f242224e : new l6();
    }

    public l6 c() {
        return this.f242225f[1] ? this.f242223d : new l6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) fVar;
        return oy0.f.a(this.f242223d, m6Var.f242223d) && oy0.f.a(this.f242224e, m6Var.f242224e);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public m6 parseFrom(byte[] bArr) {
        return (m6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242225f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l6 l6Var = this.f242223d;
            if (l6Var != null && zArr[1]) {
                aVar.i(1, l6Var.computeSize());
                this.f242223d.writeFields(aVar);
            }
            l6 l6Var2 = this.f242224e;
            if (l6Var2 != null && zArr[2]) {
                aVar.i(2, l6Var2.computeSize());
                this.f242224e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            l6 l6Var3 = this.f242223d;
            if (l6Var3 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, l6Var3.computeSize());
            }
            l6 l6Var4 = this.f242224e;
            return (l6Var4 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, l6Var4.computeSize());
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
                l6 l6Var5 = new l6();
                if (bArr != null && bArr.length > 0) {
                    l6Var5.parseFrom(bArr);
                }
                this.f242223d = l6Var5;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            l6 l6Var6 = new l6();
            if (bArr2 != null && bArr2.length > 0) {
                l6Var6.parseFrom(bArr2);
            }
            this.f242224e = l6Var6;
        }
        zArr[2] = true;
        return 0;
    }
}
