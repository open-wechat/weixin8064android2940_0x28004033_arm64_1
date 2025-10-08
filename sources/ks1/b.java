package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f293862d;

    /* renamed from: e, reason: collision with root package name */
    public r f293863e;

    /* renamed from: f, reason: collision with root package name */
    public r f293864f;

    /* renamed from: g, reason: collision with root package name */
    public String f293865g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f293862d, bVar.f293862d) && oy0.f.a(this.f293863e, bVar.f293863e) && oy0.f.a(this.f293864f, bVar.f293864f) && oy0.f.a(this.f293865g, bVar.f293865g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f293862d;
            if (str != null) {
                aVar.j(1, str);
            }
            r rVar = this.f293863e;
            if (rVar != null) {
                aVar.i(2, rVar.computeSize());
                this.f293863e.writeFields(aVar);
            }
            r rVar2 = this.f293864f;
            if (rVar2 != null) {
                aVar.i(3, rVar2.computeSize());
                this.f293864f.writeFields(aVar);
            }
            String str2 = this.f293865g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f293862d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            r rVar3 = this.f293863e;
            if (rVar3 != null) {
                iJ += gl5.a.i(2, rVar3.computeSize());
            }
            r rVar4 = this.f293864f;
            if (rVar4 != null) {
                iJ += gl5.a.i(3, rVar4.computeSize());
            }
            String str4 = this.f293865g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bVar.f293862d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                r rVar5 = new r();
                if (bArr != null && bArr.length > 0) {
                    rVar5.parseFrom(bArr);
                }
                bVar.f293863e = rVar5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            bVar.f293865g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            r rVar6 = new r();
            if (bArr2 != null && bArr2.length > 0) {
                rVar6.parseFrom(bArr2);
            }
            bVar.f293864f = rVar6;
        }
        return 0;
    }
}
