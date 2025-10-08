package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ea extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f398061d;

    /* renamed from: e */
    public String f398062e;

    /* renamed from: f */
    public String f398063f;

    /* renamed from: g */
    public String f398064g;

    /* renamed from: h */
    public fa f398065h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ea)) {
            return false;
        }
        ea eaVar = (ea) fVar;
        return oy0.f.a(this.f398061d, eaVar.f398061d) && oy0.f.a(this.f398062e, eaVar.f398062e) && oy0.f.a(this.f398063f, eaVar.f398063f) && oy0.f.a(this.f398064g, eaVar.f398064g) && oy0.f.a(this.f398065h, eaVar.f398065h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398061d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398062e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398063f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398064g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            fa faVar = this.f398065h;
            if (faVar != null) {
                aVar.i(5, faVar.computeSize());
                this.f398065h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398061d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398062e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398063f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f398064g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            fa faVar2 = this.f398065h;
            return faVar2 != null ? iJ + gl5.a.i(5, faVar2.computeSize()) : iJ;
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
        ea eaVar = (ea) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eaVar.f398061d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            eaVar.f398062e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            eaVar.f398063f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            eaVar.f398064g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fa faVar3 = new fa();
            if (bArr != null && bArr.length > 0) {
                faVar3.parseFrom(bArr);
            }
            eaVar.f398065h = faVar3;
        }
        return 0;
    }
}
