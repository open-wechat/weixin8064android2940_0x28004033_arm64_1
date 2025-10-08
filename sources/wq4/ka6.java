package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ka6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403008d;

    /* renamed from: e */
    public String f403009e;

    /* renamed from: f */
    public final LinkedList f403010f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ka6)) {
            return false;
        }
        ka6 ka6Var = (ka6) fVar;
        return oy0.f.a(this.f403008d, ka6Var.f403008d) && oy0.f.a(this.f403009e, ka6Var.f403009e) && oy0.f.a(this.f403010f, ka6Var.f403010f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403010f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403008d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403009e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403008d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f403009e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 8, linkedList);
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
        ka6 ka6Var = (ka6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ka6Var.f403008d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ka6Var.f403009e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ym0 ym0Var = new ym0();
            if (bArr2 != null && bArr2.length > 0) {
                ym0Var.parseFrom(bArr2);
            }
            ka6Var.f403010f.add(ym0Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f403008d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "feedbackDetailWording", str, false);
            eVar.d(jSONObject, "feedbackDetailUrl", this.f403009e, false);
            eVar.d(jSONObject, "feedbackItemList", this.f403010f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
