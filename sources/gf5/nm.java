package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public uo f242797d;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f242799f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f242798e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242800g = new boolean[4];

    static {
        new nm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nm parseFrom(byte[] bArr) {
        return (nm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) fVar;
        return oy0.f.a(this.f242797d, nmVar.f242797d) && oy0.f.a(this.f242798e, nmVar.f242798e) && oy0.f.a(this.f242799f, nmVar.f242799f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242798e;
        boolean[] zArr = this.f242800g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            uo uoVar = this.f242797d;
            if (uoVar != null && zArr[1]) {
                aVar.i(1, uoVar.computeSize());
                this.f242797d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f242799f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            uo uoVar2 = this.f242797d;
            if (uoVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, uoVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f242799f;
            return (gVar2 == null || !zArr[3]) ? iG : iG + gl5.a.b(3, gVar2);
        }
        if (i16 == 2) {
            linkedList.clear();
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
                uo uoVar3 = new uo();
                if (bArr != null && bArr.length > 0) {
                    uoVar3.parseFrom(bArr);
                }
                this.f242797d = uoVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f242799f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            uo uoVar4 = new uo();
            if (bArr2 != null && bArr2.length > 0) {
                uoVar4.parseFrom(bArr2);
            }
            linkedList.add(uoVar4);
        }
        zArr[2] = true;
        return 0;
    }
}
