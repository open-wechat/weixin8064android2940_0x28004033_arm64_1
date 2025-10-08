package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class lz4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404525d;

    /* renamed from: f, reason: collision with root package name */
    public String f404527f;

    /* renamed from: g, reason: collision with root package name */
    public int f404528g;

    /* renamed from: h, reason: collision with root package name */
    public String f404529h;

    /* renamed from: m, reason: collision with root package name */
    public int f404531m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404526e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f404530i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lz4)) {
            return false;
        }
        lz4 lz4Var = (lz4) fVar;
        return oy0.f.a(this.BaseResponse, lz4Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404525d), Integer.valueOf(lz4Var.f404525d)) && oy0.f.a(this.f404526e, lz4Var.f404526e) && oy0.f.a(this.f404527f, lz4Var.f404527f) && oy0.f.a(Integer.valueOf(this.f404528g), Integer.valueOf(lz4Var.f404528g)) && oy0.f.a(this.f404529h, lz4Var.f404529h) && oy0.f.a(this.f404530i, lz4Var.f404530i) && oy0.f.a(Integer.valueOf(this.f404531m), Integer.valueOf(lz4Var.f404531m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404530i;
        LinkedList linkedList2 = this.f404526e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404525d);
            aVar.g(3, 8, linkedList2);
            String str = this.f404527f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f404528g);
            String str2 = this.f404529h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            aVar.e(8, this.f404531m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404525d) + gl5.a.g(3, 8, linkedList2);
            String str3 = this.f404527f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f404528g);
            String str4 = this.f404529h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.g(7, 8, linkedList) + gl5.a.e(8, this.f404531m);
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
        lz4 lz4Var = (lz4) objArr[1];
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
                    lz4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                lz4Var.f404525d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    gi0 gi0Var = new gi0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gi0Var.parseFrom(bArr3);
                    }
                    lz4Var.f404526e.add(gi0Var);
                }
                return 0;
            case 4:
                lz4Var.f404527f = aVar3.k(iIntValue);
                return 0;
            case 5:
                lz4Var.f404528g = aVar3.g(iIntValue);
                return 0;
            case 6:
                lz4Var.f404529h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    n1 n1Var = new n1();
                    if (bArr4 != null && bArr4.length > 0) {
                        n1Var.parseFrom(bArr4);
                    }
                    lz4Var.f404530i.add(n1Var);
                }
                return 0;
            case 8:
                lz4Var.f404531m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
