package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class be extends df5 {

    /* renamed from: f, reason: collision with root package name */
    public String f395476f;

    /* renamed from: g, reason: collision with root package name */
    public long f395477g;

    /* renamed from: h, reason: collision with root package name */
    public int f395478h;

    /* renamed from: i, reason: collision with root package name */
    public int f395479i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f395474d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f395475e = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f395480m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof be)) {
            return false;
        }
        be beVar = (be) fVar;
        return oy0.f.a(this.BaseRequest, beVar.BaseRequest) && oy0.f.a(this.f395474d, beVar.f395474d) && oy0.f.a(this.f395475e, beVar.f395475e) && oy0.f.a(this.f395476f, beVar.f395476f) && oy0.f.a(Long.valueOf(this.f395477g), Long.valueOf(beVar.f395477g)) && oy0.f.a(Integer.valueOf(this.f395478h), Integer.valueOf(beVar.f395478h)) && oy0.f.a(Integer.valueOf(this.f395479i), Integer.valueOf(beVar.f395479i)) && oy0.f.a(this.f395480m, beVar.f395480m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395474d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.g(3, 8, this.f395475e);
            String str = this.f395476f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.h(5, this.f395477g);
            aVar.e(6, this.f395478h);
            aVar.e(7, this.f395479i);
            aVar.g(8, 8, this.f395480m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.g(3, 8, this.f395475e);
            String str2 = this.f395476f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.h(5, this.f395477g) + gl5.a.e(6, this.f395478h) + gl5.a.e(7, this.f395479i) + gl5.a.g(8, 8, this.f395480m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f395475e.clear();
            this.f395480m.clear();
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
        be beVar = (be) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    beVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                beVar.f395474d.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ye5 ye5Var = new ye5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ye5Var.parseFrom(bArr3);
                    }
                    beVar.f395475e.add(ye5Var);
                }
                return 0;
            case 4:
                beVar.f395476f = aVar3.k(iIntValue);
                return 0;
            case 5:
                beVar.f395477g = aVar3.i(iIntValue);
                return 0;
            case 6:
                beVar.f395478h = aVar3.g(iIntValue);
                return 0;
            case 7:
                beVar.f395479i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    uz uzVar = new uz();
                    if (bArr4 != null && bArr4.length > 0) {
                        uzVar.parseFrom(bArr4);
                    }
                    beVar.f395480m.add(uzVar);
                }
                return 0;
            default:
                return -1;
        }
    }
}
