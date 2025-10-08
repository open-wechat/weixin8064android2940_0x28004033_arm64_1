package e64;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b0 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public String C;
    public String D;
    public int E;
    public String F;
    public String G;
    public String H;
    public long I;

    /* renamed from: J */
    public String f219014J;
    public z K;
    public String L;
    public long P;
    public String Q;
    public long S;
    public boolean T;

    /* renamed from: d */
    public double f219015d;

    /* renamed from: e */
    public double f219016e;

    /* renamed from: f */
    public int f219017f;

    /* renamed from: g */
    public o0 f219018g;

    /* renamed from: h */
    public String f219019h;

    /* renamed from: i */
    public String f219020i;

    /* renamed from: m */
    public String f219021m;

    /* renamed from: n */
    public String f219022n;

    /* renamed from: o */
    public int f219023o;

    /* renamed from: p */
    public String f219024p;

    /* renamed from: q */
    public int f219025q;

    /* renamed from: r */
    public int f219026r;

    /* renamed from: s */
    public String f219027s;

    /* renamed from: t */
    public String f219028t;

    /* renamed from: u */
    public long f219029u;

    /* renamed from: v */
    public int f219030v;

    /* renamed from: w */
    public int f219031w;

    /* renamed from: x */
    public String f219032x;

    /* renamed from: y */
    public z f219033y;

    /* renamed from: z */
    public int f219034z;
    public LinkedList M = new LinkedList();
    public LinkedList N = new LinkedList();
    public final LinkedList R = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) fVar;
        return oy0.f.a(Double.valueOf(this.f219015d), Double.valueOf(b0Var.f219015d)) && oy0.f.a(Double.valueOf(this.f219016e), Double.valueOf(b0Var.f219016e)) && oy0.f.a(Integer.valueOf(this.f219017f), Integer.valueOf(b0Var.f219017f)) && oy0.f.a(this.f219018g, b0Var.f219018g) && oy0.f.a(this.f219019h, b0Var.f219019h) && oy0.f.a(this.f219020i, b0Var.f219020i) && oy0.f.a(this.f219021m, b0Var.f219021m) && oy0.f.a(this.f219022n, b0Var.f219022n) && oy0.f.a(Integer.valueOf(this.f219023o), Integer.valueOf(b0Var.f219023o)) && oy0.f.a(this.f219024p, b0Var.f219024p) && oy0.f.a(Integer.valueOf(this.f219025q), Integer.valueOf(b0Var.f219025q)) && oy0.f.a(Integer.valueOf(this.f219026r), Integer.valueOf(b0Var.f219026r)) && oy0.f.a(this.f219027s, b0Var.f219027s) && oy0.f.a(this.f219028t, b0Var.f219028t) && oy0.f.a(Long.valueOf(this.f219029u), Long.valueOf(b0Var.f219029u)) && oy0.f.a(Integer.valueOf(this.f219030v), Integer.valueOf(b0Var.f219030v)) && oy0.f.a(Integer.valueOf(this.f219031w), Integer.valueOf(b0Var.f219031w)) && oy0.f.a(this.f219032x, b0Var.f219032x) && oy0.f.a(this.f219033y, b0Var.f219033y) && oy0.f.a(Integer.valueOf(this.f219034z), Integer.valueOf(b0Var.f219034z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(b0Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(b0Var.B)) && oy0.f.a(this.C, b0Var.C) && oy0.f.a(this.D, b0Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(b0Var.E)) && oy0.f.a(this.F, b0Var.F) && oy0.f.a(this.G, b0Var.G) && oy0.f.a(this.H, b0Var.H) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(b0Var.I)) && oy0.f.a(this.f219014J, b0Var.f219014J) && oy0.f.a(this.K, b0Var.K) && oy0.f.a(this.L, b0Var.L) && oy0.f.a(this.M, b0Var.M) && oy0.f.a(this.N, b0Var.N) && oy0.f.a(Long.valueOf(this.P), Long.valueOf(b0Var.P)) && oy0.f.a(this.Q, b0Var.Q) && oy0.f.a(this.R, b0Var.R) && oy0.f.a(Long.valueOf(this.S), Long.valueOf(b0Var.S)) && oy0.f.a(Boolean.valueOf(this.T), Boolean.valueOf(b0Var.T));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.R;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f219015d);
            aVar.c(2, this.f219016e);
            aVar.e(3, this.f219017f);
            o0 o0Var = this.f219018g;
            if (o0Var != null) {
                aVar.i(4, o0Var.computeSize());
                this.f219018g.writeFields(aVar);
            }
            String str = this.f219019h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f219020i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f219021m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f219022n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f219023o);
            String str5 = this.f219024p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f219025q);
            aVar.e(12, this.f219026r);
            String str6 = this.f219027s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f219028t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.h(15, this.f219029u);
            aVar.e(16, this.f219030v);
            aVar.e(17, this.f219031w);
            String str8 = this.f219032x;
            if (str8 != null) {
                aVar.j(18, str8);
            }
            z zVar = this.f219033y;
            if (zVar != null) {
                aVar.i(20, zVar.computeSize());
                this.f219033y.writeFields(aVar);
            }
            aVar.e(21, this.f219034z);
            aVar.e(22, this.A);
            aVar.e(23, this.B);
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(24, str9);
            }
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(25, str10);
            }
            aVar.e(26, this.E);
            String str11 = this.F;
            if (str11 != null) {
                aVar.j(27, str11);
            }
            String str12 = this.G;
            if (str12 != null) {
                aVar.j(28, str12);
            }
            String str13 = this.H;
            if (str13 != null) {
                aVar.j(29, str13);
            }
            aVar.h(30, this.I);
            String str14 = this.f219014J;
            if (str14 != null) {
                aVar.j(31, str14);
            }
            z zVar2 = this.K;
            if (zVar2 != null) {
                aVar.i(32, zVar2.computeSize());
                this.K.writeFields(aVar);
            }
            String str15 = this.L;
            if (str15 != null) {
                aVar.j(33, str15);
            }
            aVar.g(34, 2, this.M);
            aVar.g(35, 1, this.N);
            aVar.h(37, this.P);
            String str16 = this.Q;
            if (str16 != null) {
                aVar.j(38, str16);
            }
            aVar.g(39, 8, linkedList);
            aVar.h(40, this.S);
            aVar.a(41, this.T);
            return 0;
        }
        if (i16 == 1) {
            int iC = gl5.a.c(1, this.f219015d) + 0 + gl5.a.c(2, this.f219016e) + gl5.a.e(3, this.f219017f);
            o0 o0Var2 = this.f219018g;
            if (o0Var2 != null) {
                iC += gl5.a.i(4, o0Var2.computeSize());
            }
            String str17 = this.f219019h;
            if (str17 != null) {
                iC += gl5.a.j(5, str17);
            }
            String str18 = this.f219020i;
            if (str18 != null) {
                iC += gl5.a.j(6, str18);
            }
            String str19 = this.f219021m;
            if (str19 != null) {
                iC += gl5.a.j(7, str19);
            }
            String str20 = this.f219022n;
            if (str20 != null) {
                iC += gl5.a.j(8, str20);
            }
            int iE = iC + gl5.a.e(9, this.f219023o);
            String str21 = this.f219024p;
            if (str21 != null) {
                iE += gl5.a.j(10, str21);
            }
            int iE2 = iE + gl5.a.e(11, this.f219025q) + gl5.a.e(12, this.f219026r);
            String str22 = this.f219027s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            String str23 = this.f219028t;
            if (str23 != null) {
                iE2 += gl5.a.j(14, str23);
            }
            int iH = iE2 + gl5.a.h(15, this.f219029u) + gl5.a.e(16, this.f219030v) + gl5.a.e(17, this.f219031w);
            String str24 = this.f219032x;
            if (str24 != null) {
                iH += gl5.a.j(18, str24);
            }
            z zVar3 = this.f219033y;
            if (zVar3 != null) {
                iH += gl5.a.i(20, zVar3.computeSize());
            }
            int iE3 = iH + gl5.a.e(21, this.f219034z) + gl5.a.e(22, this.A) + gl5.a.e(23, this.B);
            String str25 = this.C;
            if (str25 != null) {
                iE3 += gl5.a.j(24, str25);
            }
            String str26 = this.D;
            if (str26 != null) {
                iE3 += gl5.a.j(25, str26);
            }
            int iE4 = iE3 + gl5.a.e(26, this.E);
            String str27 = this.F;
            if (str27 != null) {
                iE4 += gl5.a.j(27, str27);
            }
            String str28 = this.G;
            if (str28 != null) {
                iE4 += gl5.a.j(28, str28);
            }
            String str29 = this.H;
            if (str29 != null) {
                iE4 += gl5.a.j(29, str29);
            }
            int iH2 = iE4 + gl5.a.h(30, this.I);
            String str30 = this.f219014J;
            if (str30 != null) {
                iH2 += gl5.a.j(31, str30);
            }
            z zVar4 = this.K;
            if (zVar4 != null) {
                iH2 += gl5.a.i(32, zVar4.computeSize());
            }
            String str31 = this.L;
            if (str31 != null) {
                iH2 += gl5.a.j(33, str31);
            }
            int iG = iH2 + gl5.a.g(34, 2, this.M) + gl5.a.g(35, 1, this.N) + gl5.a.h(37, this.P);
            String str32 = this.Q;
            if (str32 != null) {
                iG += gl5.a.j(38, str32);
            }
            return iG + gl5.a.g(39, 8, linkedList) + gl5.a.h(40, this.S) + gl5.a.a(41, this.T);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.M.clear();
            this.N.clear();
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
        b0 b0Var = (b0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b0Var.f219015d = aVar3.e(iIntValue);
                return 0;
            case 2:
                b0Var.f219016e = aVar3.e(iIntValue);
                return 0;
            case 3:
                b0Var.f219017f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o0 o0Var3 = new o0();
                    if (bArr2 != null && bArr2.length > 0) {
                        o0Var3.parseFrom(bArr2);
                    }
                    b0Var.f219018g = o0Var3;
                }
                return 0;
            case 5:
                b0Var.f219019h = aVar3.k(iIntValue);
                return 0;
            case 6:
                b0Var.f219020i = aVar3.k(iIntValue);
                return 0;
            case 7:
                b0Var.f219021m = aVar3.k(iIntValue);
                return 0;
            case 8:
                b0Var.f219022n = aVar3.k(iIntValue);
                return 0;
            case 9:
                b0Var.f219023o = aVar3.g(iIntValue);
                return 0;
            case 10:
                b0Var.f219024p = aVar3.k(iIntValue);
                return 0;
            case 11:
                b0Var.f219025q = aVar3.g(iIntValue);
                return 0;
            case 12:
                b0Var.f219026r = aVar3.g(iIntValue);
                return 0;
            case 13:
                b0Var.f219027s = aVar3.k(iIntValue);
                return 0;
            case 14:
                b0Var.f219028t = aVar3.k(iIntValue);
                return 0;
            case 15:
                b0Var.f219029u = aVar3.i(iIntValue);
                return 0;
            case 16:
                b0Var.f219030v = aVar3.g(iIntValue);
                return 0;
            case 17:
                b0Var.f219031w = aVar3.g(iIntValue);
                return 0;
            case 18:
                b0Var.f219032x = aVar3.k(iIntValue);
                return 0;
            case 19:
            case 36:
            default:
                return -1;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    z zVar5 = new z();
                    if (bArr3 != null && bArr3.length > 0) {
                        zVar5.parseFrom(bArr3);
                    }
                    b0Var.f219033y = zVar5;
                }
                return 0;
            case 21:
                b0Var.f219034z = aVar3.g(iIntValue);
                return 0;
            case 22:
                b0Var.A = aVar3.g(iIntValue);
                return 0;
            case 23:
                b0Var.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                b0Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                b0Var.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                b0Var.E = aVar3.g(iIntValue);
                return 0;
            case 27:
                b0Var.F = aVar3.k(iIntValue);
                return 0;
            case 28:
                b0Var.G = aVar3.k(iIntValue);
                return 0;
            case 29:
                b0Var.H = aVar3.k(iIntValue);
                return 0;
            case 30:
                b0Var.I = aVar3.i(iIntValue);
                return 0;
            case 31:
                b0Var.f219014J = aVar3.k(iIntValue);
                return 0;
            case 32:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    z zVar6 = new z();
                    if (bArr4 != null && bArr4.length > 0) {
                        zVar6.parseFrom(bArr4);
                    }
                    b0Var.K = zVar6;
                }
                return 0;
            case 33:
                b0Var.L = aVar3.k(iIntValue);
                return 0;
            case 34:
                b0Var.M.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 35:
                b0Var.N.add(aVar3.k(iIntValue));
                return 0;
            case 37:
                b0Var.P = aVar3.i(iIntValue);
                return 0;
            case 38:
                b0Var.Q = aVar3.k(iIntValue);
                return 0;
            case 39:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    m0 m0Var = new m0();
                    if (bArr5 != null && bArr5.length > 0) {
                        m0Var.parseFrom(bArr5);
                    }
                    b0Var.R.add(m0Var);
                }
                return 0;
            case 40:
                b0Var.S = aVar3.i(iIntValue);
                return 0;
            case 41:
                b0Var.T = aVar3.c(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Double dValueOf = Double.valueOf(this.f219015d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "longitude", dValueOf, false);
            eVar.d(jSONObject, "latitude", Double.valueOf(this.f219016e), false);
            eVar.d(jSONObject, "mediaType", Integer.valueOf(this.f219017f), false);
            eVar.d(jSONObject, "topicInfo", this.f219018g, false);
            eVar.d(jSONObject, "mediaUrl", this.f219019h, false);
            eVar.d(jSONObject, "mediaAesKey", this.f219020i, false);
            eVar.d(jSONObject, "mediaThumbUrl", this.f219021m, false);
            eVar.d(jSONObject, "mediaThumbAesKey", this.f219022n, false);
            eVar.d(jSONObject, "visibility", Integer.valueOf(this.f219023o), false);
            eVar.d(jSONObject, "description", this.f219024p, false);
            eVar.d(jSONObject, "createTime", Integer.valueOf(this.f219025q), false);
            eVar.d(jSONObject, "expireTime", Integer.valueOf(this.f219026r), false);
            eVar.d(jSONObject, "poiId", this.f219027s, false);
            eVar.d(jSONObject, "poiName", this.f219028t, false);
            eVar.d(jSONObject, "option", Long.valueOf(this.f219029u), false);
            eVar.d(jSONObject, "mediaWidth", Integer.valueOf(this.f219030v), false);
            eVar.d(jSONObject, "mediaHeight", Integer.valueOf(this.f219031w), false);
            eVar.d(jSONObject, "backgroundId", this.f219032x, false);
            eVar.d(jSONObject, "emojiInfo", this.f219033y, false);
            eVar.d(jSONObject, "modifyTime", Integer.valueOf(this.f219034z), false);
            eVar.d(jSONObject, "modifyCount", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "serverCreateTime", Integer.valueOf(this.B), false);
            eVar.d(jSONObject, "referenceUsername", this.C, false);
            eVar.d(jSONObject, "referenceTextStatusId", this.D, false);
            eVar.d(jSONObject, "sceneType", Integer.valueOf(this.E), false);
            eVar.d(jSONObject, "duplicateUsername", this.F, false);
            eVar.d(jSONObject, "duplicateTextStatusId", this.G, false);
            eVar.d(jSONObject, "brand_key_info", this.H, false);
            eVar.d(jSONObject, "profile_seq", Long.valueOf(this.I), false);
            eVar.d(jSONObject, MimeTypes.BASE_TYPE_TEXT, this.f219014J, false);
            eVar.d(jSONObject, "emoji", this.K, false);
            eVar.d(jSONObject, "clientMsgId", this.L, false);
            eVar.d(jSONObject, "blackContactLabelIds", this.M, false);
            eVar.d(jSONObject, "blackContactUsernames", this.N, false);
            eVar.d(jSONObject, "enter_scene", Long.valueOf(this.P), false);
            eVar.d(jSONObject, "city", this.Q, false);
            eVar.d(jSONObject, "medias", this.R, false);
            eVar.d(jSONObject, "media_duration_ms", Long.valueOf(this.S), false);
            eVar.d(jSONObject, "has_hb", Boolean.valueOf(this.T), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
