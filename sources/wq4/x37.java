package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class x37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f413979d;

    /* renamed from: e */
    public LinkedList f413980e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x37)) {
            return false;
        }
        x37 x37Var = (x37) fVar;
        return oy0.f.a(this.f413979d, x37Var.f413979d) && oy0.f.a(this.f413980e, x37Var.f413980e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413979d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f413980e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f413979d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.f413980e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413980e.clear();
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
        x37 x37Var = (x37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            x37Var.f413979d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            y37 y37Var = new y37();
            if (bArr2 != null && bArr2.length > 0) {
                y37Var.parseFrom(bArr2);
            }
            x37Var.f413980e.add(y37Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f413979d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "activityName", str, false);
            eVar.d(jSONObject, "layoutList", this.f413980e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
