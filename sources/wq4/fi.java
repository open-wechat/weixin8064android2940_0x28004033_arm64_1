package wq4;

/* loaded from: classes11.dex */
public class fi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399087d;

    /* renamed from: e, reason: collision with root package name */
    public int f399088e;

    /* renamed from: f, reason: collision with root package name */
    public int f399089f;

    /* renamed from: g, reason: collision with root package name */
    public String f399090g;

    /* renamed from: h, reason: collision with root package name */
    public String f399091h;

    /* renamed from: i, reason: collision with root package name */
    public String f399092i;

    /* renamed from: m, reason: collision with root package name */
    public String f399093m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fi)) {
            return false;
        }
        fi fiVar = (fi) fVar;
        return oy0.f.a(Integer.valueOf(this.f399087d), Integer.valueOf(fiVar.f399087d)) && oy0.f.a(Integer.valueOf(this.f399088e), Integer.valueOf(fiVar.f399088e)) && oy0.f.a(Integer.valueOf(this.f399089f), Integer.valueOf(fiVar.f399089f)) && oy0.f.a(this.f399090g, fiVar.f399090g) && oy0.f.a(this.f399091h, fiVar.f399091h) && oy0.f.a(this.f399092i, fiVar.f399092i) && oy0.f.a(this.f399093m, fiVar.f399093m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399087d);
            aVar.e(2, this.f399088e);
            aVar.e(3, this.f399089f);
            String str = this.f399090g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f399091h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f399092i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f399093m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399087d) + 0 + gl5.a.e(2, this.f399088e) + gl5.a.e(3, this.f399089f);
            String str5 = this.f399090g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f399091h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            String str7 = this.f399092i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f399093m;
            return str8 != null ? iE + gl5.a.j(7, str8) : iE;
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
        fi fiVar = (fi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fiVar.f399087d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fiVar.f399088e = aVar3.g(iIntValue);
                return 0;
            case 3:
                fiVar.f399089f = aVar3.g(iIntValue);
                return 0;
            case 4:
                fiVar.f399090g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fiVar.f399091h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fiVar.f399092i = aVar3.k(iIntValue);
                return 0;
            case 7:
                fiVar.f399093m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
