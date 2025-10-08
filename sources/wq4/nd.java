package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class nd extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405593d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405594e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nd)) {
            return false;
        }
        nd ndVar = (nd) fVar;
        return oy0.f.a(this.BaseRequest, ndVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f405593d), Integer.valueOf(ndVar.f405593d)) && oy0.f.a(this.f405594e, ndVar.f405594e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405594e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f405593d);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405593d) + gl5.a.g(3, 8, linkedList);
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
        nd ndVar = (nd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                ndVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ndVar.f405593d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            cx cxVar = new cx();
            if (bArr3 != null && bArr3.length > 0) {
                cxVar.parseFrom(bArr3);
            }
            ndVar.f405594e.add(cxVar);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "Count", Integer.valueOf(this.f405593d), false);
            eVar.d(jSONObject, "List", this.f405594e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
