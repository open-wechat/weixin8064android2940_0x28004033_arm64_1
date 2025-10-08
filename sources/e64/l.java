package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219212d;

    /* renamed from: e, reason: collision with root package name */
    public long f219213e;

    /* renamed from: f, reason: collision with root package name */
    public int f219214f;

    /* renamed from: g, reason: collision with root package name */
    public long f219215g;

    /* renamed from: h, reason: collision with root package name */
    public int f219216h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f219217i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f219218m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f219212d, lVar.f219212d) && oy0.f.a(Long.valueOf(this.f219213e), Long.valueOf(lVar.f219213e)) && oy0.f.a(Integer.valueOf(this.f219214f), Integer.valueOf(lVar.f219214f)) && oy0.f.a(Long.valueOf(this.f219215g), Long.valueOf(lVar.f219215g)) && oy0.f.a(Integer.valueOf(this.f219216h), Integer.valueOf(lVar.f219216h)) && oy0.f.a(this.f219217i, lVar.f219217i) && oy0.f.a(this.f219218m, lVar.f219218m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219218m;
        LinkedList linkedList2 = this.f219217i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219212d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f219213e);
            aVar.e(3, this.f219214f);
            aVar.h(4, this.f219215g);
            aVar.e(5, this.f219216h);
            aVar.g(6, 8, linkedList2);
            aVar.g(7, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f219212d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f219213e) + gl5.a.e(3, this.f219214f) + gl5.a.h(4, this.f219215g) + gl5.a.e(5, this.f219216h) + gl5.a.g(6, 8, linkedList2) + gl5.a.g(7, 1, linkedList);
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lVar.f219212d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lVar.f219213e = aVar3.i(iIntValue);
                return 0;
            case 3:
                lVar.f219214f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lVar.f219215g = aVar3.i(iIntValue);
                return 0;
            case 5:
                lVar.f219216h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    k kVar = new k();
                    if (bArr2 != null && bArr2.length > 0) {
                        kVar.parseFrom(bArr2);
                    }
                    lVar.f219217i.add(kVar);
                }
                return 0;
            case 7:
                lVar.f219218m.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219212d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "hb_id", str, false);
            eVar.d(jSONObject, "total_amt", Long.valueOf(this.f219213e), false);
            eVar.d(jSONObject, "total_num", Integer.valueOf(this.f219214f), false);
            eVar.d(jSONObject, "recv_amt", Long.valueOf(this.f219215g), false);
            eVar.d(jSONObject, "recv_num", Integer.valueOf(this.f219216h), false);
            eVar.d(jSONObject, "recv_records", this.f219217i, false);
            eVar.d(jSONObject, "exclusive_username", this.f219218m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
