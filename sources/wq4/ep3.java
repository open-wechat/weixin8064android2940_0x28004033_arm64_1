package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ep3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398358d;

    /* renamed from: e, reason: collision with root package name */
    public String f398359e;

    /* renamed from: f, reason: collision with root package name */
    public int f398360f;

    /* renamed from: g, reason: collision with root package name */
    public long f398361g;

    /* renamed from: h, reason: collision with root package name */
    public int f398362h;

    /* renamed from: i, reason: collision with root package name */
    public int f398363i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ep3)) {
            return false;
        }
        ep3 ep3Var = (ep3) fVar;
        return oy0.f.a(this.f398358d, ep3Var.f398358d) && oy0.f.a(this.f398359e, ep3Var.f398359e) && oy0.f.a(Integer.valueOf(this.f398360f), Integer.valueOf(ep3Var.f398360f)) && oy0.f.a(Long.valueOf(this.f398361g), Long.valueOf(ep3Var.f398361g)) && oy0.f.a(Integer.valueOf(this.f398362h), Integer.valueOf(ep3Var.f398362h)) && oy0.f.a(Integer.valueOf(this.f398363i), Integer.valueOf(ep3Var.f398363i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398358d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398359e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398360f);
            aVar.h(4, this.f398361g);
            aVar.e(5, this.f398362h);
            aVar.e(6, this.f398363i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398358d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f398359e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f398360f) + gl5.a.h(4, this.f398361g) + gl5.a.e(5, this.f398362h) + gl5.a.e(6, this.f398363i);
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
        ep3 ep3Var = (ep3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ep3Var.f398358d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ep3Var.f398359e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ep3Var.f398360f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ep3Var.f398361g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ep3Var.f398362h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ep3Var.f398363i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398358d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ImageId", str, false);
            eVar.d(jSONObject, "ArticleUrl", this.f398359e, false);
            eVar.d(jSONObject, "ItemShowType", Integer.valueOf(this.f398360f), false);
            eVar.d(jSONObject, "Bizuin", Long.valueOf(this.f398361g), false);
            eVar.d(jSONObject, "Mid", Integer.valueOf(this.f398362h), false);
            eVar.d(jSONObject, "Idx", Integer.valueOf(this.f398363i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
