package wq4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public class sd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409807d;

    /* renamed from: e, reason: collision with root package name */
    public int f409808e;

    /* renamed from: f, reason: collision with root package name */
    public int f409809f;

    /* renamed from: g, reason: collision with root package name */
    public int f409810g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f409811h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f409812i;

    /* renamed from: m, reason: collision with root package name */
    public int f409813m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sd0)) {
            return false;
        }
        sd0 sd0Var = (sd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f409807d), Integer.valueOf(sd0Var.f409807d)) && oy0.f.a(Integer.valueOf(this.f409808e), Integer.valueOf(sd0Var.f409808e)) && oy0.f.a(Integer.valueOf(this.f409809f), Integer.valueOf(sd0Var.f409809f)) && oy0.f.a(Integer.valueOf(this.f409810g), Integer.valueOf(sd0Var.f409810g)) && oy0.f.a(Boolean.valueOf(this.f409811h), Boolean.valueOf(sd0Var.f409811h)) && oy0.f.a(Boolean.valueOf(this.f409812i), Boolean.valueOf(sd0Var.f409812i)) && oy0.f.a(Integer.valueOf(this.f409813m), Integer.valueOf(sd0Var.f409813m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409807d);
            aVar.e(2, this.f409808e);
            aVar.e(3, this.f409809f);
            aVar.e(4, this.f409810g);
            aVar.a(6, this.f409811h);
            aVar.a(7, this.f409812i);
            aVar.e(8, this.f409813m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f409807d) + 0 + gl5.a.e(2, this.f409808e) + gl5.a.e(3, this.f409809f) + gl5.a.e(4, this.f409810g) + gl5.a.a(6, this.f409811h) + gl5.a.a(7, this.f409812i) + gl5.a.e(8, this.f409813m);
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
        sd0 sd0Var = (sd0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sd0Var.f409807d = aVar3.g(iIntValue);
                return 0;
            case 2:
                sd0Var.f409808e = aVar3.g(iIntValue);
                return 0;
            case 3:
                sd0Var.f409809f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sd0Var.f409810g = aVar3.g(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                sd0Var.f409811h = aVar3.c(iIntValue);
                return 0;
            case 7:
                sd0Var.f409812i = aVar3.c(iIntValue);
                return 0;
            case 8:
                sd0Var.f409813m = aVar3.g(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f409807d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "abstract_type", numValueOf, false);
            eVar.d(jSONObject, "display_type", Integer.valueOf(this.f409808e), false);
            eVar.d(jSONObject, "display_count", Integer.valueOf(this.f409809f), false);
            eVar.d(jSONObject, "notify_keep_time", Integer.valueOf(this.f409810g), false);
            eVar.d(jSONObject, "allow_notify_keep_for_android", Boolean.valueOf(this.f409811h), false);
            eVar.d(jSONObject, "allow_notify_unpin", Boolean.valueOf(this.f409812i), false);
            eVar.d(jSONObject, "notify_unpin_time", Integer.valueOf(this.f409813m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
