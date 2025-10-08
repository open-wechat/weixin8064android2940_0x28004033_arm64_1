package of3;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f319351d;

    /* renamed from: e, reason: collision with root package name */
    public int f319352e;

    /* renamed from: f, reason: collision with root package name */
    public String f319353f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f319354g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f319355h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f319351d, lVar.f319351d) && oy0.f.a(Integer.valueOf(this.f319352e), Integer.valueOf(lVar.f319352e)) && oy0.f.a(this.f319353f, lVar.f319353f) && oy0.f.a(this.f319354g, lVar.f319354g) && oy0.f.a(Integer.valueOf(this.f319355h), Integer.valueOf(lVar.f319355h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319351d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f319352e);
            String str2 = this.f319353f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, this.f319354g);
            aVar.e(5, this.f319355h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f319351d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f319352e);
            String str4 = this.f319353f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.g(4, 8, this.f319354g) + gl5.a.e(5, this.f319355h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f319354g.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lVar.f319351d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lVar.f319352e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lVar.f319353f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            lVar.f319355h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            e eVar = new e();
            if (bArr2 != null && bArr2.length > 0) {
                eVar.parseFrom(bArr2);
            }
            lVar.f319354g.add(eVar);
        }
        return 0;
    }
}
