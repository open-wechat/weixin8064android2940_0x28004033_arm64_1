package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class s94 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f409716d;

    /* renamed from: e, reason: collision with root package name */
    public int f409717e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f409718f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f409719g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f409720h;

    /* renamed from: i, reason: collision with root package name */
    public int f409721i;

    /* renamed from: m, reason: collision with root package name */
    public oh5 f409722m;

    /* renamed from: n, reason: collision with root package name */
    public oh5 f409723n;

    /* renamed from: o, reason: collision with root package name */
    public oh5 f409724o;

    /* renamed from: p, reason: collision with root package name */
    public int f409725p;

    /* renamed from: q, reason: collision with root package name */
    public String f409726q;

    /* renamed from: r, reason: collision with root package name */
    public String f409727r;

    /* renamed from: s, reason: collision with root package name */
    public String f409728s;

    /* renamed from: t, reason: collision with root package name */
    public int f409729t;

    /* renamed from: u, reason: collision with root package name */
    public int f409730u;

    /* renamed from: v, reason: collision with root package name */
    public String f409731v;

    /* renamed from: w, reason: collision with root package name */
    public String f409732w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s94)) {
            return false;
        }
        s94 s94Var = (s94) fVar;
        return oy0.f.a(this.f409716d, s94Var.f409716d) && oy0.f.a(Integer.valueOf(this.f409717e), Integer.valueOf(s94Var.f409717e)) && oy0.f.a(this.f409718f, s94Var.f409718f) && oy0.f.a(this.f409719g, s94Var.f409719g) && oy0.f.a(this.f409720h, s94Var.f409720h) && oy0.f.a(Integer.valueOf(this.f409721i), Integer.valueOf(s94Var.f409721i)) && oy0.f.a(this.f409722m, s94Var.f409722m) && oy0.f.a(this.f409723n, s94Var.f409723n) && oy0.f.a(this.f409724o, s94Var.f409724o) && oy0.f.a(Integer.valueOf(this.f409725p), Integer.valueOf(s94Var.f409725p)) && oy0.f.a(this.f409726q, s94Var.f409726q) && oy0.f.a(this.f409727r, s94Var.f409727r) && oy0.f.a(this.f409728s, s94Var.f409728s) && oy0.f.a(Integer.valueOf(this.f409729t), Integer.valueOf(s94Var.f409729t)) && oy0.f.a(Integer.valueOf(this.f409730u), Integer.valueOf(s94Var.f409730u)) && oy0.f.a(this.f409731v, s94Var.f409731v) && oy0.f.a(this.f409732w, s94Var.f409732w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f409716d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f409716d.writeFields(aVar);
            }
            aVar.e(2, this.f409717e);
            oh5 oh5Var2 = this.f409718f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f409718f.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f409719g;
            if (oh5Var3 != null) {
                aVar.i(4, oh5Var3.computeSize());
                this.f409719g.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f409720h;
            if (oh5Var4 != null) {
                aVar.i(5, oh5Var4.computeSize());
                this.f409720h.writeFields(aVar);
            }
            aVar.e(6, this.f409721i);
            oh5 oh5Var5 = this.f409722m;
            if (oh5Var5 != null) {
                aVar.i(9, oh5Var5.computeSize());
                this.f409722m.writeFields(aVar);
            }
            oh5 oh5Var6 = this.f409723n;
            if (oh5Var6 != null) {
                aVar.i(10, oh5Var6.computeSize());
                this.f409723n.writeFields(aVar);
            }
            oh5 oh5Var7 = this.f409724o;
            if (oh5Var7 != null) {
                aVar.i(11, oh5Var7.computeSize());
                this.f409724o.writeFields(aVar);
            }
            aVar.e(12, this.f409725p);
            String str = this.f409726q;
            if (str != null) {
                aVar.j(13, str);
            }
            String str2 = this.f409727r;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            String str3 = this.f409728s;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            aVar.e(16, this.f409729t);
            aVar.e(17, this.f409730u);
            String str4 = this.f409731v;
            if (str4 != null) {
                aVar.j(18, str4);
            }
            String str5 = this.f409732w;
            if (str5 != null) {
                aVar.j(19, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var8 = this.f409716d;
            int i17 = (oh5Var8 != null ? gl5.a.i(1, oh5Var8.computeSize()) + 0 : 0) + gl5.a.e(2, this.f409717e);
            oh5 oh5Var9 = this.f409718f;
            if (oh5Var9 != null) {
                i17 += gl5.a.i(3, oh5Var9.computeSize());
            }
            oh5 oh5Var10 = this.f409719g;
            if (oh5Var10 != null) {
                i17 += gl5.a.i(4, oh5Var10.computeSize());
            }
            oh5 oh5Var11 = this.f409720h;
            if (oh5Var11 != null) {
                i17 += gl5.a.i(5, oh5Var11.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f409721i);
            oh5 oh5Var12 = this.f409722m;
            if (oh5Var12 != null) {
                iE += gl5.a.i(9, oh5Var12.computeSize());
            }
            oh5 oh5Var13 = this.f409723n;
            if (oh5Var13 != null) {
                iE += gl5.a.i(10, oh5Var13.computeSize());
            }
            oh5 oh5Var14 = this.f409724o;
            if (oh5Var14 != null) {
                iE += gl5.a.i(11, oh5Var14.computeSize());
            }
            int iE2 = iE + gl5.a.e(12, this.f409725p);
            String str6 = this.f409726q;
            if (str6 != null) {
                iE2 += gl5.a.j(13, str6);
            }
            String str7 = this.f409727r;
            if (str7 != null) {
                iE2 += gl5.a.j(14, str7);
            }
            String str8 = this.f409728s;
            if (str8 != null) {
                iE2 += gl5.a.j(15, str8);
            }
            int iE3 = iE2 + gl5.a.e(16, this.f409729t) + gl5.a.e(17, this.f409730u);
            String str9 = this.f409731v;
            if (str9 != null) {
                iE3 += gl5.a.j(18, str9);
            }
            String str10 = this.f409732w;
            return str10 != null ? iE3 + gl5.a.j(19, str10) : iE3;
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
        s94 s94Var = (s94) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var15 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var15.b(bArr);
                    }
                    s94Var.f409716d = oh5Var15;
                }
                return 0;
            case 2:
                s94Var.f409717e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var16 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var16.b(bArr2);
                    }
                    s94Var.f409718f = oh5Var16;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var17 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var17.b(bArr3);
                    }
                    s94Var.f409719g = oh5Var17;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var18 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var18.b(bArr4);
                    }
                    s94Var.f409720h = oh5Var18;
                }
                return 0;
            case 6:
                s94Var.f409721i = aVar3.g(iIntValue);
                return 0;
            case 7:
            case 8:
            default:
                return -1;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    oh5 oh5Var19 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var19.b(bArr5);
                    }
                    s94Var.f409722m = oh5Var19;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    oh5 oh5Var20 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var20.b(bArr6);
                    }
                    s94Var.f409723n = oh5Var20;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    oh5 oh5Var21 = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var21.b(bArr7);
                    }
                    s94Var.f409724o = oh5Var21;
                }
                return 0;
            case 12:
                s94Var.f409725p = aVar3.g(iIntValue);
                return 0;
            case 13:
                s94Var.f409726q = aVar3.k(iIntValue);
                return 0;
            case 14:
                s94Var.f409727r = aVar3.k(iIntValue);
                return 0;
            case 15:
                s94Var.f409728s = aVar3.k(iIntValue);
                return 0;
            case 16:
                s94Var.f409729t = aVar3.g(iIntValue);
                return 0;
            case 17:
                s94Var.f409730u = aVar3.g(iIntValue);
                return 0;
            case 18:
                s94Var.f409731v = aVar3.k(iIntValue);
                return 0;
            case 19:
                s94Var.f409732w = aVar3.k(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oh5 oh5Var = this.f409716d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "MemberName", oh5Var, false);
            eVar.d(jSONObject, "MemberStatus", Integer.valueOf(this.f409717e), false);
            eVar.d(jSONObject, "NickName", this.f409718f, false);
            eVar.d(jSONObject, "PYInitial", this.f409719g, false);
            eVar.d(jSONObject, "QuanPin", this.f409720h, false);
            eVar.d(jSONObject, "Sex", Integer.valueOf(this.f409721i), false);
            eVar.d(jSONObject, "Remark", this.f409722m, false);
            eVar.d(jSONObject, "RemarkPYInitial", this.f409723n, false);
            eVar.d(jSONObject, "RemarkQuanPin", this.f409724o, false);
            eVar.d(jSONObject, "ContactType", Integer.valueOf(this.f409725p), false);
            eVar.d(jSONObject, "Province", this.f409726q, false);
            eVar.d(jSONObject, "City", this.f409727r, false);
            eVar.d(jSONObject, "Signature", this.f409728s, false);
            eVar.d(jSONObject, "PersonalCard", Integer.valueOf(this.f409729t), false);
            eVar.d(jSONObject, "VerifyFlag", Integer.valueOf(this.f409730u), false);
            eVar.d(jSONObject, "VerifyInfo", this.f409731v, false);
            eVar.d(jSONObject, "Country", this.f409732w, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
