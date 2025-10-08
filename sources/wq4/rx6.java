package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class rx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f409388d;

    /* renamed from: e */
    public gm f409389e;

    /* renamed from: f */
    public int f409390f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rx6)) {
            return false;
        }
        rx6 rx6Var = (rx6) fVar;
        return oy0.f.a(Long.valueOf(this.f409388d), Long.valueOf(rx6Var.f409388d)) && oy0.f.a(this.f409389e, rx6Var.f409389e) && oy0.f.a(Integer.valueOf(this.f409390f), Integer.valueOf(rx6Var.f409390f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f409388d);
            gm gmVar = this.f409389e;
            if (gmVar != null) {
                aVar.i(2, gmVar.computeSize());
                this.f409389e.writeFields(aVar);
            }
            aVar.e(3, this.f409390f);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f409388d) + 0;
            gm gmVar2 = this.f409389e;
            if (gmVar2 != null) {
                iH += gl5.a.i(2, gmVar2.computeSize());
            }
            return iH + gl5.a.e(3, this.f409390f);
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
        rx6 rx6Var = (rx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rx6Var.f409388d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            rx6Var.f409390f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            gm gmVar3 = new gm();
            if (bArr != null && bArr.length > 0) {
                gmVar3.parseFrom(bArr);
            }
            rx6Var.f409389e = gmVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f409388d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ctrl_type", lValueOf, false);
            eVar.d(jSONObject, "widget_url_info", this.f409389e, false);
            eVar.d(jSONObject, "publiclibversion", Integer.valueOf(this.f409390f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
