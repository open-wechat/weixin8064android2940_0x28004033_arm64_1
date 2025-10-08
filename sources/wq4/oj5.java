package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class oj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406599d;

    /* renamed from: e, reason: collision with root package name */
    public long f406600e;

    /* renamed from: f, reason: collision with root package name */
    public int f406601f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406602g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oj5)) {
            return false;
        }
        oj5 oj5Var = (oj5) fVar;
        return oy0.f.a(this.f406599d, oj5Var.f406599d) && oy0.f.a(Long.valueOf(this.f406600e), Long.valueOf(oj5Var.f406600e)) && oy0.f.a(Integer.valueOf(this.f406601f), Integer.valueOf(oj5Var.f406601f)) && oy0.f.a(Boolean.valueOf(this.f406602g), Boolean.valueOf(oj5Var.f406602g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406599d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f406600e);
            aVar.e(3, this.f406601f);
            aVar.a(4, this.f406602g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406599d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f406600e) + gl5.a.e(3, this.f406601f) + gl5.a.a(4, this.f406602g);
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
        oj5 oj5Var = (oj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oj5Var.f406599d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            oj5Var.f406600e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oj5Var.f406601f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        oj5Var.f406602g = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f406599d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "SearchPrefix", str, false);
            eVar.d(jSONObject, "SearchTimestampMs", Long.valueOf(this.f406600e), false);
            eVar.d(jSONObject, "ClickType", Integer.valueOf(this.f406601f), false);
            eVar.d(jSONObject, "IsLocalClick", Boolean.valueOf(this.f406602g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
