package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sh f245526d;

    /* renamed from: e, reason: collision with root package name */
    public f9 f245527e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245528f = new boolean[3];

    static {
        new vi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vi parseFrom(byte[] bArr) {
        return (vi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vi)) {
            return false;
        }
        vi viVar = (vi) fVar;
        return oy0.f.a(this.f245526d, viVar.f245526d) && oy0.f.a(this.f245527e, viVar.f245527e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245528f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sh shVar = this.f245526d;
            if (shVar != null && zArr[1]) {
                aVar.i(1, shVar.computeSize());
                this.f245526d.writeFields(aVar);
            }
            f9 f9Var = this.f245527e;
            if (f9Var != null && zArr[2]) {
                aVar.i(2, f9Var.computeSize());
                this.f245527e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            sh shVar2 = this.f245526d;
            if (shVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, shVar2.computeSize());
            }
            f9 f9Var2 = this.f245527e;
            return (f9Var2 == null || !zArr[2]) ? i17 : i17 + gl5.a.i(2, f9Var2.computeSize());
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
                sh shVar3 = new sh();
                if (bArr != null && bArr.length > 0) {
                    shVar3.parseFrom(bArr);
                }
                this.f245526d = shVar3;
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
            f9 f9Var3 = new f9();
            if (bArr2 != null && bArr2.length > 0) {
                f9Var3.parseFrom(bArr2);
            }
            this.f245527e = f9Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
