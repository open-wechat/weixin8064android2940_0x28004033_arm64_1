package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final p f243194g = new p();

    /* renamed from: d */
    public pr f243195d;

    /* renamed from: e */
    public String f243196e;

    /* renamed from: f */
    public final boolean[] f243197f = new boolean[3];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f243195d, pVar.f243195d) && oy0.f.a(this.f243196e, pVar.f243196e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243197f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pr prVar = this.f243195d;
            if (prVar != null && zArr[1]) {
                aVar.i(1, prVar.computeSize());
                this.f243195d.writeFields(aVar);
            }
            String str = this.f243196e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            pr prVar2 = this.f243195d;
            if (prVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, prVar2.computeSize());
            }
            String str2 = this.f243196e;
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
            this.f243196e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            pr prVar3 = new pr();
            if (bArr != null && bArr.length > 0) {
                prVar3.parseFrom(bArr);
            }
            this.f243195d = prVar3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (p) super.parseFrom(bArr);
    }
}
