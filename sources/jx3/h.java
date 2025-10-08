package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f284512d;

    /* renamed from: e, reason: collision with root package name */
    public int f284513e;

    /* renamed from: f, reason: collision with root package name */
    public String f284514f;

    /* renamed from: g, reason: collision with root package name */
    public String f284515g;

    /* renamed from: h, reason: collision with root package name */
    public int f284516h;

    /* renamed from: i, reason: collision with root package name */
    public String f284517i;

    /* renamed from: m, reason: collision with root package name */
    public String f284518m;

    /* renamed from: n, reason: collision with root package name */
    public int f284519n;

    /* renamed from: o, reason: collision with root package name */
    public int f284520o;

    /* renamed from: p, reason: collision with root package name */
    public int f284521p;

    /* renamed from: q, reason: collision with root package name */
    public int f284522q;

    /* renamed from: r, reason: collision with root package name */
    public int f284523r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
        if (fVar == null || !(fVar instanceof h)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        h hVar = (h) fVar;
        if (!oy0.f.a(this.f284512d, hVar.f284512d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284513e), Integer.valueOf(hVar.f284513e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(this.f284514f, hVar.f284514f)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(this.f284515g, hVar.f284515g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284516h), Integer.valueOf(hVar.f284516h))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(this.f284517i, hVar.f284517i)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(this.f284518m, hVar.f284518m)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284519n), Integer.valueOf(hVar.f284519n))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284520o), Integer.valueOf(hVar.f284520o))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284521p), Integer.valueOf(hVar.f284521p))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284522q), Integer.valueOf(hVar.f284522q))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return false;
        }
        if (oy0.f.a(Integer.valueOf(this.f284523r), Integer.valueOf(hVar.f284523r))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Media");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f284512d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f284513e);
            String str2 = this.f284514f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f284515g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f284516h);
            String str4 = this.f284517i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f284518m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f284519n);
            aVar.e(9, this.f284520o);
            aVar.e(10, this.f284521p);
            aVar.e(11, this.f284522q);
            aVar.e(12, this.f284523r);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f284512d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.e(2, this.f284513e);
            String str7 = this.f284514f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f284515g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            int iE = iJ + gl5.a.e(5, this.f284516h);
            String str9 = this.f284517i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f284518m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f284519n) + gl5.a.e(9, this.f284520o) + gl5.a.e(10, this.f284521p) + gl5.a.e(11, this.f284522q) + gl5.a.e(12, this.f284523r);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hVar.f284512d = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 2:
                hVar.f284513e = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 3:
                hVar.f284514f = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 4:
                hVar.f284515g = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 5:
                hVar.f284516h = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 6:
                hVar.f284517i = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 7:
                hVar.f284518m = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 8:
                hVar.f284519n = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 9:
                hVar.f284520o = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 10:
                hVar.f284521p = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 11:
                hVar.f284522q = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            case 12:
                hVar.f284523r = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return 0;
            default:
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Media");
                return -1;
        }
    }
}
