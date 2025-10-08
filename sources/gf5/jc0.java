package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f241298d;

    /* renamed from: e */
    public int f241299e;

    /* renamed from: f */
    public ab0 f241300f;

    /* renamed from: g */
    public final boolean[] f241301g = new boolean[4];

    static {
        new jc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jc0)) {
            return false;
        }
        jc0 jc0Var = (jc0) fVar;
        return oy0.f.a(this.f241298d, jc0Var.f241298d) && oy0.f.a(Integer.valueOf(this.f241299e), Integer.valueOf(jc0Var.f241299e)) && oy0.f.a(this.f241300f, jc0Var.f241300f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241301g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241298d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241299e);
            }
            ab0 ab0Var = this.f241300f;
            if (ab0Var != null && zArr[3]) {
                aVar.i(3, ab0Var.computeSize());
                this.f241300f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241298d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241299e);
            }
            ab0 ab0Var2 = this.f241300f;
            return (ab0Var2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, ab0Var2.computeSize());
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
            this.f241298d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241299e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ab0 ab0Var3 = new ab0();
            if (bArr != null && bArr.length > 0) {
                ab0Var3.parseFrom(bArr);
            }
            this.f241300f = ab0Var3;
        }
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (jc0) super.parseFrom(bArr);
    }
}
