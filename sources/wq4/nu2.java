package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nu2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public q84 f406016d;

    /* renamed from: e */
    public String f406017e;

    /* renamed from: f */
    public int f406018f;

    /* renamed from: g */
    public int f406019g;

    /* renamed from: h */
    public boolean f406020h;

    /* renamed from: i */
    public String f406021i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nu2)) {
            return false;
        }
        nu2 nu2Var = (nu2) fVar;
        return oy0.f.a(this.f406016d, nu2Var.f406016d) && oy0.f.a(this.f406017e, nu2Var.f406017e) && oy0.f.a(Integer.valueOf(this.f406018f), Integer.valueOf(nu2Var.f406018f)) && oy0.f.a(Integer.valueOf(this.f406019g), Integer.valueOf(nu2Var.f406019g)) && oy0.f.a(Boolean.valueOf(this.f406020h), Boolean.valueOf(nu2Var.f406020h)) && oy0.f.a(this.f406021i, nu2Var.f406021i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q84 q84Var = this.f406016d;
            if (q84Var != null) {
                aVar.i(1, q84Var.computeSize());
                this.f406016d.writeFields(aVar);
            }
            String str = this.f406017e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f406018f);
            aVar.e(4, this.f406019g);
            aVar.a(5, this.f406020h);
            String str2 = this.f406021i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            q84 q84Var2 = this.f406016d;
            int i17 = q84Var2 != null ? 0 + gl5.a.i(1, q84Var2.computeSize()) : 0;
            String str3 = this.f406017e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f406018f) + gl5.a.e(4, this.f406019g) + gl5.a.a(5, this.f406020h);
            String str4 = this.f406021i;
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
        nu2 nu2Var = (nu2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    q84 q84Var3 = new q84();
                    if (bArr != null && bArr.length > 0) {
                        q84Var3.parseFrom(bArr);
                    }
                    nu2Var.f406016d = q84Var3;
                }
                return 0;
            case 2:
                nu2Var.f406017e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nu2Var.f406018f = aVar3.g(iIntValue);
                return 0;
            case 4:
                nu2Var.f406019g = aVar3.g(iIntValue);
                return 0;
            case 5:
                nu2Var.f406020h = aVar3.c(iIntValue);
                return 0;
            case 6:
                nu2Var.f406021i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
