package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fj0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399114d;

    /* renamed from: e, reason: collision with root package name */
    public String f399115e;

    /* renamed from: f, reason: collision with root package name */
    public int f399116f;

    /* renamed from: g, reason: collision with root package name */
    public int f399117g;

    /* renamed from: h, reason: collision with root package name */
    public String f399118h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fj0)) {
            return false;
        }
        fj0 fj0Var = (fj0) fVar;
        return oy0.f.a(this.BaseResponse, fj0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399114d), Integer.valueOf(fj0Var.f399114d)) && oy0.f.a(this.f399115e, fj0Var.f399115e) && oy0.f.a(Integer.valueOf(this.f399116f), Integer.valueOf(fj0Var.f399116f)) && oy0.f.a(Integer.valueOf(this.f399117g), Integer.valueOf(fj0Var.f399117g)) && oy0.f.a(this.f399118h, fj0Var.f399118h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f399114d);
            String str = this.f399115e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f399116f);
            aVar.e(5, this.f399117g);
            String str2 = this.f399118h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399114d);
            String str3 = this.f399115e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f399116f) + gl5.a.e(5, this.f399117g);
            String str4 = this.f399118h;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        fj0 fj0Var = (fj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    fj0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fj0Var.f399114d = aVar3.g(iIntValue);
                return 0;
            case 3:
                fj0Var.f399115e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fj0Var.f399116f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fj0Var.f399117g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fj0Var.f399118h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
