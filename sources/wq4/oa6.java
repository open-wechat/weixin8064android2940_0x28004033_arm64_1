package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class oa6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406399d;

    /* renamed from: e, reason: collision with root package name */
    public int f406400e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oa6)) {
            return false;
        }
        oa6 oa6Var = (oa6) fVar;
        return oy0.f.a(this.f406399d, oa6Var.f406399d) && oy0.f.a(Integer.valueOf(this.f406400e), Integer.valueOf(oa6Var.f406400e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406399d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406400e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406399d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f406400e);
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
        oa6 oa6Var = (oa6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oa6Var.f406399d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        oa6Var.f406400e = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f406399d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "url", str, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_CDN_TYPE, Integer.valueOf(this.f406400e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
