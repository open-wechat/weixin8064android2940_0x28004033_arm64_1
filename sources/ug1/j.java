package ug1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f372795d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f372796e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f372797f;

    /* renamed from: g, reason: collision with root package name */
    public String f372798g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f372795d, jVar.f372795d) && oy0.f.a(this.f372796e, jVar.f372796e) && oy0.f.a(Boolean.valueOf(this.f372797f), Boolean.valueOf(jVar.f372797f)) && oy0.f.a(this.f372798g, jVar.f372798g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f372796e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f372795d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f372797f);
            String str2 = this.f372798g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f372795d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f372797f);
            String str4 = this.f372798g;
            return str4 != null ? iJ + gl5.a.j(4, str4) : iJ;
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jVar.f372795d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                jVar.f372797f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            jVar.f372798g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            i iVar = new i();
            if (bArr2 != null && bArr2.length > 0) {
                iVar.parseFrom(bArr2);
            }
            jVar.f372796e.add(iVar);
        }
        return 0;
    }
}
