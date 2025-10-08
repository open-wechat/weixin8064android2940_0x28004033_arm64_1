package gf5;

/* loaded from: classes2.dex */
public class w20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245707d;

    /* renamed from: e, reason: collision with root package name */
    public String f245708e;

    /* renamed from: f, reason: collision with root package name */
    public int f245709f;

    /* renamed from: g, reason: collision with root package name */
    public int f245710g;

    /* renamed from: h, reason: collision with root package name */
    public int f245711h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f245712i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245713m = new boolean[7];

    static {
        new w20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w20 parseFrom(byte[] bArr) {
        return (w20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w20)) {
            return false;
        }
        w20 w20Var = (w20) fVar;
        return oy0.f.a(this.f245707d, w20Var.f245707d) && oy0.f.a(this.f245708e, w20Var.f245708e) && oy0.f.a(Integer.valueOf(this.f245709f), Integer.valueOf(w20Var.f245709f)) && oy0.f.a(Integer.valueOf(this.f245710g), Integer.valueOf(w20Var.f245710g)) && oy0.f.a(Integer.valueOf(this.f245711h), Integer.valueOf(w20Var.f245711h)) && oy0.f.a(Boolean.valueOf(this.f245712i), Boolean.valueOf(w20Var.f245712i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f245713m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245707d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f245708e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245709f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245710g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245711h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f245712i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245707d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f245708e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f245709f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f245710g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f245711h);
            }
            return zArr[6] ? iE + gl5.a.a(6, this.f245712i) : iE;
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
        switch (iIntValue) {
            case 1:
                this.f245707d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245708e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245709f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245710g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245711h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245712i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
