package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class d66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public qk4 f397192d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f397193e;

    /* renamed from: f, reason: collision with root package name */
    public int f397194f;

    /* renamed from: g, reason: collision with root package name */
    public int f397195g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f397196h;

    /* renamed from: i, reason: collision with root package name */
    public int f397197i;

    /* renamed from: m, reason: collision with root package name */
    public String f397198m;

    /* renamed from: n, reason: collision with root package name */
    public int f397199n;

    /* renamed from: o, reason: collision with root package name */
    public int f397200o;

    /* renamed from: p, reason: collision with root package name */
    public long f397201p;

    /* renamed from: q, reason: collision with root package name */
    public ml4 f397202q;

    /* renamed from: r, reason: collision with root package name */
    public int f397203r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d66)) {
            return false;
        }
        d66 d66Var = (d66) fVar;
        return oy0.f.a(this.f397192d, d66Var.f397192d) && oy0.f.a(Boolean.valueOf(this.f397193e), Boolean.valueOf(d66Var.f397193e)) && oy0.f.a(Integer.valueOf(this.f397194f), Integer.valueOf(d66Var.f397194f)) && oy0.f.a(Integer.valueOf(this.f397195g), Integer.valueOf(d66Var.f397195g)) && oy0.f.a(Boolean.valueOf(this.f397196h), Boolean.valueOf(d66Var.f397196h)) && oy0.f.a(Integer.valueOf(this.f397197i), Integer.valueOf(d66Var.f397197i)) && oy0.f.a(this.f397198m, d66Var.f397198m) && oy0.f.a(Integer.valueOf(this.f397199n), Integer.valueOf(d66Var.f397199n)) && oy0.f.a(Integer.valueOf(this.f397200o), Integer.valueOf(d66Var.f397200o)) && oy0.f.a(Long.valueOf(this.f397201p), Long.valueOf(d66Var.f397201p)) && oy0.f.a(this.f397202q, d66Var.f397202q) && oy0.f.a(Integer.valueOf(this.f397203r), Integer.valueOf(d66Var.f397203r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            qk4 qk4Var = this.f397192d;
            if (qk4Var != null) {
                aVar.i(1, qk4Var.computeSize());
                this.f397192d.writeFields(aVar);
            }
            aVar.a(2, this.f397193e);
            aVar.e(3, this.f397194f);
            aVar.e(4, this.f397195g);
            aVar.a(5, this.f397196h);
            aVar.e(6, this.f397197i);
            String str = this.f397198m;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f397199n);
            aVar.e(9, this.f397200o);
            aVar.h(10, this.f397201p);
            ml4 ml4Var = this.f397202q;
            if (ml4Var != null) {
                aVar.i(11, ml4Var.computeSize());
                this.f397202q.writeFields(aVar);
            }
            aVar.e(12, this.f397203r);
            return 0;
        }
        if (i16 == 1) {
            qk4 qk4Var2 = this.f397192d;
            int i17 = (qk4Var2 != null ? 0 + gl5.a.i(1, qk4Var2.computeSize()) : 0) + gl5.a.a(2, this.f397193e) + gl5.a.e(3, this.f397194f) + gl5.a.e(4, this.f397195g) + gl5.a.a(5, this.f397196h) + gl5.a.e(6, this.f397197i);
            String str2 = this.f397198m;
            if (str2 != null) {
                i17 += gl5.a.j(7, str2);
            }
            int iE = i17 + gl5.a.e(8, this.f397199n) + gl5.a.e(9, this.f397200o) + gl5.a.h(10, this.f397201p);
            ml4 ml4Var2 = this.f397202q;
            if (ml4Var2 != null) {
                iE += gl5.a.i(11, ml4Var2.computeSize());
            }
            return iE + gl5.a.e(12, this.f397203r);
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
        d66 d66Var = (d66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    qk4 qk4Var3 = new qk4();
                    if (bArr != null && bArr.length > 0) {
                        qk4Var3.parseFrom(bArr);
                    }
                    d66Var.f397192d = qk4Var3;
                }
                return 0;
            case 2:
                d66Var.f397193e = aVar3.c(iIntValue);
                return 0;
            case 3:
                d66Var.f397194f = aVar3.g(iIntValue);
                return 0;
            case 4:
                d66Var.f397195g = aVar3.g(iIntValue);
                return 0;
            case 5:
                d66Var.f397196h = aVar3.c(iIntValue);
                return 0;
            case 6:
                d66Var.f397197i = aVar3.g(iIntValue);
                return 0;
            case 7:
                d66Var.f397198m = aVar3.k(iIntValue);
                return 0;
            case 8:
                d66Var.f397199n = aVar3.g(iIntValue);
                return 0;
            case 9:
                d66Var.f397200o = aVar3.g(iIntValue);
                return 0;
            case 10:
                d66Var.f397201p = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ml4 ml4Var3 = new ml4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ml4Var3.parseFrom(bArr2);
                    }
                    d66Var.f397202q = ml4Var3;
                }
                return 0;
            case 12:
                d66Var.f397203r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            qk4 qk4Var = this.f397192d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "response", qk4Var, false);
            eVar.d(jSONObject, "shouldMergeKeyBuf", Boolean.valueOf(this.f397193e), false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f397194f), false);
            eVar.d(jSONObject, "selector", Integer.valueOf(this.f397195g), false);
            eVar.d(jSONObject, "isContinue", Boolean.valueOf(this.f397196h), false);
            eVar.d(jSONObject, "minSyncHashCode", Integer.valueOf(this.f397197i), false);
            eVar.d(jSONObject, "dataId", this.f397198m, false);
            eVar.d(jSONObject, "dataType", Integer.valueOf(this.f397199n), false);
            eVar.d(jSONObject, "pushSyncFlag", Integer.valueOf(this.f397200o), false);
            eVar.d(jSONObject, "recvTime", Long.valueOf(this.f397201p), false);
            eVar.d(jSONObject, "notifySource", this.f397202q, false);
            eVar.d(jSONObject, "lightPushIndex", Integer.valueOf(this.f397203r), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
