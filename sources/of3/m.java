package of3;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f319356d;

    /* renamed from: e */
    public String f319357e;

    /* renamed from: f */
    public LinkedList f319358f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.f319356d, mVar.f319356d) && oy0.f.a(this.f319357e, mVar.f319357e) && oy0.f.a(this.f319358f, mVar.f319358f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319356d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f319357e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, this.f319358f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f319356d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f319357e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, this.f319358f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f319358f.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mVar.f319356d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mVar.f319357e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            h hVar = new h();
            if (bArr2 != null && bArr2.length > 0) {
                hVar.parseFrom(bArr2);
            }
            mVar.f319358f.add(hVar);
        }
        return 0;
    }
}
