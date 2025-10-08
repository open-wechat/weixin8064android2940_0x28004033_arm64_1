package wq4;

/* loaded from: classes2.dex */
public class f5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f398777d;

    /* renamed from: e */
    public int f398778e;

    /* renamed from: f */
    public long f398779f;

    /* renamed from: g */
    public String f398780g;

    /* renamed from: h */
    public String f398781h;

    static {
        new f5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public f5 parseFrom(byte[] bArr) {
        return (f5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) fVar;
        return oy0.f.a(Integer.valueOf(this.f398777d), Integer.valueOf(f5Var.f398777d)) && oy0.f.a(Integer.valueOf(this.f398778e), Integer.valueOf(f5Var.f398778e)) && oy0.f.a(Long.valueOf(this.f398779f), Long.valueOf(f5Var.f398779f)) && oy0.f.a(this.f398780g, f5Var.f398780g) && oy0.f.a(this.f398781h, f5Var.f398781h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398777d);
            aVar.e(2, this.f398778e);
            aVar.h(3, this.f398779f);
            String str = this.f398780g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f398781h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398777d) + 0 + gl5.a.e(2, this.f398778e) + gl5.a.h(3, this.f398779f);
            String str3 = this.f398780g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f398781h;
            return str4 != null ? iE + gl5.a.j(5, str4) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f398777d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f398778e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f398779f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f398780g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f398781h = aVar3.k(iIntValue);
        return 0;
    }
}
