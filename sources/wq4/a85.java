package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a85 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394530d;

    /* renamed from: e, reason: collision with root package name */
    public int f394531e;

    /* renamed from: f, reason: collision with root package name */
    public int f394532f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f394533g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f394534h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a85)) {
            return false;
        }
        a85 a85Var = (a85) fVar;
        return oy0.f.a(Integer.valueOf(this.f394530d), Integer.valueOf(a85Var.f394530d)) && oy0.f.a(Integer.valueOf(this.f394531e), Integer.valueOf(a85Var.f394531e)) && oy0.f.a(Integer.valueOf(this.f394532f), Integer.valueOf(a85Var.f394532f)) && oy0.f.a(this.f394533g, a85Var.f394533g) && oy0.f.a(Integer.valueOf(this.f394534h), Integer.valueOf(a85Var.f394534h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394533g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394530d);
            aVar.e(2, this.f394531e);
            aVar.e(3, this.f394532f);
            aVar.g(4, 1, linkedList);
            aVar.e(5, this.f394534h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f394530d) + 0 + gl5.a.e(2, this.f394531e) + gl5.a.e(3, this.f394532f) + gl5.a.g(4, 1, linkedList) + gl5.a.e(5, this.f394534h);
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
        a85 a85Var = (a85) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a85Var.f394530d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a85Var.f394531e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a85Var.f394532f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a85Var.f394533g.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a85Var.f394534h = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394530d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "DirectShowTs", numValueOf, false);
            eVar.d(jSONObject, "ShowAndRefleshTs", Integer.valueOf(this.f394531e), false);
            eVar.d(jSONObject, "Category", Integer.valueOf(this.f394532f), false);
            eVar.d(jSONObject, "DocidList", this.f394533g, false);
            eVar.d(jSONObject, "NeedCache", Integer.valueOf(this.f394534h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
