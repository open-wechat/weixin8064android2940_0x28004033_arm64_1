package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class pm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407452d;

    /* renamed from: e, reason: collision with root package name */
    public int f407453e;

    /* renamed from: f, reason: collision with root package name */
    public int f407454f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f407455g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f407456h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) fVar;
        return oy0.f.a(Integer.valueOf(this.f407452d), Integer.valueOf(pmVar.f407452d)) && oy0.f.a(Integer.valueOf(this.f407453e), Integer.valueOf(pmVar.f407453e)) && oy0.f.a(Integer.valueOf(this.f407454f), Integer.valueOf(pmVar.f407454f)) && oy0.f.a(this.f407455g, pmVar.f407455g) && oy0.f.a(this.f407456h, pmVar.f407456h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407456h;
        LinkedList linkedList2 = this.f407455g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407452d);
            aVar.e(2, this.f407453e);
            aVar.e(5, this.f407454f);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f407452d) + 0 + gl5.a.e(2, this.f407453e) + gl5.a.e(5, this.f407454f) + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        pm pmVar = (pm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pmVar.f407452d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pmVar.f407453e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                om omVar = new om();
                if (bArr2 != null && bArr2.length > 0) {
                    omVar.parseFrom(bArr2);
                }
                pmVar.f407455g.add(omVar);
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            pmVar.f407454f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            om omVar2 = new om();
            if (bArr3 != null && bArr3.length > 0) {
                omVar2.parseFrom(bArr3);
            }
            pmVar.f407456h.add(omVar2);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f407452d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "LongConnectIPCount", numValueOf, false);
            eVar.d(jSONObject, "ShortConnectIPCount", Integer.valueOf(this.f407453e), false);
            eVar.d(jSONObject, "Seq", Integer.valueOf(this.f407454f), false);
            eVar.d(jSONObject, "LongConnectIPList", this.f407455g, false);
            eVar.d(jSONObject, "ShortConnectIPList", this.f407456h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
