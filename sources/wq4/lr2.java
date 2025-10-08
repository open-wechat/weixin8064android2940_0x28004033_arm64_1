package wq4;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class lr2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f404337d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof lr2) && oy0.f.a(this.f404337d, ((lr2) fVar).f404337d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f fromJson(String str) throws JSONException {
        if (str != null && "" != str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (((next.hashCode() == 3242771 && next.equals("item")) ? (char) 0 : '\uffff') == 0) {
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) objOpt;
                            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                                Object obj = jSONArray.get(i16);
                                if (obj instanceof JSONObject) {
                                    LinkedList linkedList = this.f404337d;
                                    mr2 mr2Var = new mr2();
                                    mr2Var.fromJson(((JSONObject) obj).toString());
                                    linkedList.add(mr2Var);
                                }
                            }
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
        LinkedList linkedList = this.f404337d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        lr2 lr2Var = (lr2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            mr2 mr2Var = new mr2();
            if (bArr2 != null && bArr2.length > 0) {
                mr2Var.parseFrom(bArr2);
            }
            lr2Var.f404337d.add(mr2Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "item", this.f404337d, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
