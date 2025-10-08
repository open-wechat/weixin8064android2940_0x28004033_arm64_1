package if5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f269855d = "";

    /* renamed from: e, reason: collision with root package name */
    public d f269856e = d.f269823f;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f269857f = new LinkedList();

    static {
        new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f269855d, kVar.f269855d) && oy0.f.a(this.f269856e, kVar.f269856e) && oy0.f.a(this.f269857f, kVar.f269857f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f269857f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f269855d;
            if (str != null) {
                aVar.j(1, str);
            }
            d dVar = this.f269856e;
            if (dVar != null) {
                aVar.i(2, dVar.computeSize());
                this.f269856e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f269855d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            d dVar2 = this.f269856e;
            if (dVar2 != null) {
                iJ += gl5.a.i(2, dVar2.computeSize());
            }
            return iJ + gl5.a.g(3, 8, linkedList);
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
            this.f269855d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                d dVar3 = new d();
                if (bArr != null && bArr.length > 0) {
                    dVar3.parseFrom(bArr);
                }
                this.f269856e = dVar3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            d dVar4 = new d();
            if (bArr2 != null && bArr2.length > 0) {
                dVar4.parseFrom(bArr2);
            }
            linkedList.add(dVar4);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k) super.parseFrom(bArr);
    }
}
