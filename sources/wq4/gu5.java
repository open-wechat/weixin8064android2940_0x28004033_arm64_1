package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class gu5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400310d;

    /* renamed from: e, reason: collision with root package name */
    public int f400311e;

    /* renamed from: f, reason: collision with root package name */
    public int f400312f;

    /* renamed from: g, reason: collision with root package name */
    public String f400313g;

    /* renamed from: h, reason: collision with root package name */
    public String f400314h;

    /* renamed from: i, reason: collision with root package name */
    public int f400315i;

    /* renamed from: m, reason: collision with root package name */
    public String f400316m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400317n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gu5)) {
            return false;
        }
        gu5 gu5Var = (gu5) fVar;
        return oy0.f.a(this.BaseResponse, gu5Var.BaseResponse) && oy0.f.a(this.f400310d, gu5Var.f400310d) && oy0.f.a(Integer.valueOf(this.f400311e), Integer.valueOf(gu5Var.f400311e)) && oy0.f.a(Integer.valueOf(this.f400312f), Integer.valueOf(gu5Var.f400312f)) && oy0.f.a(this.f400313g, gu5Var.f400313g) && oy0.f.a(this.f400314h, gu5Var.f400314h) && oy0.f.a(Integer.valueOf(this.f400315i), Integer.valueOf(gu5Var.f400315i)) && oy0.f.a(this.f400316m, gu5Var.f400316m) && oy0.f.a(this.f400317n, gu5Var.f400317n);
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
            String str = this.f400310d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400311e);
            aVar.e(4, this.f400312f);
            String str2 = this.f400313g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f400314h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f400315i);
            String str4 = this.f400316m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f400317n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f400310d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f400311e) + gl5.a.e(4, this.f400312f);
            String str6 = this.f400313g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            String str7 = this.f400314h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f400315i);
            String str8 = this.f400316m;
            if (str8 != null) {
                iE2 += gl5.a.j(8, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f400317n;
            return gVar2 != null ? iE2 + gl5.a.b(9, gVar2) : iE2;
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
        gu5 gu5Var = (gu5) objArr[1];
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
                    gu5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gu5Var.f400310d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gu5Var.f400311e = aVar3.g(iIntValue);
                return 0;
            case 4:
                gu5Var.f400312f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gu5Var.f400313g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gu5Var.f400314h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gu5Var.f400315i = aVar3.g(iIntValue);
                return 0;
            case 8:
                gu5Var.f400316m = aVar3.k(iIntValue);
                return 0;
            case 9:
                gu5Var.f400317n = aVar3.d(iIntValue);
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
            eVar.d(jSONObject, "PickedWord", this.f400310d, false);
            eVar.d(jSONObject, "PrefixOffset", Integer.valueOf(this.f400311e), false);
            eVar.d(jSONObject, "SuffixOffset", Integer.valueOf(this.f400312f), false);
            eVar.d(jSONObject, "PrefixText", this.f400313g, false);
            eVar.d(jSONObject, "SuffixText", this.f400314h, false);
            eVar.d(jSONObject, "PickedType", Integer.valueOf(this.f400315i), false);
            eVar.d(jSONObject, "SearchId", this.f400316m, false);
            eVar.d(jSONObject, "ExtQueryInfo", this.f400317n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
