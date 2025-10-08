package mn;

import com.tencent.mm.protobuf.f;
import org.json.JSONObject;
import oy0.e;

/* loaded from: classes7.dex */
public class c extends f {

    /* renamed from: d, reason: collision with root package name */
    public long f305933d;

    /* renamed from: e, reason: collision with root package name */
    public long f305934e;

    /* renamed from: f, reason: collision with root package name */
    public long f305935f;

    /* renamed from: g, reason: collision with root package name */
    public long f305936g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Long.valueOf(this.f305933d), Long.valueOf(cVar.f305933d)) && oy0.f.a(Long.valueOf(this.f305934e), Long.valueOf(cVar.f305934e)) && oy0.f.a(Long.valueOf(this.f305935f), Long.valueOf(cVar.f305935f)) && oy0.f.a(Long.valueOf(this.f305936g), Long.valueOf(cVar.f305936g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f305933d);
            aVar.h(2, this.f305934e);
            aVar.h(3, this.f305935f);
            aVar.h(4, this.f305936g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f305933d) + 0 + gl5.a.h(2, this.f305934e) + gl5.a.h(3, this.f305935f) + gl5.a.h(4, this.f305936g);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f305933d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f305934e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cVar.f305935f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        cVar.f305936g = aVar3.i(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f305933d);
            e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "firstSeq", lValueOf, false);
            eVar.d(jSONObject, "lastSeq", Long.valueOf(this.f305934e), false);
            eVar.d(jSONObject, "firstCreateTime", Long.valueOf(this.f305935f), false);
            eVar.d(jSONObject, "lastCreateTime", Long.valueOf(this.f305936g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
