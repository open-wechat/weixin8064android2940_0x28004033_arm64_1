package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class sk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f409953d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f409954e;

    /* renamed from: f, reason: collision with root package name */
    public int f409955f;

    /* renamed from: g, reason: collision with root package name */
    public String f409956g;

    /* renamed from: h, reason: collision with root package name */
    public String f409957h;

    /* renamed from: i, reason: collision with root package name */
    public String f409958i;

    /* renamed from: m, reason: collision with root package name */
    public int f409959m;

    /* renamed from: n, reason: collision with root package name */
    public int f409960n;

    /* renamed from: o, reason: collision with root package name */
    public String f409961o;

    /* renamed from: p, reason: collision with root package name */
    public String f409962p;

    /* renamed from: q, reason: collision with root package name */
    public String f409963q;

    /* renamed from: r, reason: collision with root package name */
    public String f409964r;

    /* renamed from: s, reason: collision with root package name */
    public int f409965s;

    /* renamed from: t, reason: collision with root package name */
    public String f409966t;

    /* renamed from: u, reason: collision with root package name */
    public j70 f409967u;

    /* renamed from: v, reason: collision with root package name */
    public String f409968v;

    /* renamed from: w, reason: collision with root package name */
    public String f409969w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sk5)) {
            return false;
        }
        sk5 sk5Var = (sk5) fVar;
        return oy0.f.a(this.f409953d, sk5Var.f409953d) && oy0.f.a(this.f409954e, sk5Var.f409954e) && oy0.f.a(Integer.valueOf(this.f409955f), Integer.valueOf(sk5Var.f409955f)) && oy0.f.a(this.f409956g, sk5Var.f409956g) && oy0.f.a(this.f409957h, sk5Var.f409957h) && oy0.f.a(this.f409958i, sk5Var.f409958i) && oy0.f.a(Integer.valueOf(this.f409959m), Integer.valueOf(sk5Var.f409959m)) && oy0.f.a(Integer.valueOf(this.f409960n), Integer.valueOf(sk5Var.f409960n)) && oy0.f.a(this.f409961o, sk5Var.f409961o) && oy0.f.a(this.f409962p, sk5Var.f409962p) && oy0.f.a(this.f409963q, sk5Var.f409963q) && oy0.f.a(this.f409964r, sk5Var.f409964r) && oy0.f.a(Integer.valueOf(this.f409965s), Integer.valueOf(sk5Var.f409965s)) && oy0.f.a(this.f409966t, sk5Var.f409966t) && oy0.f.a(this.f409967u, sk5Var.f409967u) && oy0.f.a(this.f409968v, sk5Var.f409968v) && oy0.f.a(this.f409969w, sk5Var.f409969w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f409953d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f409953d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f409954e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f409954e.writeFields(aVar);
            }
            aVar.e(3, this.f409955f);
            String str = this.f409956g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409957h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f409958i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f409959m);
            aVar.e(8, this.f409960n);
            String str4 = this.f409961o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f409962p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f409963q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f409964r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.e(13, this.f409965s);
            String str8 = this.f409966t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            j70 j70Var = this.f409967u;
            if (j70Var != null) {
                aVar.i(15, j70Var.computeSize());
                this.f409967u.writeFields(aVar);
            }
            String str9 = this.f409968v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f409969w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f409953d;
            int i17 = oh5Var3 != null ? gl5.a.i(1, oh5Var3.computeSize()) + 0 : 0;
            oh5 oh5Var4 = this.f409954e;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(2, oh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f409955f);
            String str11 = this.f409956g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f409957h;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f409958i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            int iE2 = iE + gl5.a.e(7, this.f409959m) + gl5.a.e(8, this.f409960n);
            String str14 = this.f409961o;
            if (str14 != null) {
                iE2 += gl5.a.j(9, str14);
            }
            String str15 = this.f409962p;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f409963q;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            String str17 = this.f409964r;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f409965s);
            String str18 = this.f409966t;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            j70 j70Var2 = this.f409967u;
            if (j70Var2 != null) {
                iE3 += gl5.a.i(15, j70Var2.computeSize());
            }
            String str19 = this.f409968v;
            if (str19 != null) {
                iE3 += gl5.a.j(16, str19);
            }
            String str20 = this.f409969w;
            return str20 != null ? iE3 + gl5.a.j(17, str20) : iE3;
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
        sk5 sk5Var = (sk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var5 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var5.b(bArr);
                    }
                    sk5Var.f409953d = oh5Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var6 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var6.b(bArr2);
                    }
                    sk5Var.f409954e = oh5Var6;
                }
                return 0;
            case 3:
                sk5Var.f409955f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sk5Var.f409956g = aVar3.k(iIntValue);
                return 0;
            case 5:
                sk5Var.f409957h = aVar3.k(iIntValue);
                return 0;
            case 6:
                sk5Var.f409958i = aVar3.k(iIntValue);
                return 0;
            case 7:
                sk5Var.f409959m = aVar3.g(iIntValue);
                return 0;
            case 8:
                sk5Var.f409960n = aVar3.g(iIntValue);
                return 0;
            case 9:
                sk5Var.f409961o = aVar3.k(iIntValue);
                return 0;
            case 10:
                sk5Var.f409962p = aVar3.k(iIntValue);
                return 0;
            case 11:
                sk5Var.f409963q = aVar3.k(iIntValue);
                return 0;
            case 12:
                sk5Var.f409964r = aVar3.k(iIntValue);
                return 0;
            case 13:
                sk5Var.f409965s = aVar3.g(iIntValue);
                return 0;
            case 14:
                sk5Var.f409966t = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    j70 j70Var3 = new j70();
                    if (bArr3 != null && bArr3.length > 0) {
                        j70Var3.parseFrom(bArr3);
                    }
                    sk5Var.f409967u = j70Var3;
                }
                return 0;
            case 16:
                sk5Var.f409968v = aVar3.k(iIntValue);
                return 0;
            case 17:
                sk5Var.f409969w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oh5 oh5Var = this.f409953d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", oh5Var, false);
            eVar.d(jSONObject, "NickName", this.f409954e, false);
            eVar.d(jSONObject, "Sex", Integer.valueOf(this.f409955f), false);
            eVar.d(jSONObject, "Province", this.f409956g, false);
            eVar.d(jSONObject, "City", this.f409957h, false);
            eVar.d(jSONObject, "Signature", this.f409958i, false);
            eVar.d(jSONObject, "PersonalCard", Integer.valueOf(this.f409959m), false);
            eVar.d(jSONObject, "VerifyFlag", Integer.valueOf(this.f409960n), false);
            eVar.d(jSONObject, "VerifyInfo", this.f409961o, false);
            eVar.d(jSONObject, "Weibo", this.f409962p, false);
            eVar.d(jSONObject, "Alias", this.f409963q, false);
            eVar.d(jSONObject, "WeiboNickname", this.f409964r, false);
            eVar.d(jSONObject, "WeiboFlag", Integer.valueOf(this.f409965s), false);
            eVar.d(jSONObject, "Country", this.f409966t, false);
            eVar.d(jSONObject, "CustomizedInfo", this.f409967u, false);
            eVar.d(jSONObject, "BigHeadImgUrl", this.f409968v, false);
            eVar.d(jSONObject, "SmallHeadImgUrl", this.f409969w, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
