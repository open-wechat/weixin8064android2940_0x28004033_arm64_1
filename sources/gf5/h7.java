package gf5;

/* loaded from: classes4.dex */
public class h7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public i7 f240577d = i7.EmoticonTabItemType_Unknown;

    /* renamed from: e, reason: collision with root package name */
    public String f240578e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f240579f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f240580g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f240581h = "";

    static {
        new h7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h7 parseFrom(byte[] bArr) {
        return (h7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h7)) {
            return false;
        }
        h7 h7Var = (h7) fVar;
        return oy0.f.a(this.f240577d, h7Var.f240577d) && oy0.f.a(this.f240578e, h7Var.f240578e) && oy0.f.a(this.f240579f, h7Var.f240579f) && oy0.f.a(this.f240580g, h7Var.f240580g) && oy0.f.a(this.f240581h, h7Var.f240581h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i7 i7Var = this.f240577d;
            if (i7Var != null) {
                aVar.e(1, i7Var.f240907d);
            }
            String str = this.f240578e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f240579f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f240580g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f240581h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            i7 i7Var2 = this.f240577d;
            int iE = i7Var2 != null ? 0 + gl5.a.e(1, i7Var2.f240907d) : 0;
            String str5 = this.f240578e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f240579f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f240580g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f240581h;
            return str8 != null ? iE + gl5.a.j(5, str8) : iE;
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
            int iG = aVar3.g(iIntValue);
            this.f240577d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? null : i7.EmoticonTabItemType_Search : i7.EmoticonTabItemType_Store : i7.EmoticonTabItemType_Emoticon : i7.EmoticonTabItemType_QQEmoji : i7.EmoticonTabItemType_Unknown;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240578e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f240579f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f240580g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f240581h = aVar3.k(iIntValue);
        return 0;
    }
}
