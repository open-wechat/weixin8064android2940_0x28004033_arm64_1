package js1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public ks1.k f283848d;

    /* renamed from: e */
    public f f283849e;

    /* renamed from: f */
    public d f283850f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f283848d, eVar.f283848d) && oy0.f.a(this.f283849e, eVar.f283849e) && oy0.f.a(this.f283850f, eVar.f283850f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ks1.k kVar = this.f283848d;
            if (kVar != null) {
                aVar.i(1, kVar.computeSize());
                this.f283848d.writeFields(aVar);
            }
            f fVar = this.f283849e;
            if (fVar != null) {
                aVar.i(2, fVar.computeSize());
                this.f283849e.writeFields(aVar);
            }
            d dVar = this.f283850f;
            if (dVar != null) {
                aVar.i(3, dVar.computeSize());
                this.f283850f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ks1.k kVar2 = this.f283848d;
            int i17 = kVar2 != null ? 0 + gl5.a.i(1, kVar2.computeSize()) : 0;
            f fVar2 = this.f283849e;
            if (fVar2 != null) {
                i17 += gl5.a.i(2, fVar2.computeSize());
            }
            d dVar2 = this.f283850f;
            return dVar2 != null ? i17 + gl5.a.i(3, dVar2.computeSize()) : i17;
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ks1.k kVar3 = new ks1.k();
                if (bArr != null && bArr.length > 0) {
                    kVar3.parseFrom(bArr);
                }
                eVar.f283848d = kVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                f fVar3 = new f();
                if (bArr2 != null && bArr2.length > 0) {
                    fVar3.parseFrom(bArr2);
                }
                eVar.f283849e = fVar3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            d dVar3 = new d();
            if (bArr3 != null && bArr3.length > 0) {
                dVar3.parseFrom(bArr3);
            }
            eVar.f283850f = dVar3;
        }
        return 0;
    }
}
