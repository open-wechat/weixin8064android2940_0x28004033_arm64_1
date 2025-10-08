package wq4;

/* loaded from: classes4.dex */
public class pu3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407647d;

    /* renamed from: e, reason: collision with root package name */
    public String f407648e;

    /* renamed from: f, reason: collision with root package name */
    public String f407649f;

    /* renamed from: g, reason: collision with root package name */
    public String f407650g;

    /* renamed from: h, reason: collision with root package name */
    public int f407651h;

    static {
        new pu3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pu3 parseFrom(byte[] bArr) {
        return (pu3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pu3)) {
            return false;
        }
        pu3 pu3Var = (pu3) fVar;
        return oy0.f.a(this.f407647d, pu3Var.f407647d) && oy0.f.a(this.f407648e, pu3Var.f407648e) && oy0.f.a(this.f407649f, pu3Var.f407649f) && oy0.f.a(this.f407650g, pu3Var.f407650g) && oy0.f.a(Integer.valueOf(this.f407651h), Integer.valueOf(pu3Var.f407651h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pu3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407647d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407648e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407649f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407650g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f407651h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407647d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f407648e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f407649f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f407650g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f407651h);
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
            this.f407647d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f407648e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f407649f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f407650g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f407651h = aVar3.g(iIntValue);
        return 0;
    }
}
