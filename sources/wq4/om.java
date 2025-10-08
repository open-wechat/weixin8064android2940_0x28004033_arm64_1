package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class om extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406666d;

    /* renamed from: e, reason: collision with root package name */
    public int f406667e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406668f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406669g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof om)) {
            return false;
        }
        om omVar = (om) fVar;
        return oy0.f.a(Integer.valueOf(this.f406666d), Integer.valueOf(omVar.f406666d)) && oy0.f.a(Integer.valueOf(this.f406667e), Integer.valueOf(omVar.f406667e)) && oy0.f.a(this.f406668f, omVar.f406668f) && oy0.f.a(this.f406669g, omVar.f406669g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406666d);
            aVar.e(2, this.f406667e);
            com.tencent.mm.protobuf.g gVar = this.f406668f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406669g;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406666d) + 0 + gl5.a.e(2, this.f406667e);
            com.tencent.mm.protobuf.g gVar3 = this.f406668f;
            if (gVar3 != null) {
                iE += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f406669g;
            return gVar4 != null ? iE + gl5.a.b(4, gVar4) : iE;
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
        om omVar = (om) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            omVar.f406666d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            omVar.f406667e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            omVar.f406668f = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        omVar.f406669g = aVar3.d(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f406666d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "type", numValueOf, false);
            eVar.d(jSONObject, "port", Integer.valueOf(this.f406667e), false);
            eVar.d(jSONObject, "IP", this.f406668f, false);
            eVar.d(jSONObject, "Domain", this.f406669g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
