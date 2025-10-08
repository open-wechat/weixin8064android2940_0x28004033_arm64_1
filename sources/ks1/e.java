package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f293894d;

    /* renamed from: f, reason: collision with root package name */
    public String f293896f;

    /* renamed from: g, reason: collision with root package name */
    public String f293897g;

    /* renamed from: i, reason: collision with root package name */
    public n f293899i;

    /* renamed from: m, reason: collision with root package name */
    public f f293900m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f293895e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f293898h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f293894d, eVar.f293894d) && oy0.f.a(this.f293895e, eVar.f293895e) && oy0.f.a(this.f293896f, eVar.f293896f) && oy0.f.a(this.f293897g, eVar.f293897g) && oy0.f.a(this.f293898h, eVar.f293898h) && oy0.f.a(this.f293899i, eVar.f293899i) && oy0.f.a(this.f293900m, eVar.f293900m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f293898h;
        LinkedList linkedList2 = this.f293895e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f293894d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList2);
            String str2 = this.f293896f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f293897g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.g(5, 1, linkedList);
            n nVar = this.f293899i;
            if (nVar != null) {
                aVar.i(6, nVar.computeSize());
                this.f293899i.writeFields(aVar);
            }
            f fVar = this.f293900m;
            if (fVar != null) {
                aVar.i(7, fVar.computeSize());
                this.f293900m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f293894d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 1, linkedList2);
            String str5 = this.f293896f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f293897g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            int iG = iJ + gl5.a.g(5, 1, linkedList);
            n nVar2 = this.f293899i;
            if (nVar2 != null) {
                iG += gl5.a.i(6, nVar2.computeSize());
            }
            f fVar2 = this.f293900m;
            return fVar2 != null ? iG + gl5.a.i(7, fVar2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                eVar.f293894d = aVar3.k(iIntValue);
                return 0;
            case 2:
                eVar.f293895e.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                eVar.f293896f = aVar3.k(iIntValue);
                return 0;
            case 4:
                eVar.f293897g = aVar3.k(iIntValue);
                return 0;
            case 5:
                eVar.f293898h.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    n nVar3 = new n();
                    if (bArr2 != null && bArr2.length > 0) {
                        nVar3.parseFrom(bArr2);
                    }
                    eVar.f293899i = nVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f fVar3 = new f();
                    if (bArr3 != null && bArr3.length > 0) {
                        fVar3.parseFrom(bArr3);
                    }
                    eVar.f293900m = fVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
