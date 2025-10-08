package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class yd3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415119d;

    /* renamed from: e, reason: collision with root package name */
    public String f415120e;

    /* renamed from: f, reason: collision with root package name */
    public int f415121f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yd3)) {
            return false;
        }
        yd3 yd3Var = (yd3) fVar;
        return oy0.f.a(Integer.valueOf(this.f415119d), Integer.valueOf(yd3Var.f415119d)) && oy0.f.a(this.f415120e, yd3Var.f415120e) && oy0.f.a(Integer.valueOf(this.f415121f), Integer.valueOf(yd3Var.f415121f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415119d);
            String str = this.f415120e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f415121f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415119d) + 0;
            String str2 = this.f415120e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f415121f);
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
        yd3 yd3Var = (yd3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yd3Var.f415119d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yd3Var.f415120e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        yd3Var.f415121f = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415119d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "RequestKey", this.f415120e, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f415121f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
