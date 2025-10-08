package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401376d;

    /* renamed from: e, reason: collision with root package name */
    public k66 f401377e;

    /* renamed from: f, reason: collision with root package name */
    public String f401378f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f401379g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f401380h;

    /* renamed from: i, reason: collision with root package name */
    public long f401381i;

    /* renamed from: m, reason: collision with root package name */
    public l66 f401382m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i66)) {
            return false;
        }
        i66 i66Var = (i66) fVar;
        return oy0.f.a(this.f401376d, i66Var.f401376d) && oy0.f.a(this.f401377e, i66Var.f401377e) && oy0.f.a(this.f401378f, i66Var.f401378f) && oy0.f.a(this.f401379g, i66Var.f401379g) && oy0.f.a(this.f401380h, i66Var.f401380h) && oy0.f.a(Long.valueOf(this.f401381i), Long.valueOf(i66Var.f401381i)) && oy0.f.a(this.f401382m, i66Var.f401382m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401379g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401376d;
            if (str != null) {
                aVar.j(1, str);
            }
            k66 k66Var = this.f401377e;
            if (k66Var != null) {
                aVar.i(2, k66Var.computeSize());
                this.f401377e.writeFields(aVar);
            }
            String str2 = this.f401378f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList);
            String str3 = this.f401380h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f401381i);
            l66 l66Var = this.f401382m;
            if (l66Var != null) {
                aVar.i(7, l66Var.computeSize());
                this.f401382m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f401376d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            k66 k66Var2 = this.f401377e;
            if (k66Var2 != null) {
                iJ += gl5.a.i(2, k66Var2.computeSize());
            }
            String str5 = this.f401378f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            int iG = iJ + gl5.a.g(4, 8, linkedList);
            String str6 = this.f401380h;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            int iH = iG + gl5.a.h(6, this.f401381i);
            l66 l66Var2 = this.f401382m;
            return l66Var2 != null ? iH + gl5.a.i(7, l66Var2.computeSize()) : iH;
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
        i66 i66Var = (i66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i66Var.f401376d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    k66 k66Var3 = new k66();
                    if (bArr2 != null && bArr2.length > 0) {
                        k66Var3.parseFrom(bArr2);
                    }
                    i66Var.f401377e = k66Var3;
                }
                return 0;
            case 3:
                i66Var.f401378f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    j66 j66Var = new j66();
                    if (bArr3 != null && bArr3.length > 0) {
                        j66Var.parseFrom(bArr3);
                    }
                    i66Var.f401379g.add(j66Var);
                }
                return 0;
            case 5:
                i66Var.f401380h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i66Var.f401381i = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    l66 l66Var3 = new l66();
                    if (bArr4 != null && bArr4.length > 0) {
                        l66Var3.parseFrom(bArr4);
                    }
                    i66Var.f401382m = l66Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
