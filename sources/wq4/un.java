package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class un extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f411785d;

    /* renamed from: e */
    public int f411786e;

    /* renamed from: f */
    public String f411787f;

    /* renamed from: g */
    public final LinkedList f411788g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f411789h = new LinkedList();

    /* renamed from: i */
    public int f411790i;

    /* renamed from: m */
    public String f411791m;

    /* renamed from: n */
    public int f411792n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof un)) {
            return false;
        }
        un unVar = (un) fVar;
        return oy0.f.a(Long.valueOf(this.f411785d), Long.valueOf(unVar.f411785d)) && oy0.f.a(Integer.valueOf(this.f411786e), Integer.valueOf(unVar.f411786e)) && oy0.f.a(this.f411787f, unVar.f411787f) && oy0.f.a(this.f411788g, unVar.f411788g) && oy0.f.a(this.f411789h, unVar.f411789h) && oy0.f.a(Integer.valueOf(this.f411790i), Integer.valueOf(unVar.f411790i)) && oy0.f.a(this.f411791m, unVar.f411791m) && oy0.f.a(Integer.valueOf(this.f411792n), Integer.valueOf(unVar.f411792n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411789h;
        LinkedList linkedList2 = this.f411788g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411785d);
            aVar.e(2, this.f411786e);
            String str = this.f411787f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 1, linkedList2);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f411790i);
            String str2 = this.f411791m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f411792n);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411785d) + 0 + gl5.a.e(2, this.f411786e);
            String str3 = this.f411787f;
            if (str3 != null) {
                iH += gl5.a.j(3, str3);
            }
            int iG = iH + gl5.a.g(4, 1, linkedList2) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f411790i);
            String str4 = this.f411791m;
            if (str4 != null) {
                iG += gl5.a.j(7, str4);
            }
            return iG + gl5.a.e(8, this.f411792n);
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
        un unVar = (un) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                unVar.f411785d = aVar3.i(iIntValue);
                return 0;
            case 2:
                unVar.f411786e = aVar3.g(iIntValue);
                return 0;
            case 3:
                unVar.f411787f = aVar3.k(iIntValue);
                return 0;
            case 4:
                unVar.f411788g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    bo boVar = new bo();
                    if (bArr2 != null && bArr2.length > 0) {
                        boVar.parseFrom(bArr2);
                    }
                    unVar.f411789h.add(boVar);
                }
                return 0;
            case 6:
                unVar.f411790i = aVar3.g(iIntValue);
                return 0;
            case 7:
                unVar.f411791m = aVar3.k(iIntValue);
                return 0;
            case 8:
                unVar.f411792n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f411785d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BusinessType", lValueOf, false);
            eVar.d(jSONObject, "ContinueFlag", Integer.valueOf(this.f411786e), false);
            eVar.d(jSONObject, "Title", this.f411787f, false);
            eVar.d(jSONObject, "KeyWordList", this.f411788g, false);
            eVar.d(jSONObject, "ItemList", this.f411789h, false);
            eVar.d(jSONObject, "TotalCount", Integer.valueOf(this.f411790i), false);
            eVar.d(jSONObject, "SearchID", this.f411791m, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f411792n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
