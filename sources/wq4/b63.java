package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b63 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395331d;

    /* renamed from: e, reason: collision with root package name */
    public int f395332e;

    /* renamed from: f, reason: collision with root package name */
    public int f395333f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f395334g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f395335h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f395336i;

    /* renamed from: m, reason: collision with root package name */
    public String f395337m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b63)) {
            return false;
        }
        b63 b63Var = (b63) fVar;
        return oy0.f.a(this.BaseResponse, b63Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395331d), Integer.valueOf(b63Var.f395331d)) && oy0.f.a(Integer.valueOf(this.f395332e), Integer.valueOf(b63Var.f395332e)) && oy0.f.a(Integer.valueOf(this.f395333f), Integer.valueOf(b63Var.f395333f)) && oy0.f.a(this.f395334g, b63Var.f395334g) && oy0.f.a(this.f395335h, b63Var.f395335h) && oy0.f.a(Integer.valueOf(this.f395336i), Integer.valueOf(b63Var.f395336i)) && oy0.f.a(this.f395337m, b63Var.f395337m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395335h;
        LinkedList linkedList2 = this.f395334g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395331d);
            aVar.e(3, this.f395332e);
            aVar.e(4, this.f395333f);
            aVar.g(5, 2, linkedList2);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f395336i);
            String str = this.f395337m;
            if (str != null) {
                aVar.j(8, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395331d) + gl5.a.e(3, this.f395332e) + gl5.a.e(4, this.f395333f) + gl5.a.g(5, 2, linkedList2) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f395336i);
            String str2 = this.f395337m;
            return str2 != null ? i17 + gl5.a.j(8, str2) : i17;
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
        b63 b63Var = (b63) objArr[1];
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
                    b63Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                b63Var.f395331d = aVar3.g(iIntValue);
                return 0;
            case 3:
                b63Var.f395332e = aVar3.g(iIntValue);
                return 0;
            case 4:
                b63Var.f395333f = aVar3.g(iIntValue);
                return 0;
            case 5:
                b63Var.f395334g.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hi0 hi0Var = new hi0();
                    if (bArr3 != null && bArr3.length > 0) {
                        hi0Var.parseFrom(bArr3);
                    }
                    b63Var.f395335h.add(hi0Var);
                }
                return 0;
            case 7:
                b63Var.f395336i = aVar3.g(iIntValue);
                return 0;
            case 8:
                b63Var.f395337m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
