package com.tencent.mm.flutter.plugin.proto;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f63958d;

    /* renamed from: e, reason: collision with root package name */
    public String f63959e;

    /* renamed from: f, reason: collision with root package name */
    public String f63960f;

    /* renamed from: g, reason: collision with root package name */
    public String f63961g;

    /* renamed from: h, reason: collision with root package name */
    public String f63962h;

    /* renamed from: i, reason: collision with root package name */
    public String f63963i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Integer.valueOf(this.f63958d), Integer.valueOf(cVar.f63958d)) && oy0.f.a(this.f63959e, cVar.f63959e) && oy0.f.a(this.f63960f, cVar.f63960f) && oy0.f.a(this.f63961g, cVar.f63961g) && oy0.f.a(this.f63962h, cVar.f63962h) && oy0.f.a(this.f63963i, cVar.f63963i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f63958d);
            String str = this.f63959e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f63960f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f63961g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f63962h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f63963i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f63958d) + 0;
            String str6 = this.f63959e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f63960f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f63961g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f63962h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f63963i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f63958d = aVar3.g(iIntValue);
                return 0;
            case 2:
                cVar.f63959e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cVar.f63960f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cVar.f63961g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cVar.f63962h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cVar.f63963i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
