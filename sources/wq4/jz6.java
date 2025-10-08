package wq4;

/* loaded from: classes2.dex */
public class jz6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402779d;

    /* renamed from: e, reason: collision with root package name */
    public String f402780e;

    /* renamed from: f, reason: collision with root package name */
    public String f402781f;

    /* renamed from: g, reason: collision with root package name */
    public int f402782g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jz6)) {
            return false;
        }
        jz6 jz6Var = (jz6) fVar;
        return oy0.f.a(this.f402779d, jz6Var.f402779d) && oy0.f.a(this.f402780e, jz6Var.f402780e) && oy0.f.a(this.f402781f, jz6Var.f402781f) && oy0.f.a(Integer.valueOf(this.f402782g), Integer.valueOf(jz6Var.f402782g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402779d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402780e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f402781f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f402782g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f402779d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f402780e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f402781f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f402782g);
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
        jz6 jz6Var = (jz6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jz6Var.f402779d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            jz6Var.f402780e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            jz6Var.f402781f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        jz6Var.f402782g = aVar3.g(iIntValue);
        return 0;
    }
}
