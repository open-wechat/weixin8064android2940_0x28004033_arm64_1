package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class zn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416230d;

    /* renamed from: e, reason: collision with root package name */
    public String f416231e;

    /* renamed from: f, reason: collision with root package name */
    public String f416232f;

    /* renamed from: g, reason: collision with root package name */
    public String f416233g;

    /* renamed from: h, reason: collision with root package name */
    public int f416234h;

    /* renamed from: i, reason: collision with root package name */
    public String f416235i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zn)) {
            return false;
        }
        zn znVar = (zn) fVar;
        return oy0.f.a(this.f416230d, znVar.f416230d) && oy0.f.a(this.f416231e, znVar.f416231e) && oy0.f.a(this.f416232f, znVar.f416232f) && oy0.f.a(this.f416233g, znVar.f416233g) && oy0.f.a(Integer.valueOf(this.f416234h), Integer.valueOf(znVar.f416234h)) && oy0.f.a(this.f416235i, znVar.f416235i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416230d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416231e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416232f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f416233g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f416234h);
            String str5 = this.f416235i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f416230d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f416231e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f416232f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f416233g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f416234h);
            String str10 = this.f416235i;
            return str10 != null ? iE + gl5.a.j(6, str10) : iE;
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
        zn znVar = (zn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                znVar.f416230d = aVar3.k(iIntValue);
                return 0;
            case 2:
                znVar.f416231e = aVar3.k(iIntValue);
                return 0;
            case 3:
                znVar.f416232f = aVar3.k(iIntValue);
                return 0;
            case 4:
                znVar.f416233g = aVar3.k(iIntValue);
                return 0;
            case 5:
                znVar.f416234h = aVar3.g(iIntValue);
                return 0;
            case 6:
                znVar.f416235i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f416230d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ProductId", str, false);
            eVar.d(jSONObject, "ProductName", this.f416231e, false);
            eVar.d(jSONObject, "SellerName", this.f416232f, false);
            eVar.d(jSONObject, "SellerUserName", this.f416233g, false);
            eVar.d(jSONObject, "Price", Integer.valueOf(this.f416234h), false);
            eVar.d(jSONObject, "ProductImgUrl", this.f416235i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
