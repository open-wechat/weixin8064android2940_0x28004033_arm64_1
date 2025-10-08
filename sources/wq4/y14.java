package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class y14 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f414828d;

    /* renamed from: e, reason: collision with root package name */
    public he5 f414829e;

    /* renamed from: f, reason: collision with root package name */
    public String f414830f;

    /* renamed from: g, reason: collision with root package name */
    public long f414831g;

    /* renamed from: h, reason: collision with root package name */
    public long f414832h;

    /* renamed from: i, reason: collision with root package name */
    public long f414833i;

    /* renamed from: m, reason: collision with root package name */
    public long f414834m;

    /* renamed from: n, reason: collision with root package name */
    public int f414835n;

    /* renamed from: o, reason: collision with root package name */
    public long f414836o = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y14)) {
            return false;
        }
        y14 y14Var = (y14) fVar;
        return oy0.f.a(Boolean.valueOf(this.f414828d), Boolean.valueOf(y14Var.f414828d)) && oy0.f.a(this.f414829e, y14Var.f414829e) && oy0.f.a(this.f414830f, y14Var.f414830f) && oy0.f.a(Long.valueOf(this.f414831g), Long.valueOf(y14Var.f414831g)) && oy0.f.a(Long.valueOf(this.f414832h), Long.valueOf(y14Var.f414832h)) && oy0.f.a(Long.valueOf(this.f414833i), Long.valueOf(y14Var.f414833i)) && oy0.f.a(Long.valueOf(this.f414834m), Long.valueOf(y14Var.f414834m)) && oy0.f.a(Integer.valueOf(this.f414835n), Integer.valueOf(y14Var.f414835n)) && oy0.f.a(Long.valueOf(this.f414836o), Long.valueOf(y14Var.f414836o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f414828d);
            he5 he5Var = this.f414829e;
            if (he5Var != null) {
                aVar.i(2, he5Var.computeSize());
                this.f414829e.writeFields(aVar);
            }
            String str = this.f414830f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f414831g);
            aVar.h(5, this.f414832h);
            aVar.h(6, this.f414833i);
            aVar.h(7, this.f414834m);
            aVar.e(8, this.f414835n);
            aVar.h(9, this.f414836o);
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f414828d) + 0;
            he5 he5Var2 = this.f414829e;
            if (he5Var2 != null) {
                iA += gl5.a.i(2, he5Var2.computeSize());
            }
            String str2 = this.f414830f;
            if (str2 != null) {
                iA += gl5.a.j(3, str2);
            }
            return iA + gl5.a.h(4, this.f414831g) + gl5.a.h(5, this.f414832h) + gl5.a.h(6, this.f414833i) + gl5.a.h(7, this.f414834m) + gl5.a.e(8, this.f414835n) + gl5.a.h(9, this.f414836o);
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
        y14 y14Var = (y14) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y14Var.f414828d = aVar3.c(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    he5 he5Var3 = new he5();
                    if (bArr != null && bArr.length > 0) {
                        he5Var3.parseFrom(bArr);
                    }
                    y14Var.f414829e = he5Var3;
                }
                return 0;
            case 3:
                y14Var.f414830f = aVar3.k(iIntValue);
                return 0;
            case 4:
                y14Var.f414831g = aVar3.i(iIntValue);
                return 0;
            case 5:
                y14Var.f414832h = aVar3.i(iIntValue);
                return 0;
            case 6:
                y14Var.f414833i = aVar3.i(iIntValue);
                return 0;
            case 7:
                y14Var.f414834m = aVar3.i(iIntValue);
                return 0;
            case 8:
                y14Var.f414835n = aVar3.g(iIntValue);
                return 0;
            case 9:
                y14Var.f414836o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean boolValueOf = Boolean.valueOf(this.f414828d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "isBatchReport", boolValueOf, false);
            eVar.d(jSONObject, "itemData", this.f414829e, false);
            eVar.d(jSONObject, "dataSource", this.f414830f, false);
            eVar.d(jSONObject, "curReportTime", Long.valueOf(this.f414831g), false);
            eVar.d(jSONObject, "localItemReportId", Long.valueOf(this.f414832h), false);
            eVar.d(jSONObject, "retryDelayTime", Long.valueOf(this.f414833i), false);
            eVar.d(jSONObject, "lastRetryTime", Long.valueOf(this.f414834m), false);
            eVar.d(jSONObject, "sendErrCode", Integer.valueOf(this.f414835n), false);
            eVar.d(jSONObject, "batchDelayTime", Long.valueOf(this.f414836o), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
