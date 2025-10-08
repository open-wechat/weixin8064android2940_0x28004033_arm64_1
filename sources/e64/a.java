package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends com.tencent.mm.protobuf.f {
    public long A;
    public long B;
    public a0 C;
    public String D;
    public String E;
    public long F;
    public String G;
    public boolean H;
    public boolean I;
    public int K;

    /* renamed from: d */
    public b0 f218980d;

    /* renamed from: e */
    public String f218981e;

    /* renamed from: f */
    public String f218982f;

    /* renamed from: h */
    public String f218984h;

    /* renamed from: i */
    public long f218985i;

    /* renamed from: m */
    public long f218986m;

    /* renamed from: n */
    public int f218987n;

    /* renamed from: o */
    public int f218988o;

    /* renamed from: p */
    public int f218989p;

    /* renamed from: q */
    public int f218990q;

    /* renamed from: r */
    public String f218991r;

    /* renamed from: s */
    public int f218992s;

    /* renamed from: t */
    public String f218993t;

    /* renamed from: u */
    public boolean f218994u;

    /* renamed from: v */
    public boolean f218995v;

    /* renamed from: w */
    public int f218996w;

    /* renamed from: x */
    public String f218997x;

    /* renamed from: y */
    public String f218998y;

    /* renamed from: z */
    public boolean f218999z;

    /* renamed from: g */
    public boolean f218983g = true;

    /* renamed from: J */
    public LinkedList f218979J = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f218980d, aVar.f218980d) && oy0.f.a(this.f218981e, aVar.f218981e) && oy0.f.a(this.f218982f, aVar.f218982f) && oy0.f.a(Boolean.valueOf(this.f218983g), Boolean.valueOf(aVar.f218983g)) && oy0.f.a(this.f218984h, aVar.f218984h) && oy0.f.a(Long.valueOf(this.f218985i), Long.valueOf(aVar.f218985i)) && oy0.f.a(Long.valueOf(this.f218986m), Long.valueOf(aVar.f218986m)) && oy0.f.a(Integer.valueOf(this.f218987n), Integer.valueOf(aVar.f218987n)) && oy0.f.a(Integer.valueOf(this.f218988o), Integer.valueOf(aVar.f218988o)) && oy0.f.a(Integer.valueOf(this.f218989p), Integer.valueOf(aVar.f218989p)) && oy0.f.a(Integer.valueOf(this.f218990q), Integer.valueOf(aVar.f218990q)) && oy0.f.a(this.f218991r, aVar.f218991r) && oy0.f.a(Integer.valueOf(this.f218992s), Integer.valueOf(aVar.f218992s)) && oy0.f.a(this.f218993t, aVar.f218993t) && oy0.f.a(Boolean.valueOf(this.f218994u), Boolean.valueOf(aVar.f218994u)) && oy0.f.a(Boolean.valueOf(this.f218995v), Boolean.valueOf(aVar.f218995v)) && oy0.f.a(Integer.valueOf(this.f218996w), Integer.valueOf(aVar.f218996w)) && oy0.f.a(this.f218997x, aVar.f218997x) && oy0.f.a(this.f218998y, aVar.f218998y) && oy0.f.a(Boolean.valueOf(this.f218999z), Boolean.valueOf(aVar.f218999z)) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(aVar.A)) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(aVar.B)) && oy0.f.a(this.C, aVar.C) && oy0.f.a(this.D, aVar.D) && oy0.f.a(this.E, aVar.E) && oy0.f.a(Long.valueOf(this.F), Long.valueOf(aVar.F)) && oy0.f.a(this.G, aVar.G) && oy0.f.a(Boolean.valueOf(this.H), Boolean.valueOf(aVar.H)) && oy0.f.a(Boolean.valueOf(this.I), Boolean.valueOf(aVar.I)) && oy0.f.a(this.f218979J, aVar.f218979J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(aVar.K));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b0 b0Var = this.f218980d;
            if (b0Var != null) {
                aVar.i(1, b0Var.computeSize());
                this.f218980d.writeFields(aVar);
            }
            String str = this.f218981e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f218982f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(4, this.f218983g);
            String str3 = this.f218984h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f218985i);
            aVar.h(7, this.f218986m);
            aVar.e(8, this.f218987n);
            aVar.e(9, this.f218988o);
            aVar.e(10, this.f218989p);
            aVar.e(11, this.f218990q);
            String str4 = this.f218991r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f218992s);
            String str5 = this.f218993t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            aVar.a(15, this.f218994u);
            aVar.a(16, this.f218995v);
            aVar.e(17, this.f218996w);
            String str6 = this.f218997x;
            if (str6 != null) {
                aVar.j(18, str6);
            }
            String str7 = this.f218998y;
            if (str7 != null) {
                aVar.j(19, str7);
            }
            aVar.a(20, this.f218999z);
            aVar.h(21, this.A);
            aVar.h(22, this.B);
            a0 a0Var = this.C;
            if (a0Var != null) {
                aVar.i(23, a0Var.computeSize());
                this.C.writeFields(aVar);
            }
            String str8 = this.D;
            if (str8 != null) {
                aVar.j(24, str8);
            }
            String str9 = this.E;
            if (str9 != null) {
                aVar.j(25, str9);
            }
            aVar.h(26, this.F);
            String str10 = this.G;
            if (str10 != null) {
                aVar.j(27, str10);
            }
            aVar.a(28, this.H);
            aVar.a(29, this.I);
            aVar.g(30, 1, this.f218979J);
            aVar.e(31, this.K);
            return 0;
        }
        if (i16 == 1) {
            b0 b0Var2 = this.f218980d;
            int i17 = b0Var2 != null ? gl5.a.i(1, b0Var2.computeSize()) + 0 : 0;
            String str11 = this.f218981e;
            if (str11 != null) {
                i17 += gl5.a.j(2, str11);
            }
            String str12 = this.f218982f;
            if (str12 != null) {
                i17 += gl5.a.j(3, str12);
            }
            int iA = i17 + gl5.a.a(4, this.f218983g);
            String str13 = this.f218984h;
            if (str13 != null) {
                iA += gl5.a.j(5, str13);
            }
            int iH = iA + gl5.a.h(6, this.f218985i) + gl5.a.h(7, this.f218986m) + gl5.a.e(8, this.f218987n) + gl5.a.e(9, this.f218988o) + gl5.a.e(10, this.f218989p) + gl5.a.e(11, this.f218990q);
            String str14 = this.f218991r;
            if (str14 != null) {
                iH += gl5.a.j(12, str14);
            }
            int iE = iH + gl5.a.e(13, this.f218992s);
            String str15 = this.f218993t;
            if (str15 != null) {
                iE += gl5.a.j(14, str15);
            }
            int iA2 = iE + gl5.a.a(15, this.f218994u) + gl5.a.a(16, this.f218995v) + gl5.a.e(17, this.f218996w);
            String str16 = this.f218997x;
            if (str16 != null) {
                iA2 += gl5.a.j(18, str16);
            }
            String str17 = this.f218998y;
            if (str17 != null) {
                iA2 += gl5.a.j(19, str17);
            }
            int iA3 = iA2 + gl5.a.a(20, this.f218999z) + gl5.a.h(21, this.A) + gl5.a.h(22, this.B);
            a0 a0Var2 = this.C;
            if (a0Var2 != null) {
                iA3 += gl5.a.i(23, a0Var2.computeSize());
            }
            String str18 = this.D;
            if (str18 != null) {
                iA3 += gl5.a.j(24, str18);
            }
            String str19 = this.E;
            if (str19 != null) {
                iA3 += gl5.a.j(25, str19);
            }
            int iH2 = iA3 + gl5.a.h(26, this.F);
            String str20 = this.G;
            if (str20 != null) {
                iH2 += gl5.a.j(27, str20);
            }
            return iH2 + gl5.a.a(28, this.H) + gl5.a.a(29, this.I) + gl5.a.g(30, 1, this.f218979J) + gl5.a.e(31, this.K);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f218979J.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    b0 b0Var3 = new b0();
                    if (bArr2 != null && bArr2.length > 0) {
                        b0Var3.parseFrom(bArr2);
                    }
                    aVar4.f218980d = b0Var3;
                }
                return 0;
            case 2:
                aVar4.f218981e = aVar3.k(iIntValue);
                return 0;
            case 3:
                aVar4.f218982f = aVar3.k(iIntValue);
                return 0;
            case 4:
                aVar4.f218983g = aVar3.c(iIntValue);
                return 0;
            case 5:
                aVar4.f218984h = aVar3.k(iIntValue);
                return 0;
            case 6:
                aVar4.f218985i = aVar3.i(iIntValue);
                return 0;
            case 7:
                aVar4.f218986m = aVar3.i(iIntValue);
                return 0;
            case 8:
                aVar4.f218987n = aVar3.g(iIntValue);
                return 0;
            case 9:
                aVar4.f218988o = aVar3.g(iIntValue);
                return 0;
            case 10:
                aVar4.f218989p = aVar3.g(iIntValue);
                return 0;
            case 11:
                aVar4.f218990q = aVar3.g(iIntValue);
                return 0;
            case 12:
                aVar4.f218991r = aVar3.k(iIntValue);
                return 0;
            case 13:
                aVar4.f218992s = aVar3.g(iIntValue);
                return 0;
            case 14:
                aVar4.f218993t = aVar3.k(iIntValue);
                return 0;
            case 15:
                aVar4.f218994u = aVar3.c(iIntValue);
                return 0;
            case 16:
                aVar4.f218995v = aVar3.c(iIntValue);
                return 0;
            case 17:
                aVar4.f218996w = aVar3.g(iIntValue);
                return 0;
            case 18:
                aVar4.f218997x = aVar3.k(iIntValue);
                return 0;
            case 19:
                aVar4.f218998y = aVar3.k(iIntValue);
                return 0;
            case 20:
                aVar4.f218999z = aVar3.c(iIntValue);
                return 0;
            case 21:
                aVar4.A = aVar3.i(iIntValue);
                return 0;
            case 22:
                aVar4.B = aVar3.i(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    a0 a0Var3 = new a0();
                    if (bArr3 != null && bArr3.length > 0) {
                        a0Var3.parseFrom(bArr3);
                    }
                    aVar4.C = a0Var3;
                }
                return 0;
            case 24:
                aVar4.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                aVar4.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                aVar4.F = aVar3.i(iIntValue);
                return 0;
            case 27:
                aVar4.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                aVar4.H = aVar3.c(iIntValue);
                return 0;
            case 29:
                aVar4.I = aVar3.c(iIntValue);
                return 0;
            case 30:
                aVar4.f218979J.add(aVar3.k(iIntValue));
                return 0;
            case 31:
                aVar4.K = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            b0 b0Var = this.f218980d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "textExtInfo", b0Var, false);
            eVar.d(jSONObject, "mediaPath", this.f218981e, false);
            eVar.d(jSONObject, "fileUrl", this.f218982f, false);
            eVar.d(jSONObject, "canCapture", Boolean.valueOf(this.f218983g), false);
            eVar.d(jSONObject, "sessionId", this.f218984h, false);
            eVar.d(jSONObject, "enterSource", Long.valueOf(this.f218985i), false);
            eVar.d(jSONObject, "enterTime", Long.valueOf(this.f218986m), false);
            eVar.d(jSONObject, "UserGuideShown", Integer.valueOf(this.f218987n), false);
            eVar.d(jSONObject, "UserGuideKnownClicked", Integer.valueOf(this.f218988o), false);
            eVar.d(jSONObject, "ClkCustomIconCount", Integer.valueOf(this.f218989p), false);
            eVar.d(jSONObject, "CustomTitleTooLongCount", Integer.valueOf(this.f218990q), false);
            eVar.d(jSONObject, "FinalCustomTitle", this.f218991r, false);
            eVar.d(jSONObject, "setStatusMode", Integer.valueOf(this.f218992s), false);
            eVar.d(jSONObject, "statusModeUserName", this.f218993t, false);
            eVar.d(jSONObject, "isQuickPost", Boolean.valueOf(this.f218994u), false);
            eVar.d(jSONObject, "isHideToast", Boolean.valueOf(this.f218995v), false);
            eVar.d(jSONObject, "qrCodeScene", Integer.valueOf(this.f218996w), false);
            eVar.d(jSONObject, "weRunInfo", this.f218997x, false);
            eVar.d(jSONObject, "paymentInfo", this.f218998y, false);
            eVar.d(jSONObject, "isHalfScreen", Boolean.valueOf(this.f218999z), false);
            eVar.d(jSONObject, "ClkUserDefineIconCount", Long.valueOf(this.A), false);
            eVar.d(jSONObject, "ClkAddIconToCustomTitleCount", Long.valueOf(this.B), false);
            eVar.d(jSONObject, "emojiInfo", this.C, false);
            eVar.d(jSONObject, "enterSourceInfo", this.D, false);
            eVar.d(jSONObject, "statusModeStatusId", this.E, false);
            eVar.d(jSONObject, "EnterCoExistStatusCount", Long.valueOf(this.F), false);
            eVar.d(jSONObject, "cliPostID", this.G, false);
            eVar.d(jSONObject, "isIconSelectFromPickerRecentUse", Boolean.valueOf(this.H), false);
            eVar.d(jSONObject, "isIconSelectFromPickerCustomRecommend", Boolean.valueOf(this.I), false);
            eVar.d(jSONObject, "customIconRecommendFromPicker", this.f218979J, false);
            eVar.d(jSONObject, "pickerCustomSwitchIconBreathAnimPlayCount", Integer.valueOf(this.K), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
