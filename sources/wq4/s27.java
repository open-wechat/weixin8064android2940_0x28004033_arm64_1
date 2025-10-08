package wq4;

/* loaded from: classes4.dex */
public class s27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f409548d;

    /* renamed from: e */
    public int f409549e;

    /* renamed from: f */
    public int f409550f;

    /* renamed from: g */
    public int f409551g;

    /* renamed from: h */
    public String f409552h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s27)) {
            return false;
        }
        s27 s27Var = (s27) fVar;
        return oy0.f.a(Integer.valueOf(this.f409548d), Integer.valueOf(s27Var.f409548d)) && oy0.f.a(Integer.valueOf(this.f409549e), Integer.valueOf(s27Var.f409549e)) && oy0.f.a(Integer.valueOf(this.f409550f), Integer.valueOf(s27Var.f409550f)) && oy0.f.a(Integer.valueOf(this.f409551g), Integer.valueOf(s27Var.f409551g)) && oy0.f.a(this.f409552h, s27Var.f409552h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409548d);
            aVar.e(2, this.f409549e);
            aVar.e(3, this.f409550f);
            aVar.e(4, this.f409551g);
            String str = this.f409552h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409548d) + 0 + gl5.a.e(2, this.f409549e) + gl5.a.e(3, this.f409550f) + gl5.a.e(4, this.f409551g);
            String str2 = this.f409552h;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        s27 s27Var = (s27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            s27Var.f409548d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            s27Var.f409549e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            s27Var.f409550f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            s27Var.f409551g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        s27Var.f409552h = aVar3.k(iIntValue);
        return 0;
    }
}
