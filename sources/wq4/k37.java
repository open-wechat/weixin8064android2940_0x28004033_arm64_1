package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class k37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public l37 f402865d;

    /* renamed from: e */
    public final LinkedList f402866e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k37)) {
            return false;
        }
        k37 k37Var = (k37) fVar;
        return oy0.f.a(this.f402865d, k37Var.f402865d) && oy0.f.a(this.f402866e, k37Var.f402866e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402866e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l37 l37Var = this.f402865d;
            if (l37Var != null) {
                aVar.i(1, l37Var.computeSize());
                this.f402865d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            l37 l37Var2 = this.f402865d;
            return (l37Var2 != null ? 0 + gl5.a.i(1, l37Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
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
        k37 k37Var = (k37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                l37 l37Var3 = new l37();
                if (bArr2 != null && bArr2.length > 0) {
                    l37Var3.parseFrom(bArr2);
                }
                k37Var.f402865d = l37Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            l37 l37Var4 = new l37();
            if (bArr3 != null && bArr3.length > 0) {
                l37Var4.parseFrom(bArr3);
            }
            k37Var.f402866e.add(l37Var4);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            l37 l37Var = this.f402865d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "wxa_item", l37Var, false);
            eVar.d(jSONObject, "plugin_item_list", this.f402866e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
