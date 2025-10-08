package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class je5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402316d;

    /* renamed from: e, reason: collision with root package name */
    public int f402317e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f402318f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public long f402319g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof je5)) {
            return false;
        }
        je5 je5Var = (je5) fVar;
        return oy0.f.a(this.BaseResponse, je5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402316d), Integer.valueOf(je5Var.f402316d)) && oy0.f.a(Integer.valueOf(this.f402317e), Integer.valueOf(je5Var.f402317e)) && oy0.f.a(this.f402318f, je5Var.f402318f) && oy0.f.a(Long.valueOf(this.f402319g), Long.valueOf(je5Var.f402319g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402318f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402316d);
            aVar.e(3, this.f402317e);
            aVar.g(4, 8, linkedList);
            aVar.h(5, this.f402319g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402316d) + gl5.a.e(3, this.f402317e) + gl5.a.g(4, 8, linkedList) + gl5.a.h(5, this.f402319g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        je5 je5Var = (je5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                je5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            je5Var.f402316d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            je5Var.f402317e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            je5Var.f402319g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            ge5 ge5Var = new ge5();
            if (bArr3 != null && bArr3.length > 0) {
                ge5Var.parseFrom(bArr3);
            }
            je5Var.f402318f.add(ge5Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "report_aggregate_interval_ms", Integer.valueOf(this.f402316d), false);
            eVar.d(jSONObject, "report_aggregate_count", Integer.valueOf(this.f402317e), false);
            eVar.d(jSONObject, "item_confs", this.f402318f, false);
            eVar.d(jSONObject, "item_confs_version", Long.valueOf(this.f402319g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
