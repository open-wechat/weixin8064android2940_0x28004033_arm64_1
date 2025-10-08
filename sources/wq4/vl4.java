package wq4;

/* loaded from: classes8.dex */
public class vl4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f412615d;

    /* renamed from: e */
    public String f412616e;

    /* renamed from: f */
    public String f412617f;

    /* renamed from: g */
    public String f412618g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vl4)) {
            return false;
        }
        vl4 vl4Var = (vl4) fVar;
        return oy0.f.a(Integer.valueOf(this.f412615d), Integer.valueOf(vl4Var.f412615d)) && oy0.f.a(this.f412616e, vl4Var.f412616e) && oy0.f.a(this.f412617f, vl4Var.f412617f) && oy0.f.a(this.f412618g, vl4Var.f412618g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412615d);
            String str = this.f412616e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412617f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412618g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412615d) + 0;
            String str4 = this.f412616e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f412617f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f412618g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        vl4 vl4Var = (vl4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vl4Var.f412615d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vl4Var.f412616e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vl4Var.f412617f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        vl4Var.f412618g = aVar3.k(iIntValue);
        return 0;
    }
}
