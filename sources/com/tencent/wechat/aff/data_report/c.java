package com.tencent.wechat.aff.data_report;

import com.tencent.mm.protobuf.f;

/* loaded from: classes9.dex */
public class c extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f202682d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f202683e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f202684f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f202685g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f202686h = 0;

    /* renamed from: i, reason: collision with root package name */
    public a f202687i = a.DEFAULT;

    /* renamed from: m, reason: collision with root package name */
    public String f202688m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f202689n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f202690o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f202691p = false;

    /* renamed from: q, reason: collision with root package name */
    public String f202692q = "";

    static {
        new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f202682d, cVar.f202682d) && oy0.f.a(Integer.valueOf(this.f202683e), Integer.valueOf(cVar.f202683e)) && oy0.f.a(Integer.valueOf(this.f202684f), Integer.valueOf(cVar.f202684f)) && oy0.f.a(Integer.valueOf(this.f202685g), Integer.valueOf(cVar.f202685g)) && oy0.f.a(Long.valueOf(this.f202686h), Long.valueOf(cVar.f202686h)) && oy0.f.a(this.f202687i, cVar.f202687i) && oy0.f.a(this.f202688m, cVar.f202688m) && oy0.f.a(Integer.valueOf(this.f202689n), Integer.valueOf(cVar.f202689n)) && oy0.f.a(Integer.valueOf(this.f202690o), Integer.valueOf(cVar.f202690o)) && oy0.f.a(Boolean.valueOf(this.f202691p), Boolean.valueOf(cVar.f202691p)) && oy0.f.a(this.f202692q, cVar.f202692q);
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202682d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f202683e);
            aVar.e(3, this.f202684f);
            aVar.e(4, this.f202685g);
            aVar.h(5, this.f202686h);
            a aVar2 = this.f202687i;
            if (aVar2 != null) {
                aVar.e(6, aVar2.f202679d);
            }
            String str2 = this.f202688m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f202689n);
            aVar.e(9, this.f202690o);
            aVar.a(10, this.f202691p);
            String str3 = this.f202692q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f202682d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f202683e) + gl5.a.e(3, this.f202684f) + gl5.a.e(4, this.f202685g) + gl5.a.h(5, this.f202686h);
            a aVar3 = this.f202687i;
            if (aVar3 != null) {
                iJ += gl5.a.e(6, aVar3.f202679d);
            }
            String str5 = this.f202688m;
            if (str5 != null) {
                iJ += gl5.a.j(7, str5);
            }
            int iE = iJ + gl5.a.e(8, this.f202689n) + gl5.a.e(9, this.f202690o) + gl5.a.a(10, this.f202691p);
            String str6 = this.f202692q;
            return str6 != null ? iE + gl5.a.j(11, str6) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f202682d = aVar5.k(iIntValue);
                return 0;
            case 2:
                this.f202683e = aVar5.g(iIntValue);
                return 0;
            case 3:
                this.f202684f = aVar5.g(iIntValue);
                return 0;
            case 4:
                this.f202685g = aVar5.g(iIntValue);
                return 0;
            case 5:
                this.f202686h = aVar5.i(iIntValue);
                return 0;
            case 6:
                int iG = aVar5.g(iIntValue);
                this.f202687i = iG != 0 ? iG != 1 ? iG != 2 ? null : a.SESSION_OUT : a.PAGE_OUT : a.DEFAULT;
                return 0;
            case 7:
                this.f202688m = aVar5.k(iIntValue);
                return 0;
            case 8:
                this.f202689n = aVar5.g(iIntValue);
                return 0;
            case 9:
                this.f202690o = aVar5.g(iIntValue);
                return 0;
            case 10:
                this.f202691p = aVar5.c(iIntValue);
                return 0;
            case 11:
                this.f202692q = aVar5.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public f parseFrom(byte[] bArr) {
        return (c) super.parseFrom(bArr);
    }
}
