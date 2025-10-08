package wq4;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zj3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ka4 f416062d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof zj3) && oy0.f.a(this.f416062d, ((zj3) fVar).f416062d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f fromJson(String str) {
        if (str != null && "" != str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (((next.hashCode() == 1497932534 && next.equals("merged_capsule_attr")) ? (char) 0 : '\uffff') == 0) {
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt instanceof JSONObject) {
                            ka4 ka4Var = new ka4();
                            ka4Var.fromJson(((JSONObject) objOpt).toString());
                            this.f416062d = ka4Var;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ka4 ka4Var = this.f416062d;
            if (ka4Var != null) {
                aVar.i(1, ka4Var.computeSize());
                this.f416062d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ka4 ka4Var2 = this.f416062d;
            if (ka4Var2 != null) {
                return 0 + gl5.a.i(1, ka4Var2.computeSize());
            }
            return 0;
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
        zj3 zj3Var = (zj3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ka4 ka4Var3 = new ka4();
            if (bArr != null && bArr.length > 0) {
                ka4Var3.parseFrom(bArr);
            }
            zj3Var.f416062d = ka4Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "merged_capsule_attr", this.f416062d, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
