package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class lh6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404064d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f404065e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f404066f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f404067g;

    /* renamed from: h, reason: collision with root package name */
    public int f404068h;

    /* renamed from: i, reason: collision with root package name */
    public int f404069i;

    /* renamed from: m, reason: collision with root package name */
    public int f404070m;

    /* renamed from: n, reason: collision with root package name */
    public int f404071n;

    /* renamed from: o, reason: collision with root package name */
    public long f404072o;

    /* renamed from: p, reason: collision with root package name */
    public String f404073p;

    /* renamed from: q, reason: collision with root package name */
    public String f404074q;

    /* renamed from: r, reason: collision with root package name */
    public String f404075r;

    /* renamed from: s, reason: collision with root package name */
    public int f404076s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lh6)) {
            return false;
        }
        lh6 lh6Var = (lh6) fVar;
        return oy0.f.a(this.BaseResponse, lh6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404064d), Integer.valueOf(lh6Var.f404064d)) && oy0.f.a(this.f404065e, lh6Var.f404065e) && oy0.f.a(this.f404066f, lh6Var.f404066f) && oy0.f.a(this.f404067g, lh6Var.f404067g) && oy0.f.a(Integer.valueOf(this.f404068h), Integer.valueOf(lh6Var.f404068h)) && oy0.f.a(Integer.valueOf(this.f404069i), Integer.valueOf(lh6Var.f404069i)) && oy0.f.a(Integer.valueOf(this.f404070m), Integer.valueOf(lh6Var.f404070m)) && oy0.f.a(Integer.valueOf(this.f404071n), Integer.valueOf(lh6Var.f404071n)) && oy0.f.a(Long.valueOf(this.f404072o), Long.valueOf(lh6Var.f404072o)) && oy0.f.a(this.f404073p, lh6Var.f404073p) && oy0.f.a(this.f404074q, lh6Var.f404074q) && oy0.f.a(this.f404075r, lh6Var.f404075r) && oy0.f.a(Integer.valueOf(this.f404076s), Integer.valueOf(lh6Var.f404076s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404064d);
            oh5 oh5Var = this.f404065e;
            if (oh5Var != null) {
                aVar.i(3, oh5Var.computeSize());
                this.f404065e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f404066f;
            if (oh5Var2 != null) {
                aVar.i(4, oh5Var2.computeSize());
                this.f404066f.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f404067g;
            if (oh5Var3 != null) {
                aVar.i(5, oh5Var3.computeSize());
                this.f404067g.writeFields(aVar);
            }
            aVar.e(6, this.f404068h);
            aVar.e(7, this.f404069i);
            aVar.e(8, this.f404070m);
            aVar.e(9, this.f404071n);
            aVar.h(10, this.f404072o);
            String str = this.f404073p;
            if (str != null) {
                aVar.j(11, str);
            }
            String str2 = this.f404074q;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f404075r;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            aVar.e(14, this.f404076s);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f404064d);
            oh5 oh5Var4 = this.f404065e;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(3, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f404066f;
            if (oh5Var5 != null) {
                i17 += gl5.a.i(4, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f404067g;
            if (oh5Var6 != null) {
                i17 += gl5.a.i(5, oh5Var6.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f404068h) + gl5.a.e(7, this.f404069i) + gl5.a.e(8, this.f404070m) + gl5.a.e(9, this.f404071n) + gl5.a.h(10, this.f404072o);
            String str4 = this.f404073p;
            if (str4 != null) {
                iE += gl5.a.j(11, str4);
            }
            String str5 = this.f404074q;
            if (str5 != null) {
                iE += gl5.a.j(12, str5);
            }
            String str6 = this.f404075r;
            if (str6 != null) {
                iE += gl5.a.j(13, str6);
            }
            return iE + gl5.a.e(14, this.f404076s);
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
        lh6 lh6Var = (lh6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    lh6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                lh6Var.f404064d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var7 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var7.b(bArr2);
                    }
                    lh6Var.f404065e = oh5Var7;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var8 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var8.b(bArr3);
                    }
                    lh6Var.f404066f = oh5Var8;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oh5 oh5Var9 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var9.b(bArr4);
                    }
                    lh6Var.f404067g = oh5Var9;
                }
                return 0;
            case 6:
                lh6Var.f404068h = aVar3.g(iIntValue);
                return 0;
            case 7:
                lh6Var.f404069i = aVar3.g(iIntValue);
                return 0;
            case 8:
                lh6Var.f404070m = aVar3.g(iIntValue);
                return 0;
            case 9:
                lh6Var.f404071n = aVar3.g(iIntValue);
                return 0;
            case 10:
                lh6Var.f404072o = aVar3.i(iIntValue);
                return 0;
            case 11:
                lh6Var.f404073p = aVar3.k(iIntValue);
                return 0;
            case 12:
                lh6Var.f404074q = aVar3.k(iIntValue);
                return 0;
            case 13:
                lh6Var.f404075r = aVar3.k(iIntValue);
                return 0;
            case 14:
                lh6Var.f404076s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "MsgId", Integer.valueOf(this.f404064d), false);
            eVar.d(jSONObject, "ClientImgId", this.f404065e, false);
            eVar.d(jSONObject, "FromUserName", this.f404066f, false);
            eVar.d(jSONObject, "ToUserName", this.f404067g, false);
            eVar.d(jSONObject, "TotalLen", Integer.valueOf(this.f404068h), false);
            eVar.d(jSONObject, "StartPos", Integer.valueOf(this.f404069i), false);
            eVar.d(jSONObject, "DataLen", Integer.valueOf(this.f404070m), false);
            eVar.d(jSONObject, "CreateTime", Integer.valueOf(this.f404071n), false);
            eVar.d(jSONObject, "NewMsgId", Long.valueOf(this.f404072o), false);
            eVar.d(jSONObject, "AESKey", this.f404073p, false);
            eVar.d(jSONObject, "FileId", this.f404074q, false);
            eVar.d(jSONObject, "MsgSource", this.f404075r, false);
            eVar.d(jSONObject, "ActionFlag", Integer.valueOf(this.f404076s), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
