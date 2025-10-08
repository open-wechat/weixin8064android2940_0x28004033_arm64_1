package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f60 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f398812d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f398813e;

    /* renamed from: f, reason: collision with root package name */
    public int f398814f;

    /* renamed from: g, reason: collision with root package name */
    public int f398815g;

    /* renamed from: h, reason: collision with root package name */
    public String f398816h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f60)) {
            return false;
        }
        f60 f60Var = (f60) fVar;
        return oy0.f.a(this.BaseResponse, f60Var.BaseResponse) && oy0.f.a(this.f398812d, f60Var.f398812d) && oy0.f.a(Integer.valueOf(this.f398813e), Integer.valueOf(f60Var.f398813e)) && oy0.f.a(Integer.valueOf(this.f398814f), Integer.valueOf(f60Var.f398814f)) && oy0.f.a(Integer.valueOf(this.f398815g), Integer.valueOf(f60Var.f398815g)) && oy0.f.a(this.f398816h, f60Var.f398816h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398812d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f398813e);
            aVar.e(4, this.f398814f);
            aVar.e(5, this.f398815g);
            String str = this.f398816h;
            if (str != null) {
                aVar.j(6, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f398813e) + gl5.a.e(4, this.f398814f) + gl5.a.e(5, this.f398815g);
            String str2 = this.f398816h;
            return str2 != null ? i17 + gl5.a.j(6, str2) : i17;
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
        f60 f60Var = (f60) objArr[1];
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
                    f60Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    yq yqVar = new yq();
                    if (bArr3 != null && bArr3.length > 0) {
                        yqVar.parseFrom(bArr3);
                    }
                    f60Var.f398812d.add(yqVar);
                }
                return 0;
            case 3:
                f60Var.f398813e = aVar3.g(iIntValue);
                return 0;
            case 4:
                f60Var.f398814f = aVar3.g(iIntValue);
                return 0;
            case 5:
                f60Var.f398815g = aVar3.g(iIntValue);
                return 0;
            case 6:
                f60Var.f398816h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
