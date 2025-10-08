package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ih f402364d;

    /* renamed from: e, reason: collision with root package name */
    public int f402365e;

    /* renamed from: f, reason: collision with root package name */
    public String f402366f;

    /* renamed from: g, reason: collision with root package name */
    public String f402367g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f402368h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jh)) {
            return false;
        }
        jh jhVar = (jh) fVar;
        return oy0.f.a(this.f402364d, jhVar.f402364d) && oy0.f.a(Integer.valueOf(this.f402365e), Integer.valueOf(jhVar.f402365e)) && oy0.f.a(this.f402366f, jhVar.f402366f) && oy0.f.a(this.f402367g, jhVar.f402367g) && oy0.f.a(this.f402368h, jhVar.f402368h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402368h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ih ihVar = this.f402364d;
            if (ihVar != null) {
                aVar.i(1, ihVar.computeSize());
                this.f402364d.writeFields(aVar);
            }
            aVar.e(2, this.f402365e);
            String str = this.f402366f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402367g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            ih ihVar2 = this.f402364d;
            int i17 = (ihVar2 != null ? 0 + gl5.a.i(1, ihVar2.computeSize()) : 0) + gl5.a.e(2, this.f402365e);
            String str3 = this.f402366f;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f402367g;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        jh jhVar = (jh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                ih ihVar3 = new ih();
                if (bArr2 != null && bArr2.length > 0) {
                    ihVar3.parseFrom(bArr2);
                }
                jhVar.f402364d = ihVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            jhVar.f402365e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jhVar.f402366f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            jhVar.f402367g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ih ihVar4 = new ih();
            if (bArr3 != null && bArr3.length > 0) {
                ihVar4.parseFrom(bArr3);
            }
            jhVar.f402368h.add(ihVar4);
        }
        return 0;
    }
}
