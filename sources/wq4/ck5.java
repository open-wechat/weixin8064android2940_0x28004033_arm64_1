package wq4;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ck5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396503d;

    /* renamed from: e, reason: collision with root package name */
    public String f396504e;

    /* renamed from: f, reason: collision with root package name */
    public int f396505f;

    /* renamed from: g, reason: collision with root package name */
    public int f396506g;

    /* renamed from: h, reason: collision with root package name */
    public String f396507h;

    /* renamed from: i, reason: collision with root package name */
    public int f396508i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ck5)) {
            return false;
        }
        ck5 ck5Var = (ck5) fVar;
        return oy0.f.a(Integer.valueOf(this.f396503d), Integer.valueOf(ck5Var.f396503d)) && oy0.f.a(this.f396504e, ck5Var.f396504e) && oy0.f.a(Integer.valueOf(this.f396505f), Integer.valueOf(ck5Var.f396505f)) && oy0.f.a(Integer.valueOf(this.f396506g), Integer.valueOf(ck5Var.f396506g)) && oy0.f.a(this.f396507h, ck5Var.f396507h) && oy0.f.a(Integer.valueOf(this.f396508i), Integer.valueOf(ck5Var.f396508i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396503d);
            String str = this.f396504e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396505f);
            aVar.e(4, this.f396506g);
            String str2 = this.f396507h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f396508i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396503d) + 0;
            String str3 = this.f396504e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f396505f) + gl5.a.e(4, this.f396506g);
            String str4 = this.f396507h;
            if (str4 != null) {
                iE2 += gl5.a.j(5, str4);
            }
            return iE2 + gl5.a.e(6, this.f396508i);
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
        ck5 ck5Var = (ck5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ck5Var.f396503d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ck5Var.f396504e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ck5Var.f396505f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ck5Var.f396506g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ck5Var.f396507h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ck5Var.f396508i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f396503d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "MediaType", numValueOf, false);
            eVar.d(jSONObject, "Url", this.f396504e, false);
            eVar.d(jSONObject, "Width", Integer.valueOf(this.f396505f), false);
            eVar.d(jSONObject, "Height", Integer.valueOf(this.f396506g), false);
            eVar.d(jSONObject, "ThumbUrl", this.f396507h, false);
            eVar.d(jSONObject, "VideoPlayDuration", Integer.valueOf(this.f396508i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
