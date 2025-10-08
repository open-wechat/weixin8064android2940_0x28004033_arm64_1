package qg1;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336699d;

    /* renamed from: e, reason: collision with root package name */
    public long f336700e;

    /* renamed from: f, reason: collision with root package name */
    public int f336701f;

    /* renamed from: h, reason: collision with root package name */
    public long f336703h;

    /* renamed from: i, reason: collision with root package name */
    public int f336704i;

    /* renamed from: m, reason: collision with root package name */
    public long f336705m;

    /* renamed from: o, reason: collision with root package name */
    public int f336707o;

    /* renamed from: p, reason: collision with root package name */
    public long f336708p;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f336702g = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f336706n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f336709q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f336699d, aVar.f336699d) && oy0.f.a(Long.valueOf(this.f336700e), Long.valueOf(aVar.f336700e)) && oy0.f.a(Integer.valueOf(this.f336701f), Integer.valueOf(aVar.f336701f)) && oy0.f.a(this.f336702g, aVar.f336702g) && oy0.f.a(Long.valueOf(this.f336703h), Long.valueOf(aVar.f336703h)) && oy0.f.a(Integer.valueOf(this.f336704i), Integer.valueOf(aVar.f336704i)) && oy0.f.a(Long.valueOf(this.f336705m), Long.valueOf(aVar.f336705m)) && oy0.f.a(this.f336706n, aVar.f336706n) && oy0.f.a(Integer.valueOf(this.f336707o), Integer.valueOf(aVar.f336707o)) && oy0.f.a(Long.valueOf(this.f336708p), Long.valueOf(aVar.f336708p)) && oy0.f.a(this.f336709q, aVar.f336709q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f336709q;
        LinkedList linkedList2 = this.f336706n;
        LinkedList linkedList3 = this.f336702g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336699d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f336700e);
            aVar.e(3, this.f336701f);
            aVar.g(4, 8, linkedList3);
            aVar.h(5, this.f336703h);
            aVar.e(6, this.f336704i);
            aVar.h(7, this.f336705m);
            aVar.g(8, 8, linkedList2);
            aVar.e(9, this.f336707o);
            aVar.h(10, this.f336708p);
            aVar.g(11, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336699d;
            return (str2 != null ? gl5.a.j(1, str2) + 0 : 0) + gl5.a.h(2, this.f336700e) + gl5.a.e(3, this.f336701f) + gl5.a.g(4, 8, linkedList3) + gl5.a.h(5, this.f336703h) + gl5.a.e(6, this.f336704i) + gl5.a.h(7, this.f336705m) + gl5.a.g(8, 8, linkedList2) + gl5.a.e(9, this.f336707o) + gl5.a.h(10, this.f336708p) + gl5.a.g(11, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                aVar4.f336699d = aVar3.k(iIntValue);
                return 0;
            case 2:
                aVar4.f336700e = aVar3.i(iIntValue);
                return 0;
            case 3:
                aVar4.f336701f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    c cVar = new c();
                    if (bArr2 != null && bArr2.length > 0) {
                        cVar.parseFrom(bArr2);
                    }
                    aVar4.f336702g.add(cVar);
                }
                return 0;
            case 5:
                aVar4.f336703h = aVar3.i(iIntValue);
                return 0;
            case 6:
                aVar4.f336704i = aVar3.g(iIntValue);
                return 0;
            case 7:
                aVar4.f336705m = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    b bVar = new b();
                    if (bArr3 != null && bArr3.length > 0) {
                        bVar.parseFrom(bArr3);
                    }
                    aVar4.f336706n.add(bVar);
                }
                return 0;
            case 9:
                aVar4.f336707o = aVar3.g(iIntValue);
                return 0;
            case 10:
                aVar4.f336708p = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    b bVar2 = new b();
                    if (bArr4 != null && bArr4.length > 0) {
                        bVar2.parseFrom(bArr4);
                    }
                    aVar4.f336709q.add(bVar2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
