package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244791d;

    /* renamed from: e, reason: collision with root package name */
    public xw f244792e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244793f = new boolean[3];

    static {
        new tw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tw parseFrom(byte[] bArr) {
        return (tw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tw)) {
            return false;
        }
        tw twVar = (tw) fVar;
        return oy0.f.a(this.f244791d, twVar.f244791d) && oy0.f.a(this.f244792e, twVar.f244792e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244793f;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244791d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            xw xwVar = this.f244792e;
            if (xwVar != null && zArr[2]) {
                aVar.i(2, xwVar.computeSize());
                this.f244792e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244791d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            xw xwVar2 = this.f244792e;
            return (xwVar2 == null || !zArr[2]) ? iJ : iJ + gl5.a.i(2, xwVar2.computeSize());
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
            this.f244791d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xw xwVar3 = new xw();
            if (bArr != null && bArr.length > 0) {
                xwVar3.parseFrom(bArr);
            }
            this.f244792e = xwVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
