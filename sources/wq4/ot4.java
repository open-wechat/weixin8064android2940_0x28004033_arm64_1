package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ot4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406783d;

    /* renamed from: e, reason: collision with root package name */
    public z46 f406784e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f406785f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f406786g;

    /* renamed from: h, reason: collision with root package name */
    public String f406787h;

    /* renamed from: i, reason: collision with root package name */
    public String f406788i;

    /* renamed from: m, reason: collision with root package name */
    public z46 f406789m;

    /* renamed from: n, reason: collision with root package name */
    public String f406790n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ot4)) {
            return false;
        }
        ot4 ot4Var = (ot4) fVar;
        return oy0.f.a(this.BaseResponse, ot4Var.BaseResponse) && oy0.f.a(this.f406783d, ot4Var.f406783d) && oy0.f.a(this.f406784e, ot4Var.f406784e) && oy0.f.a(this.f406785f, ot4Var.f406785f) && oy0.f.a(this.f406786g, ot4Var.f406786g) && oy0.f.a(this.f406787h, ot4Var.f406787h) && oy0.f.a(this.f406788i, ot4Var.f406788i) && oy0.f.a(this.f406789m, ot4Var.f406789m) && oy0.f.a(this.f406790n, ot4Var.f406790n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406785f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f406783d;
            if (str != null) {
                aVar.j(2, str);
            }
            z46 z46Var = this.f406784e;
            if (z46Var != null) {
                aVar.i(3, z46Var.computeSize());
                this.f406784e.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            String str2 = this.f406786g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f406787h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f406788i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            z46 z46Var2 = this.f406789m;
            if (z46Var2 != null) {
                aVar.i(8, z46Var2.computeSize());
                this.f406789m.writeFields(aVar);
            }
            String str5 = this.f406790n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str6 = this.f406783d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            z46 z46Var3 = this.f406784e;
            if (z46Var3 != null) {
                i17 += gl5.a.i(3, z46Var3.computeSize());
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            String str7 = this.f406786g;
            if (str7 != null) {
                iG += gl5.a.j(5, str7);
            }
            String str8 = this.f406787h;
            if (str8 != null) {
                iG += gl5.a.j(6, str8);
            }
            String str9 = this.f406788i;
            if (str9 != null) {
                iG += gl5.a.j(7, str9);
            }
            z46 z46Var4 = this.f406789m;
            if (z46Var4 != null) {
                iG += gl5.a.i(8, z46Var4.computeSize());
            }
            String str10 = this.f406790n;
            return str10 != null ? iG + gl5.a.j(9, str10) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        ot4 ot4Var = (ot4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ot4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ot4Var.f406783d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    z46 z46Var5 = new z46();
                    if (bArr3 != null && bArr3.length > 0) {
                        z46Var5.parseFrom(bArr3);
                    }
                    ot4Var.f406784e = z46Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ao aoVar = new ao();
                    if (bArr4 != null && bArr4.length > 0) {
                        aoVar.parseFrom(bArr4);
                    }
                    ot4Var.f406785f.add(aoVar);
                }
                return 0;
            case 5:
                ot4Var.f406786g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ot4Var.f406787h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ot4Var.f406788i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    z46 z46Var6 = new z46();
                    if (bArr5 != null && bArr5.length > 0) {
                        z46Var6.parseFrom(bArr5);
                    }
                    ot4Var.f406789m = z46Var6;
                }
                return 0;
            case 9:
                ot4Var.f406790n = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "SearchId", this.f406783d, false);
            eVar.d(jSONObject, "SugResult", this.f406784e, false);
            eVar.d(jSONObject, "BusinessResults", this.f406785f, false);
            eVar.d(jSONObject, "MoreText", this.f406786g, false);
            eVar.d(jSONObject, "GuideText", this.f406787h, false);
            eVar.d(jSONObject, "PardusInfo", this.f406788i, false);
            eVar.d(jSONObject, "RelatedResult", this.f406789m, false);
            eVar.d(jSONObject, "JsonResult", this.f406790n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
