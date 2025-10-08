package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class os extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f406762d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406763e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406764f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof os)) {
            return false;
        }
        os osVar = (os) fVar;
        return oy0.f.a(this.f406762d, osVar.f406762d) && oy0.f.a(this.f406763e, osVar.f406763e) && oy0.f.a(this.f406764f, osVar.f406764f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406762d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f406763e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406764f;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            com.tencent.mm.protobuf.g gVar3 = this.f406763e;
            if (gVar3 != null) {
                iG += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f406764f;
            return gVar4 != null ? iG + gl5.a.b(3, gVar4) : iG;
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
        os osVar = (os) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                osVar.f406763e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            osVar.f406764f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            di6 di6Var = new di6();
            if (bArr2 != null && bArr2.length > 0) {
                di6Var.parseFrom(bArr2);
            }
            osVar.f406762d.add(di6Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedList linkedList = this.f406762d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "CdnUrlInfo", linkedList, false);
            eVar.d(jSONObject, "CoverUrl", this.f406763e, false);
            eVar.d(jSONObject, "ArticleUrl", this.f406764f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
