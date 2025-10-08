package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ra0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408912d;

    /* renamed from: e, reason: collision with root package name */
    public String f408913e;

    /* renamed from: f, reason: collision with root package name */
    public String f408914f;

    /* renamed from: g, reason: collision with root package name */
    public int f408915g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ra0)) {
            return false;
        }
        ra0 ra0Var = (ra0) fVar;
        return oy0.f.a(this.f408912d, ra0Var.f408912d) && oy0.f.a(this.f408913e, ra0Var.f408913e) && oy0.f.a(this.f408914f, ra0Var.f408914f) && oy0.f.a(Integer.valueOf(this.f408915g), Integer.valueOf(ra0Var.f408915g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408912d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408913e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f408914f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f408915g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f408912d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f408913e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f408914f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f408915g);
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
        ra0 ra0Var = (ra0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ra0Var.f408912d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ra0Var.f408913e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ra0Var.f408914f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ra0Var.f408915g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f408912d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "model_id", str, false);
            eVar.d(jSONObject, "sn", this.f408913e, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f408914f, false);
            eVar.d(jSONObject, "status", Integer.valueOf(this.f408915g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
