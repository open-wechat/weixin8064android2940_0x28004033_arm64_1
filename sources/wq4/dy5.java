package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dy5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397763d;

    /* renamed from: e, reason: collision with root package name */
    public int f397764e;

    /* renamed from: f, reason: collision with root package name */
    public String f397765f;

    /* renamed from: g, reason: collision with root package name */
    public bv5 f397766g;

    /* renamed from: h, reason: collision with root package name */
    public int f397767h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f397768i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public long f397769m;

    /* renamed from: n, reason: collision with root package name */
    public int f397770n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dy5)) {
            return false;
        }
        dy5 dy5Var = (dy5) fVar;
        return oy0.f.a(this.BaseResponse, dy5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397763d), Integer.valueOf(dy5Var.f397763d)) && oy0.f.a(Integer.valueOf(this.f397764e), Integer.valueOf(dy5Var.f397764e)) && oy0.f.a(this.f397765f, dy5Var.f397765f) && oy0.f.a(this.f397766g, dy5Var.f397766g) && oy0.f.a(Integer.valueOf(this.f397767h), Integer.valueOf(dy5Var.f397767h)) && oy0.f.a(this.f397768i, dy5Var.f397768i) && oy0.f.a(Long.valueOf(this.f397769m), Long.valueOf(dy5Var.f397769m)) && oy0.f.a(Integer.valueOf(this.f397770n), Integer.valueOf(dy5Var.f397770n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397768i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f397763d);
            aVar.e(3, this.f397764e);
            String str = this.f397765f;
            if (str != null) {
                aVar.j(4, str);
            }
            bv5 bv5Var = this.f397766g;
            if (bv5Var != null) {
                aVar.i(5, bv5Var.computeSize());
                this.f397766g.writeFields(aVar);
            }
            aVar.e(6, this.f397767h);
            aVar.g(7, 8, linkedList);
            aVar.h(8, this.f397769m);
            aVar.e(9, this.f397770n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397763d) + gl5.a.e(3, this.f397764e);
            String str2 = this.f397765f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            bv5 bv5Var2 = this.f397766g;
            if (bv5Var2 != null) {
                i17 += gl5.a.i(5, bv5Var2.computeSize());
            }
            return i17 + gl5.a.e(6, this.f397767h) + gl5.a.g(7, 8, linkedList) + gl5.a.h(8, this.f397769m) + gl5.a.e(9, this.f397770n);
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
        dy5 dy5Var = (dy5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    dy5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                dy5Var.f397763d = aVar3.g(iIntValue);
                return 0;
            case 3:
                dy5Var.f397764e = aVar3.g(iIntValue);
                return 0;
            case 4:
                dy5Var.f397765f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    bv5 bv5Var3 = new bv5();
                    if (bArr3 != null && bArr3.length > 0) {
                        bv5Var3.parseFrom(bArr3);
                    }
                    dy5Var.f397766g = bv5Var3;
                }
                return 0;
            case 6:
                dy5Var.f397767h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    bv5 bv5Var4 = new bv5();
                    if (bArr4 != null && bArr4.length > 0) {
                        bv5Var4.parseFrom(bArr4);
                    }
                    dy5Var.f397768i.add(bv5Var4);
                }
                return 0;
            case 8:
                dy5Var.f397769m = aVar3.i(iIntValue);
                return 0;
            case 9:
                dy5Var.f397770n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
