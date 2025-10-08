package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class a74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394500d;

    /* renamed from: e, reason: collision with root package name */
    public String f394501e;

    /* renamed from: f, reason: collision with root package name */
    public long f394502f;

    /* renamed from: g, reason: collision with root package name */
    public long f394503g;

    /* renamed from: h, reason: collision with root package name */
    public int f394504h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a74)) {
            return false;
        }
        a74 a74Var = (a74) fVar;
        return oy0.f.a(Integer.valueOf(this.f394500d), Integer.valueOf(a74Var.f394500d)) && oy0.f.a(this.f394501e, a74Var.f394501e) && oy0.f.a(Long.valueOf(this.f394502f), Long.valueOf(a74Var.f394502f)) && oy0.f.a(Long.valueOf(this.f394503g), Long.valueOf(a74Var.f394503g)) && oy0.f.a(Integer.valueOf(this.f394504h), Integer.valueOf(a74Var.f394504h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394500d);
            String str = this.f394501e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f394502f);
            aVar.h(4, this.f394503g);
            aVar.e(5, this.f394504h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394500d) + 0;
            String str2 = this.f394501e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f394502f) + gl5.a.h(4, this.f394503g) + gl5.a.e(5, this.f394504h);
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
        a74 a74Var = (a74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a74Var.f394500d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a74Var.f394501e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a74Var.f394502f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a74Var.f394503g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a74Var.f394504h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394500d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "Json", this.f394501e, false);
            eVar.d(jSONObject, "Interval", Long.valueOf(this.f394502f), false);
            eVar.d(jSONObject, "LastCacheSecond", Long.valueOf(this.f394503g), false);
            eVar.d(jSONObject, "IsPreload", Integer.valueOf(this.f394504h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
