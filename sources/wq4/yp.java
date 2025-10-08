package wq4;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public class yp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415386d;

    /* renamed from: e, reason: collision with root package name */
    public int f415387e;

    /* renamed from: f, reason: collision with root package name */
    public int f415388f;

    /* renamed from: g, reason: collision with root package name */
    public int f415389g;

    /* renamed from: h, reason: collision with root package name */
    public int f415390h;

    /* renamed from: i, reason: collision with root package name */
    public int f415391i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yp)) {
            return false;
        }
        yp ypVar = (yp) fVar;
        return oy0.f.a(Integer.valueOf(this.f415386d), Integer.valueOf(ypVar.f415386d)) && oy0.f.a(Integer.valueOf(this.f415387e), Integer.valueOf(ypVar.f415387e)) && oy0.f.a(Integer.valueOf(this.f415388f), Integer.valueOf(ypVar.f415388f)) && oy0.f.a(Integer.valueOf(this.f415389g), Integer.valueOf(ypVar.f415389g)) && oy0.f.a(Integer.valueOf(this.f415390h), Integer.valueOf(ypVar.f415390h)) && oy0.f.a(Integer.valueOf(this.f415391i), Integer.valueOf(ypVar.f415391i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415386d);
            aVar.e(2, this.f415387e);
            aVar.e(3, this.f415388f);
            aVar.e(4, this.f415389g);
            aVar.e(5, this.f415390h);
            aVar.e(6, this.f415391i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f415386d) + 0 + gl5.a.e(2, this.f415387e) + gl5.a.e(3, this.f415388f) + gl5.a.e(4, this.f415389g) + gl5.a.e(5, this.f415390h) + gl5.a.e(6, this.f415391i);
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
        yp ypVar = (yp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ypVar.f415386d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ypVar.f415387e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ypVar.f415388f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ypVar.f415389g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ypVar.f415390h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ypVar.f415391i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415386d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "C2CShowErrorDelayMS", numValueOf, false);
            eVar.d(jSONObject, "SNSShowErrorDelayMS", Integer.valueOf(this.f415387e), false);
            eVar.d(jSONObject, "C2CRetryInterval", Integer.valueOf(this.f415388f), false);
            eVar.d(jSONObject, "SNSRetryInterval", Integer.valueOf(this.f415389g), false);
            eVar.d(jSONObject, "C2CRWTimeout", Integer.valueOf(this.f415390h), false);
            eVar.d(jSONObject, "SNSRWTimeout", Integer.valueOf(this.f415391i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
