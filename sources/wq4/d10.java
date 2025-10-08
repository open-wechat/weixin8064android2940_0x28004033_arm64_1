package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class d10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396953d;

    /* renamed from: e, reason: collision with root package name */
    public String f396954e;

    /* renamed from: f, reason: collision with root package name */
    public int f396955f;

    /* renamed from: g, reason: collision with root package name */
    public int f396956g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d10)) {
            return false;
        }
        d10 d10Var = (d10) fVar;
        return oy0.f.a(Integer.valueOf(this.f396953d), Integer.valueOf(d10Var.f396953d)) && oy0.f.a(this.f396954e, d10Var.f396954e) && oy0.f.a(Integer.valueOf(this.f396955f), Integer.valueOf(d10Var.f396955f)) && oy0.f.a(Integer.valueOf(this.f396956g), Integer.valueOf(d10Var.f396956g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396953d);
            String str = this.f396954e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396955f);
            aVar.e(4, this.f396956g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396953d) + 0;
            String str2 = this.f396954e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f396955f) + gl5.a.e(4, this.f396956g);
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
        d10 d10Var = (d10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d10Var.f396953d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            d10Var.f396954e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            d10Var.f396955f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        d10Var.f396956g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f396953d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Type", numValueOf, false);
            eVar.d(jSONObject, "Title", this.f396954e, false);
            eVar.d(jSONObject, "ClickIndex", Integer.valueOf(this.f396955f), false);
            eVar.d(jSONObject, "SearchBarIndex", Integer.valueOf(this.f396956g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
