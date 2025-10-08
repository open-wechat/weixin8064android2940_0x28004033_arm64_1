package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class vg extends df5 {
    public ju5 A;
    public fi4 B;
    public String C;
    public String D;
    public String E;
    public int F;
    public String G;
    public String H;
    public String I;

    /* renamed from: d */
    public String f412474d;

    /* renamed from: e */
    public String f412475e;

    /* renamed from: f */
    public int f412476f;

    /* renamed from: g */
    public String f412477g;

    /* renamed from: h */
    public int f412478h;

    /* renamed from: i */
    public String f412479i;

    /* renamed from: m */
    public String f412480m;

    /* renamed from: n */
    public int f412481n;

    /* renamed from: o */
    public String f412482o;

    /* renamed from: p */
    public String f412483p;

    /* renamed from: q */
    public nh5 f412484q;

    /* renamed from: r */
    public String f412485r;

    /* renamed from: s */
    public int f412486s;

    /* renamed from: t */
    public int f412487t;

    /* renamed from: u */
    public String f412488u;

    /* renamed from: v */
    public int f412489v;

    /* renamed from: w */
    public String f412490w;

    /* renamed from: x */
    public nh5 f412491x;

    /* renamed from: y */
    public nh5 f412492y;

    /* renamed from: z */
    public String f412493z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vg)) {
            return false;
        }
        vg vgVar = (vg) fVar;
        return oy0.f.a(this.BaseRequest, vgVar.BaseRequest) && oy0.f.a(this.f412474d, vgVar.f412474d) && oy0.f.a(this.f412475e, vgVar.f412475e) && oy0.f.a(Integer.valueOf(this.f412476f), Integer.valueOf(vgVar.f412476f)) && oy0.f.a(this.f412477g, vgVar.f412477g) && oy0.f.a(Integer.valueOf(this.f412478h), Integer.valueOf(vgVar.f412478h)) && oy0.f.a(this.f412479i, vgVar.f412479i) && oy0.f.a(this.f412480m, vgVar.f412480m) && oy0.f.a(Integer.valueOf(this.f412481n), Integer.valueOf(vgVar.f412481n)) && oy0.f.a(this.f412482o, vgVar.f412482o) && oy0.f.a(this.f412483p, vgVar.f412483p) && oy0.f.a(this.f412484q, vgVar.f412484q) && oy0.f.a(this.f412485r, vgVar.f412485r) && oy0.f.a(Integer.valueOf(this.f412486s), Integer.valueOf(vgVar.f412486s)) && oy0.f.a(Integer.valueOf(this.f412487t), Integer.valueOf(vgVar.f412487t)) && oy0.f.a(this.f412488u, vgVar.f412488u) && oy0.f.a(Integer.valueOf(this.f412489v), Integer.valueOf(vgVar.f412489v)) && oy0.f.a(this.f412490w, vgVar.f412490w) && oy0.f.a(this.f412491x, vgVar.f412491x) && oy0.f.a(this.f412492y, vgVar.f412492y) && oy0.f.a(this.f412493z, vgVar.f412493z) && oy0.f.a(this.A, vgVar.A) && oy0.f.a(this.B, vgVar.B) && oy0.f.a(this.C, vgVar.C) && oy0.f.a(this.D, vgVar.D) && oy0.f.a(this.E, vgVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(vgVar.F)) && oy0.f.a(this.G, vgVar.G) && oy0.f.a(this.H, vgVar.H) && oy0.f.a(this.I, vgVar.I);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f412474d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412475e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f412476f);
            String str3 = this.f412477g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f412478h);
            String str4 = this.f412479i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f412480m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f412481n);
            String str6 = this.f412482o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f412483p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            nh5 nh5Var = this.f412484q;
            if (nh5Var != null) {
                aVar.i(12, nh5Var.computeSize());
                this.f412484q.writeFields(aVar);
            }
            String str8 = this.f412485r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f412486s);
            aVar.e(15, this.f412487t);
            String str9 = this.f412488u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            aVar.e(17, this.f412489v);
            String str10 = this.f412490w;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            nh5 nh5Var2 = this.f412491x;
            if (nh5Var2 != null) {
                aVar.i(19, nh5Var2.computeSize());
                this.f412491x.writeFields(aVar);
            }
            nh5 nh5Var3 = this.f412492y;
            if (nh5Var3 != null) {
                aVar.i(20, nh5Var3.computeSize());
                this.f412492y.writeFields(aVar);
            }
            String str11 = this.f412493z;
            if (str11 != null) {
                aVar.j(21, str11);
            }
            ju5 ju5Var = this.A;
            if (ju5Var != null) {
                aVar.i(22, ju5Var.computeSize());
                this.A.writeFields(aVar);
            }
            fi4 fi4Var = this.B;
            if (fi4Var != null) {
                aVar.i(23, fi4Var.computeSize());
                this.B.writeFields(aVar);
            }
            String str12 = this.C;
            if (str12 != null) {
                aVar.j(24, str12);
            }
            String str13 = this.D;
            if (str13 != null) {
                aVar.j(25, str13);
            }
            String str14 = this.E;
            if (str14 != null) {
                aVar.j(26, str14);
            }
            aVar.e(27, this.F);
            String str15 = this.G;
            if (str15 != null) {
                aVar.j(29, str15);
            }
            String str16 = this.H;
            if (str16 != null) {
                aVar.j(30, str16);
            }
            String str17 = this.I;
            if (str17 != null) {
                aVar.j(31, str17);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str18 = this.f412474d;
            if (str18 != null) {
                i17 += gl5.a.j(2, str18);
            }
            String str19 = this.f412475e;
            if (str19 != null) {
                i17 += gl5.a.j(3, str19);
            }
            int iE = i17 + gl5.a.e(4, this.f412476f);
            String str20 = this.f412477g;
            if (str20 != null) {
                iE += gl5.a.j(5, str20);
            }
            int iE2 = iE + gl5.a.e(6, this.f412478h);
            String str21 = this.f412479i;
            if (str21 != null) {
                iE2 += gl5.a.j(7, str21);
            }
            String str22 = this.f412480m;
            if (str22 != null) {
                iE2 += gl5.a.j(8, str22);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f412481n);
            String str23 = this.f412482o;
            if (str23 != null) {
                iE3 += gl5.a.j(10, str23);
            }
            String str24 = this.f412483p;
            if (str24 != null) {
                iE3 += gl5.a.j(11, str24);
            }
            nh5 nh5Var4 = this.f412484q;
            if (nh5Var4 != null) {
                iE3 += gl5.a.i(12, nh5Var4.computeSize());
            }
            String str25 = this.f412485r;
            if (str25 != null) {
                iE3 += gl5.a.j(13, str25);
            }
            int iE4 = iE3 + gl5.a.e(14, this.f412486s) + gl5.a.e(15, this.f412487t);
            String str26 = this.f412488u;
            if (str26 != null) {
                iE4 += gl5.a.j(16, str26);
            }
            int iE5 = iE4 + gl5.a.e(17, this.f412489v);
            String str27 = this.f412490w;
            if (str27 != null) {
                iE5 += gl5.a.j(18, str27);
            }
            nh5 nh5Var5 = this.f412491x;
            if (nh5Var5 != null) {
                iE5 += gl5.a.i(19, nh5Var5.computeSize());
            }
            nh5 nh5Var6 = this.f412492y;
            if (nh5Var6 != null) {
                iE5 += gl5.a.i(20, nh5Var6.computeSize());
            }
            String str28 = this.f412493z;
            if (str28 != null) {
                iE5 += gl5.a.j(21, str28);
            }
            ju5 ju5Var2 = this.A;
            if (ju5Var2 != null) {
                iE5 += gl5.a.i(22, ju5Var2.computeSize());
            }
            fi4 fi4Var2 = this.B;
            if (fi4Var2 != null) {
                iE5 += gl5.a.i(23, fi4Var2.computeSize());
            }
            String str29 = this.C;
            if (str29 != null) {
                iE5 += gl5.a.j(24, str29);
            }
            String str30 = this.D;
            if (str30 != null) {
                iE5 += gl5.a.j(25, str30);
            }
            String str31 = this.E;
            if (str31 != null) {
                iE5 += gl5.a.j(26, str31);
            }
            int iE6 = iE5 + gl5.a.e(27, this.F);
            String str32 = this.G;
            if (str32 != null) {
                iE6 += gl5.a.j(29, str32);
            }
            String str33 = this.H;
            if (str33 != null) {
                iE6 += gl5.a.j(30, str33);
            }
            String str34 = this.I;
            return str34 != null ? iE6 + gl5.a.j(31, str34) : iE6;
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
        vg vgVar = (vg) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    vgVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vgVar.f412474d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vgVar.f412475e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vgVar.f412476f = aVar3.g(iIntValue);
                return 0;
            case 5:
                vgVar.f412477g = aVar3.k(iIntValue);
                return 0;
            case 6:
                vgVar.f412478h = aVar3.g(iIntValue);
                return 0;
            case 7:
                vgVar.f412479i = aVar3.k(iIntValue);
                return 0;
            case 8:
                vgVar.f412480m = aVar3.k(iIntValue);
                return 0;
            case 9:
                vgVar.f412481n = aVar3.g(iIntValue);
                return 0;
            case 10:
                vgVar.f412482o = aVar3.k(iIntValue);
                return 0;
            case 11:
                vgVar.f412483p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var7 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var7.b(bArr2);
                    }
                    vgVar.f412484q = nh5Var7;
                }
                return 0;
            case 13:
                vgVar.f412485r = aVar3.k(iIntValue);
                return 0;
            case 14:
                vgVar.f412486s = aVar3.g(iIntValue);
                return 0;
            case 15:
                vgVar.f412487t = aVar3.g(iIntValue);
                return 0;
            case 16:
                vgVar.f412488u = aVar3.k(iIntValue);
                return 0;
            case 17:
                vgVar.f412489v = aVar3.g(iIntValue);
                return 0;
            case 18:
                vgVar.f412490w = aVar3.k(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var8 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var8.b(bArr3);
                    }
                    vgVar.f412491x = nh5Var8;
                }
                return 0;
            case 20:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var9 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var9.b(bArr4);
                    }
                    vgVar.f412492y = nh5Var9;
                }
                return 0;
            case 21:
                vgVar.f412493z = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ju5 ju5Var3 = new ju5();
                    if (bArr5 != null && bArr5.length > 0) {
                        ju5Var3.parseFrom(bArr5);
                    }
                    vgVar.A = ju5Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    fi4 fi4Var3 = new fi4();
                    if (bArr6 != null && bArr6.length > 0) {
                        fi4Var3.parseFrom(bArr6);
                    }
                    vgVar.B = fi4Var3;
                }
                return 0;
            case 24:
                vgVar.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                vgVar.D = aVar3.k(iIntValue);
                return 0;
            case 26:
                vgVar.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                vgVar.F = aVar3.g(iIntValue);
                return 0;
            case 28:
            default:
                return -1;
            case 29:
                vgVar.G = aVar3.k(iIntValue);
                return 0;
            case 30:
                vgVar.H = aVar3.k(iIntValue);
                return 0;
            case 31:
                vgVar.I = aVar3.k(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "UserName", this.f412474d, false);
            eVar.d(jSONObject, "Mobile", this.f412475e, false);
            eVar.d(jSONObject, "Opcode", Integer.valueOf(this.f412476f), false);
            eVar.d(jSONObject, "Verifycode", this.f412477g, false);
            eVar.d(jSONObject, "DialFlag", Integer.valueOf(this.f412478h), false);
            eVar.d(jSONObject, "DialLang", this.f412479i, false);
            eVar.d(jSONObject, "AuthTicket", this.f412480m, false);
            eVar.d(jSONObject, "ForceReg", Integer.valueOf(this.f412481n), false);
            eVar.d(jSONObject, "SafeDeviceName", this.f412482o, false);
            eVar.d(jSONObject, "SafeDeviceType", this.f412483p, false);
            eVar.d(jSONObject, "RandomEncryKey", this.f412484q, false);
            eVar.d(jSONObject, "Language", this.f412485r, false);
            eVar.d(jSONObject, "InputMobileRetrys", Integer.valueOf(this.f412486s), false);
            eVar.d(jSONObject, "AdjustRet", Integer.valueOf(this.f412487t), false);
            eVar.d(jSONObject, "ClientSeqID", this.f412488u, false);
            eVar.d(jSONObject, "MobileCheckType", Integer.valueOf(this.f412489v), false);
            eVar.d(jSONObject, "RegSessionId", this.f412490w, false);
            eVar.d(jSONObject, "SpamBuffer", this.f412491x, false);
            eVar.d(jSONObject, "ExtSpamInfo", this.f412492y, false);
            eVar.d(jSONObject, "ThirdAppAuthTicket", this.f412493z, false);
            eVar.d(jSONObject, "SmsUpCheckExtInfo", this.A, false);
            eVar.d(jSONObject, "networkCheckExtInfo", this.B, false);
            eVar.d(jSONObject, "ExtRegUrl", this.C, false);
            eVar.d(jSONObject, "PolicyAgreementTicket", this.D, false);
            eVar.d(jSONObject, "VerifyTicket", this.E, false);
            eVar.d(jSONObject, "IsAffiliated", Integer.valueOf(this.F), false);
            eVar.d(jSONObject, "SimMobileMsgID", this.G, false);
            eVar.d(jSONObject, "authTargetUserName", this.H, false);
            eVar.d(jSONObject, "UserSelfShowName", this.I, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
