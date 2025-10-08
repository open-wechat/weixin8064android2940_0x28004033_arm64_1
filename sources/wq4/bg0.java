package wq4;

/* loaded from: classes4.dex */
public class bg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395538d;

    /* renamed from: e, reason: collision with root package name */
    public String f395539e;

    /* renamed from: f, reason: collision with root package name */
    public String f395540f;

    /* renamed from: g, reason: collision with root package name */
    public String f395541g;

    static {
        new bg0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bg0 parseFrom(byte[] bArr) {
        return (bg0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bg0)) {
            return false;
        }
        bg0 bg0Var = (bg0) fVar;
        return oy0.f.a(this.f395538d, bg0Var.f395538d) && oy0.f.a(this.f395539e, bg0Var.f395539e) && oy0.f.a(this.f395540f, bg0Var.f395540f) && oy0.f.a(this.f395541g, bg0Var.f395541g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bg0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395538d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395539e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395540f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f395541g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f395538d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f395539e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f395540f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f395541g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
            this.f395538d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f395539e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f395540f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f395541g = aVar3.k(iIntValue);
        return 0;
    }
}
