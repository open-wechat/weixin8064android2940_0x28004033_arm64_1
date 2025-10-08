package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y76 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f414982d;

    /* renamed from: e, reason: collision with root package name */
    public int f414983e;

    /* renamed from: f, reason: collision with root package name */
    public String f414984f;

    /* renamed from: g, reason: collision with root package name */
    public int f414985g;

    /* renamed from: h, reason: collision with root package name */
    public int f414986h;

    /* renamed from: i, reason: collision with root package name */
    public String f414987i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y76)) {
            return false;
        }
        y76 y76Var = (y76) fVar;
        return oy0.f.a(this.BaseResponse, y76Var.BaseResponse) && oy0.f.a(this.f414982d, y76Var.f414982d) && oy0.f.a(Integer.valueOf(this.f414983e), Integer.valueOf(y76Var.f414983e)) && oy0.f.a(this.f414984f, y76Var.f414984f) && oy0.f.a(Integer.valueOf(this.f414985g), Integer.valueOf(y76Var.f414985g)) && oy0.f.a(Integer.valueOf(this.f414986h), Integer.valueOf(y76Var.f414986h)) && oy0.f.a(this.f414987i, y76Var.f414987i);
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
            nh5 nh5Var = this.f414982d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f414982d.writeFields(aVar);
            }
            aVar.e(3, this.f414983e);
            String str = this.f414984f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f414985g);
            aVar.e(6, this.f414986h);
            String str2 = this.f414987i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f414982d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f414983e);
            String str3 = this.f414984f;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iE2 = iE + gl5.a.e(5, this.f414985g) + gl5.a.e(6, this.f414986h);
            String str4 = this.f414987i;
            return str4 != null ? iE2 + gl5.a.j(7, str4) : iE2;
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
        y76 y76Var = (y76) objArr[1];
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
                    y76Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    y76Var.f414982d = nh5Var3;
                }
                return 0;
            case 3:
                y76Var.f414983e = aVar3.g(iIntValue);
                return 0;
            case 4:
                y76Var.f414984f = aVar3.k(iIntValue);
                return 0;
            case 5:
                y76Var.f414985g = aVar3.g(iIntValue);
                return 0;
            case 6:
                y76Var.f414986h = aVar3.g(iIntValue);
                return 0;
            case 7:
                y76Var.f414987i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
