package wq4;

/* loaded from: classes8.dex */
public class si6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f409891d;

    /* renamed from: e */
    public String f409892e;

    /* renamed from: f */
    public String f409893f;

    /* renamed from: g */
    public String f409894g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof si6)) {
            return false;
        }
        si6 si6Var = (si6) fVar;
        return oy0.f.a(Integer.valueOf(this.f409891d), Integer.valueOf(si6Var.f409891d)) && oy0.f.a(this.f409892e, si6Var.f409892e) && oy0.f.a(this.f409893f, si6Var.f409893f) && oy0.f.a(this.f409894g, si6Var.f409894g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409891d);
            String str = this.f409892e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409893f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409894g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409891d) + 0;
            String str4 = this.f409892e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f409893f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f409894g;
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
        si6 si6Var = (si6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            si6Var.f409891d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            si6Var.f409892e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            si6Var.f409893f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        si6Var.f409894g = aVar3.k(iIntValue);
        return 0;
    }
}
