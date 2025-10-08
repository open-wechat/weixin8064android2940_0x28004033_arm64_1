package wq4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ma6 extends com.tencent.mm.protobuf.f {
    public int A;
    public String B;
    public String C;
    public long E;
    public boolean F;
    public String G;
    public long H;
    public long I;

    /* renamed from: J */
    public long f404801J;
    public int L;
    public long M;
    public ha6 N;
    public int P;
    public int Q;
    public boolean R;
    public String S;
    public ka6 T;
    public int U;
    public ma6 V;
    public int X;
    public ea6 Y;
    public String Z;

    /* renamed from: d */
    public String f404802d;

    /* renamed from: e */
    public String f404803e;

    /* renamed from: f */
    public String f404804f;

    /* renamed from: g */
    public int f404805g;

    /* renamed from: h */
    public String f404806h;

    /* renamed from: i */
    public int f404807i;

    /* renamed from: m */
    public int f404808m;

    /* renamed from: n */
    public String f404809n;

    /* renamed from: o */
    public String f404810o;

    /* renamed from: p */
    public String f404811p;

    /* renamed from: p0 */
    public int f404812p0;

    /* renamed from: q */
    public String f404813q;

    /* renamed from: r */
    public String f404814r;

    /* renamed from: s */
    public String f404815s;

    /* renamed from: t */
    public String f404816t;

    /* renamed from: u */
    public String f404817u;

    /* renamed from: v */
    public long f404818v;

    /* renamed from: w */
    public String f404819w;

    /* renamed from: x */
    public String f404820x;

    /* renamed from: y */
    public String f404821y;

    /* renamed from: z */
    public String f404822z;
    public final LinkedList D = new LinkedList();
    public LinkedList K = new LinkedList();
    public final LinkedList W = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ma6)) {
            return false;
        }
        ma6 ma6Var = (ma6) fVar;
        return oy0.f.a(this.f404802d, ma6Var.f404802d) && oy0.f.a(this.f404803e, ma6Var.f404803e) && oy0.f.a(this.f404804f, ma6Var.f404804f) && oy0.f.a(Integer.valueOf(this.f404805g), Integer.valueOf(ma6Var.f404805g)) && oy0.f.a(this.f404806h, ma6Var.f404806h) && oy0.f.a(Integer.valueOf(this.f404807i), Integer.valueOf(ma6Var.f404807i)) && oy0.f.a(Integer.valueOf(this.f404808m), Integer.valueOf(ma6Var.f404808m)) && oy0.f.a(this.f404809n, ma6Var.f404809n) && oy0.f.a(this.f404810o, ma6Var.f404810o) && oy0.f.a(this.f404811p, ma6Var.f404811p) && oy0.f.a(this.f404813q, ma6Var.f404813q) && oy0.f.a(this.f404814r, ma6Var.f404814r) && oy0.f.a(this.f404815s, ma6Var.f404815s) && oy0.f.a(this.f404816t, ma6Var.f404816t) && oy0.f.a(this.f404817u, ma6Var.f404817u) && oy0.f.a(Long.valueOf(this.f404818v), Long.valueOf(ma6Var.f404818v)) && oy0.f.a(this.f404819w, ma6Var.f404819w) && oy0.f.a(this.f404820x, ma6Var.f404820x) && oy0.f.a(this.f404821y, ma6Var.f404821y) && oy0.f.a(this.f404822z, ma6Var.f404822z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(ma6Var.A)) && oy0.f.a(this.B, ma6Var.B) && oy0.f.a(this.C, ma6Var.C) && oy0.f.a(this.D, ma6Var.D) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(ma6Var.E)) && oy0.f.a(Boolean.valueOf(this.F), Boolean.valueOf(ma6Var.F)) && oy0.f.a(this.G, ma6Var.G) && oy0.f.a(Long.valueOf(this.H), Long.valueOf(ma6Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(ma6Var.I)) && oy0.f.a(Long.valueOf(this.f404801J), Long.valueOf(ma6Var.f404801J)) && oy0.f.a(this.K, ma6Var.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(ma6Var.L)) && oy0.f.a(Long.valueOf(this.M), Long.valueOf(ma6Var.M)) && oy0.f.a(this.N, ma6Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(ma6Var.P)) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(ma6Var.Q)) && oy0.f.a(Boolean.valueOf(this.R), Boolean.valueOf(ma6Var.R)) && oy0.f.a(this.S, ma6Var.S) && oy0.f.a(this.T, ma6Var.T) && oy0.f.a(Integer.valueOf(this.U), Integer.valueOf(ma6Var.U)) && oy0.f.a(this.V, ma6Var.V) && oy0.f.a(this.W, ma6Var.W) && oy0.f.a(Integer.valueOf(this.X), Integer.valueOf(ma6Var.X)) && oy0.f.a(this.Y, ma6Var.Y) && oy0.f.a(this.Z, ma6Var.Z) && oy0.f.a(Integer.valueOf(this.f404812p0), Integer.valueOf(ma6Var.f404812p0));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.W;
        LinkedList linkedList2 = this.D;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404802d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404803e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404804f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f404805g);
            String str4 = this.f404806h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f404807i);
            aVar.e(7, this.f404808m);
            String str5 = this.f404809n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f404810o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f404811p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f404813q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f404814r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f404815s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f404816t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f404817u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            aVar.h(16, this.f404818v);
            String str13 = this.f404819w;
            if (str13 != null) {
                aVar.j(17, str13);
            }
            String str14 = this.f404820x;
            if (str14 != null) {
                aVar.j(18, str14);
            }
            String str15 = this.f404821y;
            if (str15 != null) {
                aVar.j(19, str15);
            }
            String str16 = this.f404822z;
            if (str16 != null) {
                aVar.j(20, str16);
            }
            aVar.e(21, this.A);
            String str17 = this.B;
            if (str17 != null) {
                aVar.j(22, str17);
            }
            String str18 = this.C;
            if (str18 != null) {
                aVar.j(23, str18);
            }
            aVar.g(24, 8, linkedList2);
            aVar.h(25, this.E);
            aVar.a(26, this.F);
            String str19 = this.G;
            if (str19 != null) {
                aVar.j(27, str19);
            }
            aVar.h(28, this.H);
            aVar.h(29, this.I);
            aVar.h(30, this.f404801J);
            aVar.g(31, 8, this.K);
            aVar.e(32, this.L);
            aVar.h(33, this.M);
            ha6 ha6Var = this.N;
            if (ha6Var != null) {
                aVar.i(34, ha6Var.computeSize());
                this.N.writeFields(aVar);
            }
            aVar.e(35, this.P);
            aVar.e(36, this.Q);
            aVar.a(37, this.R);
            String str20 = this.S;
            if (str20 != null) {
                aVar.j(38, str20);
            }
            ka6 ka6Var = this.T;
            if (ka6Var != null) {
                aVar.i(39, ka6Var.computeSize());
                this.T.writeFields(aVar);
            }
            aVar.e(40, this.U);
            ma6 ma6Var = this.V;
            if (ma6Var != null) {
                aVar.i(41, ma6Var.computeSize());
                this.V.writeFields(aVar);
            }
            aVar.g(42, 8, linkedList);
            aVar.e(43, this.X);
            ea6 ea6Var = this.Y;
            if (ea6Var != null) {
                aVar.i(44, ea6Var.computeSize());
                this.Y.writeFields(aVar);
            }
            String str21 = this.Z;
            if (str21 != null) {
                aVar.j(45, str21);
            }
            aVar.e(46, this.f404812p0);
            return 0;
        }
        if (i16 == 1) {
            String str22 = this.f404802d;
            int iJ = str22 != null ? gl5.a.j(1, str22) + 0 : 0;
            String str23 = this.f404803e;
            if (str23 != null) {
                iJ += gl5.a.j(2, str23);
            }
            String str24 = this.f404804f;
            if (str24 != null) {
                iJ += gl5.a.j(3, str24);
            }
            int iE = iJ + gl5.a.e(4, this.f404805g);
            String str25 = this.f404806h;
            if (str25 != null) {
                iE += gl5.a.j(5, str25);
            }
            int iE2 = iE + gl5.a.e(6, this.f404807i) + gl5.a.e(7, this.f404808m);
            String str26 = this.f404809n;
            if (str26 != null) {
                iE2 += gl5.a.j(8, str26);
            }
            String str27 = this.f404810o;
            if (str27 != null) {
                iE2 += gl5.a.j(9, str27);
            }
            String str28 = this.f404811p;
            if (str28 != null) {
                iE2 += gl5.a.j(10, str28);
            }
            String str29 = this.f404813q;
            if (str29 != null) {
                iE2 += gl5.a.j(11, str29);
            }
            String str30 = this.f404814r;
            if (str30 != null) {
                iE2 += gl5.a.j(12, str30);
            }
            String str31 = this.f404815s;
            if (str31 != null) {
                iE2 += gl5.a.j(13, str31);
            }
            String str32 = this.f404816t;
            if (str32 != null) {
                iE2 += gl5.a.j(14, str32);
            }
            String str33 = this.f404817u;
            if (str33 != null) {
                iE2 += gl5.a.j(15, str33);
            }
            int iH = iE2 + gl5.a.h(16, this.f404818v);
            String str34 = this.f404819w;
            if (str34 != null) {
                iH += gl5.a.j(17, str34);
            }
            String str35 = this.f404820x;
            if (str35 != null) {
                iH += gl5.a.j(18, str35);
            }
            String str36 = this.f404821y;
            if (str36 != null) {
                iH += gl5.a.j(19, str36);
            }
            String str37 = this.f404822z;
            if (str37 != null) {
                iH += gl5.a.j(20, str37);
            }
            int iE3 = iH + gl5.a.e(21, this.A);
            String str38 = this.B;
            if (str38 != null) {
                iE3 += gl5.a.j(22, str38);
            }
            String str39 = this.C;
            if (str39 != null) {
                iE3 += gl5.a.j(23, str39);
            }
            int iG = iE3 + gl5.a.g(24, 8, linkedList2) + gl5.a.h(25, this.E) + gl5.a.a(26, this.F);
            String str40 = this.G;
            if (str40 != null) {
                iG += gl5.a.j(27, str40);
            }
            int iH2 = iG + gl5.a.h(28, this.H) + gl5.a.h(29, this.I) + gl5.a.h(30, this.f404801J) + gl5.a.g(31, 8, this.K) + gl5.a.e(32, this.L) + gl5.a.h(33, this.M);
            ha6 ha6Var2 = this.N;
            if (ha6Var2 != null) {
                iH2 += gl5.a.i(34, ha6Var2.computeSize());
            }
            int iE4 = iH2 + gl5.a.e(35, this.P) + gl5.a.e(36, this.Q) + gl5.a.a(37, this.R);
            String str41 = this.S;
            if (str41 != null) {
                iE4 += gl5.a.j(38, str41);
            }
            ka6 ka6Var2 = this.T;
            if (ka6Var2 != null) {
                iE4 += gl5.a.i(39, ka6Var2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(40, this.U);
            ma6 ma6Var2 = this.V;
            if (ma6Var2 != null) {
                iE5 += gl5.a.i(41, ma6Var2.computeSize());
            }
            int iG2 = iE5 + gl5.a.g(42, 8, linkedList) + gl5.a.e(43, this.X);
            ea6 ea6Var2 = this.Y;
            if (ea6Var2 != null) {
                iG2 += gl5.a.i(44, ea6Var2.computeSize());
            }
            String str42 = this.Z;
            if (str42 != null) {
                iG2 += gl5.a.j(45, str42);
            }
            return iG2 + gl5.a.e(46, this.f404812p0);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            this.K.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ma6 ma6Var3 = (ma6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ma6Var3.f404802d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ma6Var3.f404803e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ma6Var3.f404804f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ma6Var3.f404805g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ma6Var3.f404806h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ma6Var3.f404807i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ma6Var3.f404808m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ma6Var3.f404809n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ma6Var3.f404810o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ma6Var3.f404811p = aVar3.k(iIntValue);
                return 0;
            case 11:
                ma6Var3.f404813q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ma6Var3.f404814r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ma6Var3.f404815s = aVar3.k(iIntValue);
                return 0;
            case 14:
                ma6Var3.f404816t = aVar3.k(iIntValue);
                return 0;
            case 15:
                ma6Var3.f404817u = aVar3.k(iIntValue);
                return 0;
            case 16:
                ma6Var3.f404818v = aVar3.i(iIntValue);
                return 0;
            case 17:
                ma6Var3.f404819w = aVar3.k(iIntValue);
                return 0;
            case 18:
                ma6Var3.f404820x = aVar3.k(iIntValue);
                return 0;
            case 19:
                ma6Var3.f404821y = aVar3.k(iIntValue);
                return 0;
            case 20:
                ma6Var3.f404822z = aVar3.k(iIntValue);
                return 0;
            case 21:
                ma6Var3.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                ma6Var3.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                ma6Var3.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    gt5 gt5Var = new gt5();
                    if (bArr2 != null && bArr2.length > 0) {
                        gt5Var.parseFrom(bArr2);
                    }
                    ma6Var3.D.add(gt5Var);
                }
                return 0;
            case 25:
                ma6Var3.E = aVar3.i(iIntValue);
                return 0;
            case 26:
                ma6Var3.F = aVar3.c(iIntValue);
                return 0;
            case 27:
                ma6Var3.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                ma6Var3.H = aVar3.i(iIntValue);
                return 0;
            case 29:
                ma6Var3.I = aVar3.i(iIntValue);
                return 0;
            case 30:
                ma6Var3.f404801J = aVar3.i(iIntValue);
                return 0;
            case 31:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    oa6 oa6Var = new oa6();
                    if (bArr3 != null && bArr3.length > 0) {
                        oa6Var.parseFrom(bArr3);
                    }
                    ma6Var3.K.add(oa6Var);
                }
                return 0;
            case 32:
                ma6Var3.L = aVar3.g(iIntValue);
                return 0;
            case 33:
                ma6Var3.M = aVar3.i(iIntValue);
                return 0;
            case 34:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    ha6 ha6Var3 = new ha6();
                    if (bArr4 != null && bArr4.length > 0) {
                        ha6Var3.parseFrom(bArr4);
                    }
                    ma6Var3.N = ha6Var3;
                }
                return 0;
            case 35:
                ma6Var3.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                ma6Var3.Q = aVar3.g(iIntValue);
                return 0;
            case 37:
                ma6Var3.R = aVar3.c(iIntValue);
                return 0;
            case 38:
                ma6Var3.S = aVar3.k(iIntValue);
                return 0;
            case 39:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    ka6 ka6Var3 = new ka6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ka6Var3.parseFrom(bArr5);
                    }
                    ma6Var3.T = ka6Var3;
                }
                return 0;
            case 40:
                ma6Var3.U = aVar3.g(iIntValue);
                return 0;
            case 41:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    ma6 ma6Var4 = new ma6();
                    if (bArr6 != null && bArr6.length > 0) {
                        ma6Var4.parseFrom(bArr6);
                    }
                    ma6Var3.V = ma6Var4;
                }
                return 0;
            case 42:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    t20 t20Var = new t20();
                    if (bArr7 != null && bArr7.length > 0) {
                        t20Var.parseFrom(bArr7);
                    }
                    ma6Var3.W.add(t20Var);
                }
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                ma6Var3.X = aVar3.g(iIntValue);
                return 0;
            case 44:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    ea6 ea6Var3 = new ea6();
                    if (bArr8 != null && bArr8.length > 0) {
                        ea6Var3.parseFrom(bArr8);
                    }
                    ma6Var3.Y = ea6Var3;
                }
                return 0;
            case 45:
                ma6Var3.Z = aVar3.k(iIntValue);
                return 0;
            case 46:
                ma6Var3.f404812p0 = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f404802d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, str, false);
            eVar.d(jSONObject, "videoUrl", this.f404803e, false);
            eVar.d(jSONObject, "thumbnailUrl", this.f404804f, false);
            eVar.d(jSONObject, "videoDurationSec", Integer.valueOf(this.f404805g), false);
            eVar.d(jSONObject, "videoId", this.f404806h, false);
            eVar.d(jSONObject, "thumbWidth", Integer.valueOf(this.f404807i), false);
            eVar.d(jSONObject, "thumbHeight", Integer.valueOf(this.f404808m), false);
            eVar.d(jSONObject, "shareUrl", this.f404809n, false);
            eVar.d(jSONObject, "shareTitle", this.f404810o, false);
            eVar.d(jSONObject, "shareDesc", this.f404811p, false);
            eVar.d(jSONObject, "shareImgUrl", this.f404813q, false);
            eVar.d(jSONObject, "shareString", this.f404814r, false);
            eVar.d(jSONObject, "shareStringUrl", this.f404815s, false);
            eVar.d(jSONObject, oa.b.SOURCE, this.f404816t, false);
            eVar.d(jSONObject, "sourceUrl", this.f404817u, false);
            eVar.d(jSONObject, "relevantCategory", Long.valueOf(this.f404818v), false);
            eVar.d(jSONObject, "shareOpenId", this.f404819w, false);
            eVar.d(jSONObject, "expand", this.f404820x, false);
            eVar.d(jSONObject, "strPlayCount", this.f404821y, false);
            eVar.d(jSONObject, "titleUrl", this.f404822z, false);
            eVar.d(jSONObject, "itemtype", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "itemExpand", this.B, false);
            eVar.d(jSONObject, "bizIcon", this.C, false);
            eVar.d(jSONObject, "tagList", this.D, false);
            eVar.d(jSONObject, AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.E), false);
            eVar.d(jSONObject, "isShow", Boolean.valueOf(this.F), false);
            eVar.d(jSONObject, "docId", this.G, false);
            eVar.d(jSONObject, "resultType", Long.valueOf(this.H), false);
            eVar.d(jSONObject, "type", Long.valueOf(this.I), false);
            eVar.d(jSONObject, "videoSize", Long.valueOf(this.f404801J), false);
            eVar.d(jSONObject, "videoUrlList", this.K, false);
            eVar.d(jSONObject, "switchFlag", Integer.valueOf(this.L), false);
            eVar.d(jSONObject, "shareChannelId", Long.valueOf(this.M), false);
            eVar.d(jSONObject, "secondVideoInfo", this.N, false);
            eVar.d(jSONObject, "cdnScene", Integer.valueOf(this.P), false);
            eVar.d(jSONObject, "cdnSourceType", Integer.valueOf(this.Q), false);
            eVar.d(jSONObject, "isSelfThumb", Boolean.valueOf(this.R), false);
            eVar.d(jSONObject, "byPass", this.S, false);
            eVar.d(jSONObject, "feedBackInfo", this.T, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_CDN_TYPE, Integer.valueOf(this.U), false);
            eVar.d(jSONObject, "longVideoInfo", this.V, false);
            eVar.d(jSONObject, "extReqParams", this.W, false);
            eVar.d(jSONObject, "globalColikeCnt", Integer.valueOf(this.X), false);
            eVar.d(jSONObject, "pointVideoInfo", this.Y, false);
            eVar.d(jSONObject, "bizUserName", this.Z, false);
            eVar.d(jSONObject, "sourceJumpType", Integer.valueOf(this.f404812p0), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
