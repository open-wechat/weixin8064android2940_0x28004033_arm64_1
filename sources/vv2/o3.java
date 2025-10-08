package vv2;

/* loaded from: classes8.dex */
public class o3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f386651d;

    /* renamed from: e */
    public int f386652e;

    /* renamed from: f */
    public String f386653f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) fVar;
        return oy0.f.a(Integer.valueOf(this.f386651d), Integer.valueOf(o3Var.f386651d)) && oy0.f.a(Integer.valueOf(this.f386652e), Integer.valueOf(o3Var.f386652e)) && oy0.f.a(this.f386653f, o3Var.f386653f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386651d);
            aVar.e(2, this.f386652e);
            String str = this.f386653f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386651d) + 0 + gl5.a.e(2, this.f386652e);
            String str2 = this.f386653f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        o3 o3Var = (o3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o3Var.f386651d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o3Var.f386652e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        o3Var.f386653f = aVar3.k(iIntValue);
        return 0;
    }
}
