package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a24 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f394378d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f394379e;

    /* renamed from: f, reason: collision with root package name */
    public int f394380f;

    /* renamed from: g, reason: collision with root package name */
    public int f394381g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a24)) {
            return false;
        }
        a24 a24Var = (a24) fVar;
        return oy0.f.a(this.f394378d, a24Var.f394378d) && oy0.f.a(Integer.valueOf(this.f394379e), Integer.valueOf(a24Var.f394379e)) && oy0.f.a(Integer.valueOf(this.f394380f), Integer.valueOf(a24Var.f394380f)) && oy0.f.a(Integer.valueOf(this.f394381g), Integer.valueOf(a24Var.f394381g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394378d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f394379e);
            aVar.e(3, this.f394380f);
            aVar.e(4, this.f394381g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f394379e) + gl5.a.e(3, this.f394380f) + gl5.a.e(4, this.f394381g);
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
        a24 a24Var = (a24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                a24Var.f394379e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                a24Var.f394380f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            a24Var.f394381g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ab0 ab0Var = new ab0();
            if (bArr2 != null && bArr2.length > 0) {
                ab0Var.parseFrom(bArr2);
            }
            a24Var.f394378d.add(ab0Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedList linkedList = this.f394378d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "items", linkedList, false);
            eVar.d(jSONObject, "update_time", Integer.valueOf(this.f394379e), false);
            eVar.d(jSONObject, "expire_time", Integer.valueOf(this.f394380f), false);
            eVar.d(jSONObject, "max_dict_size", Integer.valueOf(this.f394381g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
