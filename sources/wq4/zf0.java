package wq4;

/* loaded from: classes8.dex */
public class zf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415965d;

    /* renamed from: e, reason: collision with root package name */
    public String f415966e;

    /* renamed from: f, reason: collision with root package name */
    public int f415967f;

    /* renamed from: g, reason: collision with root package name */
    public String f415968g;

    static {
        new zf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zf0 parseFrom(byte[] bArr) {
        return (zf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zf0)) {
            return false;
        }
        zf0 zf0Var = (zf0) fVar;
        return oy0.f.a(this.f415965d, zf0Var.f415965d) && oy0.f.a(this.f415966e, zf0Var.f415966e) && oy0.f.a(Integer.valueOf(this.f415967f), Integer.valueOf(zf0Var.f415967f)) && oy0.f.a(this.f415968g, zf0Var.f415968g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415965d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f415966e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f415967f);
            String str3 = this.f415968g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f415965d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f415966e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f415967f);
            String str6 = this.f415968g;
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
            this.f415965d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f415966e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f415967f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f415968g = aVar3.k(iIntValue);
        return 0;
    }
}
