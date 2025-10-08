package e64;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219197d;

    /* renamed from: e, reason: collision with root package name */
    public int f219198e;

    /* renamed from: f, reason: collision with root package name */
    public long f219199f;

    /* renamed from: g, reason: collision with root package name */
    public String f219200g;

    /* renamed from: h, reason: collision with root package name */
    public String f219201h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219202i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(Integer.valueOf(this.f219197d), Integer.valueOf(kVar.f219197d)) && oy0.f.a(Integer.valueOf(this.f219198e), Integer.valueOf(kVar.f219198e)) && oy0.f.a(Long.valueOf(this.f219199f), Long.valueOf(kVar.f219199f)) && oy0.f.a(this.f219200g, kVar.f219200g) && oy0.f.a(this.f219201h, kVar.f219201h) && oy0.f.a(this.f219202i, kVar.f219202i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(2, this.f219197d);
            aVar.e(3, this.f219198e);
            aVar.h(4, this.f219199f);
            String str = this.f219200g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f219201h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f219202i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(2, this.f219197d) + 0 + gl5.a.e(3, this.f219198e) + gl5.a.h(4, this.f219199f);
            String str3 = this.f219200g;
            if (str3 != null) {
                iE += gl5.a.j(5, str3);
            }
            String str4 = this.f219201h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f219202i;
            return gVar2 != null ? iE + gl5.a.b(7, gVar2) : iE;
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
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 2:
                kVar.f219197d = aVar3.g(iIntValue);
                return 0;
            case 3:
                kVar.f219198e = aVar3.g(iIntValue);
                return 0;
            case 4:
                kVar.f219199f = aVar3.i(iIntValue);
                return 0;
            case 5:
                kVar.f219200g = aVar3.k(iIntValue);
                return 0;
            case 6:
                kVar.f219201h = aVar3.k(iIntValue);
                return 0;
            case 7:
                kVar.f219202i = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219197d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "sequence", numValueOf, false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f219198e), false);
            eVar.d(jSONObject, "amt", Long.valueOf(this.f219199f), false);
            eVar.d(jSONObject, "comment_id", this.f219200g, false);
            eVar.d(jSONObject, "wishing", this.f219201h, false);
            eVar.d(jSONObject, "Cover", this.f219202i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
