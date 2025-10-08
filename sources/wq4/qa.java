package wq4;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class qa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n50 f408150d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof qa) && oy0.f.a(this.f408150d, ((qa) fVar).f408150d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f fromJson(String str) {
        if (str != null && "" != str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (((next.hashCode() == 951530617 && next.equals("content")) ? (char) 0 : '\uffff') == 0) {
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt instanceof JSONObject) {
                            n50 n50Var = new n50();
                            n50Var.fromJson(((JSONObject) objOpt).toString());
                            this.f408150d = n50Var;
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
            n50 n50Var = this.f408150d;
            if (n50Var != null) {
                aVar.i(1, n50Var.computeSize());
                this.f408150d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            n50 n50Var2 = this.f408150d;
            if (n50Var2 != null) {
                return 0 + gl5.a.i(1, n50Var2.computeSize());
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
        qa qaVar = (qa) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            n50 n50Var3 = new n50();
            if (bArr != null && bArr.length > 0) {
                n50Var3.parseFrom(bArr);
            }
            qaVar.f408150d = n50Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "content", this.f408150d, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
