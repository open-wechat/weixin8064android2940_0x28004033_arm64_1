package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ed extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sh f239636d;

    /* renamed from: e, reason: collision with root package name */
    public String f239637e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239638f = new boolean[3];

    static {
        new ed();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ed parseFrom(byte[] bArr) {
        return (ed) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ed)) {
            return false;
        }
        ed edVar = (ed) fVar;
        return oy0.f.a(this.f239636d, edVar.f239636d) && oy0.f.a(this.f239637e, edVar.f239637e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ed();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239638f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sh shVar = this.f239636d;
            if (shVar != null && zArr[1]) {
                aVar.i(1, shVar.computeSize());
                this.f239636d.writeFields(aVar);
            }
            String str = this.f239637e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            sh shVar2 = this.f239636d;
            if (shVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, shVar2.computeSize());
            }
            String str2 = this.f239637e;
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
            this.f239637e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            sh shVar3 = new sh();
            if (bArr != null && bArr.length > 0) {
                shVar3.parseFrom(bArr);
            }
            this.f239636d = shVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
