package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ac0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yc0 f238270d;

    /* renamed from: e, reason: collision with root package name */
    public String f238271e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238272f = new boolean[3];

    static {
        new ac0();
    }

    public yc0 b() {
        return this.f238272f[1] ? this.f238270d : new yc0();
    }

    public String c() {
        return this.f238272f[2] ? this.f238271e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac0)) {
            return false;
        }
        ac0 ac0Var = (ac0) fVar;
        return oy0.f.a(this.f238270d, ac0Var.f238270d) && oy0.f.a(this.f238271e, ac0Var.f238271e);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ac0 parseFrom(byte[] bArr) {
        return (ac0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ac0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238272f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yc0 yc0Var = this.f238270d;
            if (yc0Var != null && zArr[1]) {
                aVar.i(1, yc0Var.computeSize());
                this.f238270d.writeFields(aVar);
            }
            String str = this.f238271e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            yc0 yc0Var2 = this.f238270d;
            if (yc0Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, yc0Var2.computeSize());
            }
            String str2 = this.f238271e;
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
            this.f238271e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            yc0 yc0Var3 = new yc0();
            if (bArr != null && bArr.length > 0) {
                yc0Var3.parseFrom(bArr);
            }
            this.f238270d = yc0Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
