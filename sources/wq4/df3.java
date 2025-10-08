package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class df3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397338d;

    /* renamed from: f, reason: collision with root package name */
    public int f397340f;

    /* renamed from: g, reason: collision with root package name */
    public int f397341g;

    /* renamed from: i, reason: collision with root package name */
    public int f397343i;

    /* renamed from: n, reason: collision with root package name */
    public rj3 f397345n;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397339e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f397342h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f397344m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof df3)) {
            return false;
        }
        df3 df3Var = (df3) fVar;
        return oy0.f.a(this.BaseResponse, df3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397338d), Integer.valueOf(df3Var.f397338d)) && oy0.f.a(this.f397339e, df3Var.f397339e) && oy0.f.a(Integer.valueOf(this.f397340f), Integer.valueOf(df3Var.f397340f)) && oy0.f.a(Integer.valueOf(this.f397341g), Integer.valueOf(df3Var.f397341g)) && oy0.f.a(this.f397342h, df3Var.f397342h) && oy0.f.a(Integer.valueOf(this.f397343i), Integer.valueOf(df3Var.f397343i)) && oy0.f.a(this.f397344m, df3Var.f397344m) && oy0.f.a(this.f397345n, df3Var.f397345n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397344m;
        LinkedList linkedList2 = this.f397342h;
        LinkedList linkedList3 = this.f397339e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f397338d);
            aVar.g(3, 8, linkedList3);
            aVar.e(4, this.f397340f);
            aVar.e(5, this.f397341g);
            aVar.g(6, 8, linkedList2);
            aVar.e(7, this.f397343i);
            aVar.g(8, 8, linkedList);
            rj3 rj3Var = this.f397345n;
            if (rj3Var != null) {
                aVar.i(9, rj3Var.computeSize());
                this.f397345n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397338d) + gl5.a.g(3, 8, linkedList3) + gl5.a.e(4, this.f397340f) + gl5.a.e(5, this.f397341g) + gl5.a.g(6, 8, linkedList2) + gl5.a.e(7, this.f397343i) + gl5.a.g(8, 8, linkedList);
            rj3 rj3Var2 = this.f397345n;
            return rj3Var2 != null ? i17 + gl5.a.i(9, rj3Var2.computeSize()) : i17;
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
        df3 df3Var = (df3) objArr[1];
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
                    df3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                df3Var.f397338d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    s65 s65Var = new s65();
                    if (bArr3 != null && bArr3.length > 0) {
                        s65Var.parseFrom(bArr3);
                    }
                    df3Var.f397339e.add(s65Var);
                }
                return 0;
            case 4:
                df3Var.f397340f = aVar3.g(iIntValue);
                return 0;
            case 5:
                df3Var.f397341g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    l2 l2Var = new l2();
                    if (bArr4 != null && bArr4.length > 0) {
                        l2Var.parseFrom(bArr4);
                    }
                    df3Var.f397342h.add(l2Var);
                }
                return 0;
            case 7:
                df3Var.f397343i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    uj3 uj3Var = new uj3();
                    if (bArr5 != null && bArr5.length > 0) {
                        uj3Var.parseFrom(bArr5);
                    }
                    df3Var.f397344m.add(uj3Var);
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    rj3 rj3Var3 = new rj3();
                    if (bArr6 != null && bArr6.length > 0) {
                        rj3Var3.parseFrom(bArr6);
                    }
                    df3Var.f397345n = rj3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
