package qg1;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336725d;

    /* renamed from: e, reason: collision with root package name */
    public long f336726e;

    /* renamed from: f, reason: collision with root package name */
    public int f336727f;

    /* renamed from: g, reason: collision with root package name */
    public long f336728g;

    /* renamed from: i, reason: collision with root package name */
    public int f336730i;

    /* renamed from: m, reason: collision with root package name */
    public long f336731m;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f336729h = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f336732n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f336725d, cVar.f336725d) && oy0.f.a(Long.valueOf(this.f336726e), Long.valueOf(cVar.f336726e)) && oy0.f.a(Integer.valueOf(this.f336727f), Integer.valueOf(cVar.f336727f)) && oy0.f.a(Long.valueOf(this.f336728g), Long.valueOf(cVar.f336728g)) && oy0.f.a(this.f336729h, cVar.f336729h) && oy0.f.a(Integer.valueOf(this.f336730i), Integer.valueOf(cVar.f336730i)) && oy0.f.a(Long.valueOf(this.f336731m), Long.valueOf(cVar.f336731m)) && oy0.f.a(this.f336732n, cVar.f336732n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f336732n;
        LinkedList linkedList2 = this.f336729h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336725d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336726e);
            aVar.e(3, this.f336727f);
            aVar.h(4, this.f336728g);
            aVar.g(5, 8, linkedList2);
            aVar.e(6, this.f336730i);
            aVar.h(7, this.f336731m);
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336725d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f336726e) + gl5.a.e(3, this.f336727f) + gl5.a.h(4, this.f336728g) + gl5.a.g(5, 8, linkedList2) + gl5.a.e(6, this.f336730i) + gl5.a.h(7, this.f336731m) + gl5.a.g(8, 8, linkedList);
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f336725d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cVar.f336726e = aVar3.i(iIntValue);
                return 0;
            case 3:
                cVar.f336727f = aVar3.g(iIntValue);
                return 0;
            case 4:
                cVar.f336728g = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    b bVar = new b();
                    if (bArr2 != null && bArr2.length > 0) {
                        bVar.parseFrom(bArr2);
                    }
                    cVar.f336729h.add(bVar);
                }
                return 0;
            case 6:
                cVar.f336730i = aVar3.g(iIntValue);
                return 0;
            case 7:
                cVar.f336731m = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    b bVar2 = new b();
                    if (bArr3 != null && bArr3.length > 0) {
                        bVar2.parseFrom(bArr3);
                    }
                    cVar.f336732n.add(bVar2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
