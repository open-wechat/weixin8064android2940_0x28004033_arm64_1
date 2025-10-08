package qg1;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f336854d;

    /* renamed from: e, reason: collision with root package name */
    public int f336855e;

    /* renamed from: f, reason: collision with root package name */
    public int f336856f;

    /* renamed from: g, reason: collision with root package name */
    public int f336857g;

    /* renamed from: h, reason: collision with root package name */
    public long f336858h;

    /* renamed from: i, reason: collision with root package name */
    public long f336859i;

    /* renamed from: m, reason: collision with root package name */
    public long f336860m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f336861n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f336862o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(this.f336854d, uVar.f336854d) && oy0.f.a(Integer.valueOf(this.f336855e), Integer.valueOf(uVar.f336855e)) && oy0.f.a(Integer.valueOf(this.f336856f), Integer.valueOf(uVar.f336856f)) && oy0.f.a(Integer.valueOf(this.f336857g), Integer.valueOf(uVar.f336857g)) && oy0.f.a(Long.valueOf(this.f336858h), Long.valueOf(uVar.f336858h)) && oy0.f.a(Long.valueOf(this.f336859i), Long.valueOf(uVar.f336859i)) && oy0.f.a(Long.valueOf(this.f336860m), Long.valueOf(uVar.f336860m)) && oy0.f.a(this.f336861n, uVar.f336861n) && oy0.f.a(this.f336862o, uVar.f336862o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f336862o;
        LinkedList linkedList2 = this.f336861n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f336854d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f336855e);
            aVar.e(3, this.f336856f);
            aVar.e(4, this.f336857g);
            aVar.h(5, this.f336858h);
            aVar.h(6, this.f336859i);
            aVar.h(7, this.f336860m);
            aVar.g(8, 8, linkedList2);
            aVar.g(9, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f336854d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f336855e) + gl5.a.e(3, this.f336856f) + gl5.a.e(4, this.f336857g) + gl5.a.h(5, this.f336858h) + gl5.a.h(6, this.f336859i) + gl5.a.h(7, this.f336860m) + gl5.a.g(8, 8, linkedList2) + gl5.a.g(9, 8, linkedList);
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
        u uVar = (u) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uVar.f336854d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uVar.f336855e = aVar3.g(iIntValue);
                return 0;
            case 3:
                uVar.f336856f = aVar3.g(iIntValue);
                return 0;
            case 4:
                uVar.f336857g = aVar3.g(iIntValue);
                return 0;
            case 5:
                uVar.f336858h = aVar3.i(iIntValue);
                return 0;
            case 6:
                uVar.f336859i = aVar3.i(iIntValue);
                return 0;
            case 7:
                uVar.f336860m = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    w wVar = new w();
                    if (bArr2 != null && bArr2.length > 0) {
                        wVar.parseFrom(bArr2);
                    }
                    uVar.f336861n.add(wVar);
                }
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    w wVar2 = new w();
                    if (bArr3 != null && bArr3.length > 0) {
                        wVar2.parseFrom(bArr3);
                    }
                    uVar.f336862o.add(wVar2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
