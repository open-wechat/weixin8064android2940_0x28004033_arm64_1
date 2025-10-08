package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394484d;

    /* renamed from: e, reason: collision with root package name */
    public int f394485e;

    /* renamed from: f, reason: collision with root package name */
    public sa0 f394486f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f394487g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f394488h;

    /* renamed from: i, reason: collision with root package name */
    public String f394489i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a63)) {
            return false;
        }
        a63 a63Var = (a63) fVar;
        return oy0.f.a(this.BaseRequest, a63Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f394484d), Integer.valueOf(a63Var.f394484d)) && oy0.f.a(Integer.valueOf(this.f394485e), Integer.valueOf(a63Var.f394485e)) && oy0.f.a(this.f394486f, a63Var.f394486f) && oy0.f.a(this.f394487g, a63Var.f394487g) && oy0.f.a(Integer.valueOf(this.f394488h), Integer.valueOf(a63Var.f394488h)) && oy0.f.a(this.f394489i, a63Var.f394489i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f394484d);
            aVar.e(3, this.f394485e);
            sa0 sa0Var = this.f394486f;
            if (sa0Var != null) {
                aVar.i(4, sa0Var.computeSize());
                this.f394486f.writeFields(aVar);
            }
            aVar.g(5, 8, this.f394487g);
            aVar.e(6, this.f394488h);
            String str = this.f394489i;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394484d) + gl5.a.e(3, this.f394485e);
            sa0 sa0Var2 = this.f394486f;
            if (sa0Var2 != null) {
                i17 += gl5.a.i(4, sa0Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, this.f394487g) + gl5.a.e(6, this.f394488h);
            String str2 = this.f394489i;
            return str2 != null ? iG + gl5.a.j(7, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394487g.clear();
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
        a63 a63Var = (a63) objArr[1];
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
                    a63Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                a63Var.f394484d = aVar3.g(iIntValue);
                return 0;
            case 3:
                a63Var.f394485e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sa0 sa0Var3 = new sa0();
                    if (bArr3 != null && bArr3.length > 0) {
                        sa0Var3.parseFrom(bArr3);
                    }
                    a63Var.f394486f = sa0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    hi0 hi0Var = new hi0();
                    if (bArr4 != null && bArr4.length > 0) {
                        hi0Var.parseFrom(bArr4);
                    }
                    a63Var.f394487g.add(hi0Var);
                }
                return 0;
            case 6:
                a63Var.f394488h = aVar3.g(iIntValue);
                return 0;
            case 7:
                a63Var.f394489i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
