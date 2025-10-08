package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class x96 extends com.tencent.mm.protobuf.f {
    public pu2 A;
    public String B;
    public String C;
    public boolean D;
    public String E;
    public boolean F;
    public boolean G;
    public com.tencent.mm.protobuf.g H;
    public boolean I;

    /* renamed from: J */
    public ga6 f414128J;
    public int K;
    public String L;
    public int M;
    public long N;

    /* renamed from: d */
    public String f414129d;

    /* renamed from: e */
    public String f414130e;

    /* renamed from: f */
    public String f414131f;

    /* renamed from: g */
    public int f414132g;

    /* renamed from: h */
    public String f414133h;

    /* renamed from: i */
    public int f414134i;

    /* renamed from: m */
    public String f414135m;

    /* renamed from: n */
    public String f414136n;

    /* renamed from: p */
    public String f414138p;

    /* renamed from: r */
    public int f414140r;

    /* renamed from: s */
    public int f414141s;

    /* renamed from: t */
    public String f414142t;

    /* renamed from: u */
    public int f414143u;

    /* renamed from: v */
    public String f414144v;

    /* renamed from: w */
    public String f414145w;

    /* renamed from: x */
    public String f414146x;

    /* renamed from: z */
    public int f414148z;

    /* renamed from: o */
    public final LinkedList f414137o = new LinkedList();

    /* renamed from: q */
    public final LinkedList f414139q = new LinkedList();

    /* renamed from: y */
    public final LinkedList f414147y = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x96)) {
            return false;
        }
        x96 x96Var = (x96) fVar;
        return oy0.f.a(this.f414129d, x96Var.f414129d) && oy0.f.a(this.f414130e, x96Var.f414130e) && oy0.f.a(this.f414131f, x96Var.f414131f) && oy0.f.a(Integer.valueOf(this.f414132g), Integer.valueOf(x96Var.f414132g)) && oy0.f.a(this.f414133h, x96Var.f414133h) && oy0.f.a(Integer.valueOf(this.f414134i), Integer.valueOf(x96Var.f414134i)) && oy0.f.a(this.f414135m, x96Var.f414135m) && oy0.f.a(this.f414136n, x96Var.f414136n) && oy0.f.a(this.f414137o, x96Var.f414137o) && oy0.f.a(this.f414138p, x96Var.f414138p) && oy0.f.a(this.f414139q, x96Var.f414139q) && oy0.f.a(Integer.valueOf(this.f414140r), Integer.valueOf(x96Var.f414140r)) && oy0.f.a(Integer.valueOf(this.f414141s), Integer.valueOf(x96Var.f414141s)) && oy0.f.a(this.f414142t, x96Var.f414142t) && oy0.f.a(Integer.valueOf(this.f414143u), Integer.valueOf(x96Var.f414143u)) && oy0.f.a(this.f414144v, x96Var.f414144v) && oy0.f.a(this.f414145w, x96Var.f414145w) && oy0.f.a(this.f414146x, x96Var.f414146x) && oy0.f.a(this.f414147y, x96Var.f414147y) && oy0.f.a(Integer.valueOf(this.f414148z), Integer.valueOf(x96Var.f414148z)) && oy0.f.a(this.A, x96Var.A) && oy0.f.a(this.B, x96Var.B) && oy0.f.a(this.C, x96Var.C) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(x96Var.D)) && oy0.f.a(this.E, x96Var.E) && oy0.f.a(Boolean.valueOf(this.F), Boolean.valueOf(x96Var.F)) && oy0.f.a(Boolean.valueOf(this.G), Boolean.valueOf(x96Var.G)) && oy0.f.a(this.H, x96Var.H) && oy0.f.a(Boolean.valueOf(this.I), Boolean.valueOf(x96Var.I)) && oy0.f.a(this.f414128J, x96Var.f414128J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(x96Var.K)) && oy0.f.a(this.L, x96Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(x96Var.M)) && oy0.f.a(Long.valueOf(this.N), Long.valueOf(x96Var.N));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414147y;
        LinkedList linkedList2 = this.f414139q;
        LinkedList linkedList3 = this.f414137o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414129d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414130e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414131f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f414132g);
            String str4 = this.f414133h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f414134i);
            String str5 = this.f414135m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f414136n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.g(9, 8, linkedList3);
            String str7 = this.f414138p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.g(11, 8, linkedList2);
            aVar.e(12, this.f414140r);
            aVar.e(13, this.f414141s);
            String str8 = this.f414142t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            aVar.e(15, this.f414143u);
            String str9 = this.f414144v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f414145w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            String str11 = this.f414146x;
            if (str11 != null) {
                aVar.j(18, str11);
            }
            aVar.g(19, 1, linkedList);
            aVar.e(20, this.f414148z);
            pu2 pu2Var = this.A;
            if (pu2Var != null) {
                aVar.i(21, pu2Var.computeSize());
                this.A.writeFields(aVar);
            }
            String str12 = this.B;
            if (str12 != null) {
                aVar.j(22, str12);
            }
            String str13 = this.C;
            if (str13 != null) {
                aVar.j(23, str13);
            }
            aVar.a(24, this.D);
            String str14 = this.E;
            if (str14 != null) {
                aVar.j(25, str14);
            }
            aVar.a(26, this.F);
            aVar.a(27, this.G);
            com.tencent.mm.protobuf.g gVar = this.H;
            if (gVar != null) {
                aVar.b(28, gVar);
            }
            aVar.a(29, this.I);
            ga6 ga6Var = this.f414128J;
            if (ga6Var != null) {
                aVar.i(30, ga6Var.computeSize());
                this.f414128J.writeFields(aVar);
            }
            aVar.e(31, this.K);
            String str15 = this.L;
            if (str15 != null) {
                aVar.j(32, str15);
            }
            aVar.e(33, this.M);
            aVar.h(34, this.N);
            return 0;
        }
        if (i16 == 1) {
            String str16 = this.f414129d;
            int iJ = str16 != null ? gl5.a.j(1, str16) + 0 : 0;
            String str17 = this.f414130e;
            if (str17 != null) {
                iJ += gl5.a.j(2, str17);
            }
            String str18 = this.f414131f;
            if (str18 != null) {
                iJ += gl5.a.j(3, str18);
            }
            int iE = iJ + gl5.a.e(4, this.f414132g);
            String str19 = this.f414133h;
            if (str19 != null) {
                iE += gl5.a.j(5, str19);
            }
            int iE2 = iE + gl5.a.e(6, this.f414134i);
            String str20 = this.f414135m;
            if (str20 != null) {
                iE2 += gl5.a.j(7, str20);
            }
            String str21 = this.f414136n;
            if (str21 != null) {
                iE2 += gl5.a.j(8, str21);
            }
            int iG = iE2 + gl5.a.g(9, 8, linkedList3);
            String str22 = this.f414138p;
            if (str22 != null) {
                iG += gl5.a.j(10, str22);
            }
            int iG2 = iG + gl5.a.g(11, 8, linkedList2) + gl5.a.e(12, this.f414140r) + gl5.a.e(13, this.f414141s);
            String str23 = this.f414142t;
            if (str23 != null) {
                iG2 += gl5.a.j(14, str23);
            }
            int iE3 = iG2 + gl5.a.e(15, this.f414143u);
            String str24 = this.f414144v;
            if (str24 != null) {
                iE3 += gl5.a.j(16, str24);
            }
            String str25 = this.f414145w;
            if (str25 != null) {
                iE3 += gl5.a.j(17, str25);
            }
            String str26 = this.f414146x;
            if (str26 != null) {
                iE3 += gl5.a.j(18, str26);
            }
            int iG3 = iE3 + gl5.a.g(19, 1, linkedList) + gl5.a.e(20, this.f414148z);
            pu2 pu2Var2 = this.A;
            if (pu2Var2 != null) {
                iG3 += gl5.a.i(21, pu2Var2.computeSize());
            }
            String str27 = this.B;
            if (str27 != null) {
                iG3 += gl5.a.j(22, str27);
            }
            String str28 = this.C;
            if (str28 != null) {
                iG3 += gl5.a.j(23, str28);
            }
            int iA = iG3 + gl5.a.a(24, this.D);
            String str29 = this.E;
            if (str29 != null) {
                iA += gl5.a.j(25, str29);
            }
            int iA2 = iA + gl5.a.a(26, this.F) + gl5.a.a(27, this.G);
            com.tencent.mm.protobuf.g gVar2 = this.H;
            if (gVar2 != null) {
                iA2 += gl5.a.b(28, gVar2);
            }
            int iA3 = iA2 + gl5.a.a(29, this.I);
            ga6 ga6Var2 = this.f414128J;
            if (ga6Var2 != null) {
                iA3 += gl5.a.i(30, ga6Var2.computeSize());
            }
            int iE4 = iA3 + gl5.a.e(31, this.K);
            String str30 = this.L;
            if (str30 != null) {
                iE4 += gl5.a.j(32, str30);
            }
            return iE4 + gl5.a.e(33, this.M) + gl5.a.h(34, this.N);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        x96 x96Var = (x96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x96Var.f414129d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x96Var.f414130e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x96Var.f414131f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x96Var.f414132g = aVar3.g(iIntValue);
                return 0;
            case 5:
                x96Var.f414133h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x96Var.f414134i = aVar3.g(iIntValue);
                return 0;
            case 7:
                x96Var.f414135m = aVar3.k(iIntValue);
                return 0;
            case 8:
                x96Var.f414136n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    t20 t20Var = new t20();
                    if (bArr2 != null && bArr2.length > 0) {
                        t20Var.parseFrom(bArr2);
                    }
                    x96Var.f414137o.add(t20Var);
                }
                return 0;
            case 10:
                x96Var.f414138p = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ia6 ia6Var = new ia6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ia6Var.parseFrom(bArr3);
                    }
                    x96Var.f414139q.add(ia6Var);
                }
                return 0;
            case 12:
                x96Var.f414140r = aVar3.g(iIntValue);
                return 0;
            case 13:
                x96Var.f414141s = aVar3.g(iIntValue);
                return 0;
            case 14:
                x96Var.f414142t = aVar3.k(iIntValue);
                return 0;
            case 15:
                x96Var.f414143u = aVar3.g(iIntValue);
                return 0;
            case 16:
                x96Var.f414144v = aVar3.k(iIntValue);
                return 0;
            case 17:
                x96Var.f414145w = aVar3.k(iIntValue);
                return 0;
            case 18:
                x96Var.f414146x = aVar3.k(iIntValue);
                return 0;
            case 19:
                x96Var.f414147y.add(aVar3.k(iIntValue));
                return 0;
            case 20:
                x96Var.f414148z = aVar3.g(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    pu2 pu2Var3 = new pu2();
                    if (bArr4 != null && bArr4.length > 0) {
                        pu2Var3.parseFrom(bArr4);
                    }
                    x96Var.A = pu2Var3;
                }
                return 0;
            case 22:
                x96Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                x96Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                x96Var.D = aVar3.c(iIntValue);
                return 0;
            case 25:
                x96Var.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                x96Var.F = aVar3.c(iIntValue);
                return 0;
            case 27:
                x96Var.G = aVar3.c(iIntValue);
                return 0;
            case 28:
                x96Var.H = aVar3.d(iIntValue);
                return 0;
            case 29:
                x96Var.I = aVar3.c(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    ga6 ga6Var3 = new ga6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ga6Var3.parseFrom(bArr5);
                    }
                    x96Var.f414128J = ga6Var3;
                }
                return 0;
            case 31:
                x96Var.K = aVar3.g(iIntValue);
                return 0;
            case 32:
                x96Var.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                x96Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                x96Var.N = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f414129d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "searchId", str, false);
            eVar.d(jSONObject, "sessionId", this.f414130e, false);
            eVar.d(jSONObject, "subSessionId", this.f414131f, false);
            eVar.d(jSONObject, "offset", Integer.valueOf(this.f414132g), false);
            eVar.d(jSONObject, "keyword", this.f414133h, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f414134i), false);
            eVar.d(jSONObject, "url", this.f414135m, false);
            eVar.d(jSONObject, "requestId", this.f414136n, false);
            eVar.d(jSONObject, "extReqParams", this.f414137o, false);
            eVar.d(jSONObject, "contextId", this.f414138p, false);
            eVar.d(jSONObject, "stageList", this.f414139q, false);
            eVar.d(jSONObject, "firstLoadWebView", Integer.valueOf(this.f414140r), false);
            eVar.d(jSONObject, AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, Integer.valueOf(this.f414141s), false);
            eVar.d(jSONObject, "navigationId", this.f414142t, false);
            eVar.d(jSONObject, "pageId", Integer.valueOf(this.f414143u), false);
            eVar.d(jSONObject, "pageTitle", this.f414144v, false);
            eVar.d(jSONObject, DownloadInfo.NETTYPE, this.f414145w, false);
            eVar.d(jSONObject, "webviewType", this.f414146x, false);
            eVar.d(jSONObject, "checkDocidList", this.f414147y, false);
            eVar.d(jSONObject, "actionBarColor", Integer.valueOf(this.f414148z), false);
            eVar.d(jSONObject, "floatingWindow", this.A, false);
            eVar.d(jSONObject, "homeMsgId", this.B, false);
            eVar.d(jSONObject, "redPointMsgId", this.C, false);
            eVar.d(jSONObject, "directRequest", Boolean.valueOf(this.D), false);
            eVar.d(jSONObject, "newlifeSearchByPassInfo", this.E, false);
            eVar.d(jSONObject, "isNewLifeRedDotEntranceShow", Boolean.valueOf(this.F), false);
            eVar.d(jSONObject, "isJumpTabFindWhenBack", Boolean.valueOf(this.G), false);
            eVar.d(jSONObject, "redDotBytes", this.H, false);
            eVar.d(jSONObject, "highLightTopStoryEntry", Boolean.valueOf(this.I), false);
            eVar.d(jSONObject, "redDotModel", this.f414128J, false);
            eVar.d(jSONObject, "enterTabStrategy", Integer.valueOf(this.K), false);
            eVar.d(jSONObject, "newlifePostFeedId", this.L, false);
            eVar.d(jSONObject, "newlifeFrontpageEnterSource", Integer.valueOf(this.M), false);
            eVar.d(jSONObject, "clickK1KTimeMs", Long.valueOf(this.N), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
