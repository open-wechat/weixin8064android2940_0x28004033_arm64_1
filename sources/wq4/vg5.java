package wq4;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public class vg5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412507d;

    /* renamed from: e, reason: collision with root package name */
    public String f412508e;

    /* renamed from: f, reason: collision with root package name */
    public int f412509f;

    /* renamed from: g, reason: collision with root package name */
    public int f412510g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vg5)) {
            return false;
        }
        vg5 vg5Var = (vg5) fVar;
        return oy0.f.a(Long.valueOf(this.f412507d), Long.valueOf(vg5Var.f412507d)) && oy0.f.a(this.f412508e, vg5Var.f412508e) && oy0.f.a(Integer.valueOf(this.f412509f), Integer.valueOf(vg5Var.f412509f)) && oy0.f.a(Integer.valueOf(this.f412510g), Integer.valueOf(vg5Var.f412510g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412507d);
            String str = this.f412508e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412509f);
            aVar.e(4, this.f412510g);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f412507d) + 0;
            String str2 = this.f412508e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.e(3, this.f412509f) + gl5.a.e(4, this.f412510g);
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
        vg5 vg5Var = (vg5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vg5Var.f412507d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vg5Var.f412508e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vg5Var.f412509f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        vg5Var.f412510g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f412507d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "FinderObjectId", lValueOf, false);
            eVar.d(jSONObject, "FinderNonceId", this.f412508e, false);
            eVar.d(jSONObject, "StartTs", Integer.valueOf(this.f412509f), false);
            eVar.d(jSONObject, "EndTs", Integer.valueOf(this.f412510g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
