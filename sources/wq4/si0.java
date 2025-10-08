package wq4;

/* loaded from: classes9.dex */
public class si0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409879d;

    /* renamed from: e, reason: collision with root package name */
    public String f409880e;

    /* renamed from: f, reason: collision with root package name */
    public String f409881f;

    /* renamed from: g, reason: collision with root package name */
    public String f409882g;

    static {
        new si0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public si0 parseFrom(byte[] bArr) {
        return (si0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof si0)) {
            return false;
        }
        si0 si0Var = (si0) fVar;
        return oy0.f.a(Integer.valueOf(this.f409879d), Integer.valueOf(si0Var.f409879d)) && oy0.f.a(this.f409880e, si0Var.f409880e) && oy0.f.a(this.f409881f, si0Var.f409881f) && oy0.f.a(this.f409882g, si0Var.f409882g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new si0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409879d);
            String str = this.f409880e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409881f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409882g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409879d) + 0;
            String str4 = this.f409880e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f409881f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f409882g;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f409879d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f409880e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f409881f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f409882g = aVar3.k(iIntValue);
        return 0;
    }
}
