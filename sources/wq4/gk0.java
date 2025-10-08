package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class gk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public x46 f399997d;

    /* renamed from: e, reason: collision with root package name */
    public int f399998e;

    /* renamed from: f, reason: collision with root package name */
    public long f399999f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gk0)) {
            return false;
        }
        gk0 gk0Var = (gk0) fVar;
        return oy0.f.a(this.f399997d, gk0Var.f399997d) && oy0.f.a(Integer.valueOf(this.f399998e), Integer.valueOf(gk0Var.f399998e)) && oy0.f.a(Long.valueOf(this.f399999f), Long.valueOf(gk0Var.f399999f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x46 x46Var = this.f399997d;
            if (x46Var != null) {
                aVar.i(1, x46Var.computeSize());
                this.f399997d.writeFields(aVar);
            }
            aVar.e(2, this.f399998e);
            aVar.h(3, this.f399999f);
            return 0;
        }
        if (i16 == 1) {
            x46 x46Var2 = this.f399997d;
            return (x46Var2 != null ? 0 + gl5.a.i(1, x46Var2.computeSize()) : 0) + gl5.a.e(2, this.f399998e) + gl5.a.h(3, this.f399999f);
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
        gk0 gk0Var = (gk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                gk0Var.f399998e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            gk0Var.f399999f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            x46 x46Var3 = new x46();
            if (bArr != null && bArr.length > 0) {
                x46Var3.parseFrom(bArr);
            }
            gk0Var.f399997d = x46Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            x46 x46Var = this.f399997d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Item", x46Var, false);
            eVar.d(jSONObject, "Index", Integer.valueOf(this.f399998e), false);
            eVar.d(jSONObject, "SearchId", Long.valueOf(this.f399999f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
