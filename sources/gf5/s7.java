package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public jx f244184d;

    /* renamed from: f, reason: collision with root package name */
    public int f244186f;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f244185e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244187g = new boolean[4];

    static {
        new s7();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s7)) {
            return false;
        }
        s7 s7Var = (s7) fVar;
        return oy0.f.a(this.f244184d, s7Var.f244184d) && oy0.f.a(this.f244185e, s7Var.f244185e) && oy0.f.a(Integer.valueOf(this.f244186f), Integer.valueOf(s7Var.f244186f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244187g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jx jxVar = this.f244184d;
            if (jxVar != null && zArr[1]) {
                aVar.i(1, jxVar.computeSize());
                this.f244184d.writeFields(aVar);
            }
            aVar.g(2, 8, this.f244185e);
            if (zArr[3]) {
                aVar.e(3, this.f244186f);
            }
            return 0;
        }
        if (i16 == 1) {
            jx jxVar2 = this.f244184d;
            if (jxVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jxVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, this.f244185e);
            return zArr[3] ? iG + gl5.a.e(3, this.f244186f) : iG;
        }
        if (i16 == 2) {
            this.f244185e.clear();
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
                jx jxVar3 = new jx();
                if (bArr != null && bArr.length > 0) {
                    jxVar3.parseFrom(bArr);
                }
                this.f244184d = jxVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f244186f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            kb0 kb0Var = new kb0();
            if (bArr2 != null && bArr2.length > 0) {
                kb0Var.parseFrom(bArr2);
            }
            this.f244185e.add(kb0Var);
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s7) super.parseFrom(bArr);
    }
}
