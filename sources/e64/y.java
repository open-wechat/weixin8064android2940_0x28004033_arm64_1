package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219387d;

    /* renamed from: e, reason: collision with root package name */
    public String f219388e;

    /* renamed from: f, reason: collision with root package name */
    public String f219389f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f219390g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(this.f219387d, yVar.f219387d) && oy0.f.a(this.f219388e, yVar.f219388e) && oy0.f.a(this.f219389f, yVar.f219389f) && oy0.f.a(this.f219390g, yVar.f219390g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219390g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219387d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219388e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219389f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f219387d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f219388e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f219389f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 1, linkedList);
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
        y yVar = (y) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yVar.f219387d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yVar.f219388e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yVar.f219389f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        yVar.f219390g.add(aVar3.k(iIntValue));
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219387d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "status_id", str, false);
            eVar.d(jSONObject, "status_word", this.f219388e, false);
            eVar.d(jSONObject, "status_description", this.f219389f, false);
            eVar.d(jSONObject, "status_tags", this.f219390g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
