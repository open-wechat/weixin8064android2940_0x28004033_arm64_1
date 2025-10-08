package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397168d;

    /* renamed from: e, reason: collision with root package name */
    public int f397169e;

    /* renamed from: h, reason: collision with root package name */
    public int f397172h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f397170f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f397171g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f397173i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d63)) {
            return false;
        }
        d63 d63Var = (d63) fVar;
        return oy0.f.a(this.BaseResponse, d63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397168d), Integer.valueOf(d63Var.f397168d)) && oy0.f.a(Integer.valueOf(this.f397169e), Integer.valueOf(d63Var.f397169e)) && oy0.f.a(this.f397170f, d63Var.f397170f) && oy0.f.a(this.f397171g, d63Var.f397171g) && oy0.f.a(Integer.valueOf(this.f397172h), Integer.valueOf(d63Var.f397172h)) && oy0.f.a(this.f397173i, d63Var.f397173i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397173i;
        LinkedList linkedList2 = this.f397171g;
        LinkedList linkedList3 = this.f397170f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f397168d);
            aVar.e(3, this.f397169e);
            aVar.g(4, 2, linkedList3);
            aVar.g(5, 8, linkedList2);
            aVar.e(6, this.f397172h);
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397168d) + gl5.a.e(3, this.f397169e) + gl5.a.g(4, 2, linkedList3) + gl5.a.g(5, 8, linkedList2) + gl5.a.e(6, this.f397172h) + gl5.a.g(7, 8, linkedList);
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
        d63 d63Var = (d63) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    d63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                d63Var.f397168d = aVar3.g(iIntValue);
                return 0;
            case 3:
                d63Var.f397169e = aVar3.g(iIntValue);
                return 0;
            case 4:
                d63Var.f397170f.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    li0 li0Var = new li0();
                    if (bArr3 != null && bArr3.length > 0) {
                        li0Var.parseFrom(bArr3);
                    }
                    d63Var.f397171g.add(li0Var);
                }
                return 0;
            case 6:
                d63Var.f397172h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    b8 b8Var = new b8();
                    if (bArr4 != null && bArr4.length > 0) {
                        b8Var.parseFrom(bArr4);
                    }
                    d63Var.f397173i.add(b8Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
