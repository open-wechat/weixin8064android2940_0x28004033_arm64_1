package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sc0 f243989d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243990e;

    /* renamed from: f, reason: collision with root package name */
    public String f243991f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243992g = new boolean[4];

    static {
        new rc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rc0)) {
            return false;
        }
        rc0 rc0Var = (rc0) fVar;
        return oy0.f.a(this.f243989d, rc0Var.f243989d) && oy0.f.a(this.f243990e, rc0Var.f243990e) && oy0.f.a(this.f243991f, rc0Var.f243991f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243992g;
        int iB = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sc0 sc0Var = this.f243989d;
            if (sc0Var != null && zArr[1]) {
                aVar.i(1, sc0Var.computeSize());
                this.f243989d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f243990e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str = this.f243991f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            sc0 sc0Var2 = this.f243989d;
            if (sc0Var2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, sc0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f243990e;
            if (gVar2 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar2);
            }
            String str2 = this.f243991f;
            return (str2 == null || !zArr[3]) ? iB : iB + gl5.a.j(3, str2);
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
            if (iIntValue == 2) {
                this.f243990e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f243991f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            sc0 sc0Var3 = new sc0();
            if (bArr != null && bArr.length > 0) {
                sc0Var3.parseFrom(bArr);
            }
            this.f243989d = sc0Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (rc0) super.parseFrom(bArr);
    }
}
