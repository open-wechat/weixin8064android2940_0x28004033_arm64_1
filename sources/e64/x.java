package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219372d;

    /* renamed from: e */
    public final LinkedList f219373e = new LinkedList();

    /* renamed from: f */
    public int f219374f;

    /* renamed from: g */
    public String f219375g;

    /* renamed from: h */
    public String f219376h;

    /* renamed from: i */
    public int f219377i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(this.f219372d, xVar.f219372d) && oy0.f.a(this.f219373e, xVar.f219373e) && oy0.f.a(Integer.valueOf(this.f219374f), Integer.valueOf(xVar.f219374f)) && oy0.f.a(this.f219375g, xVar.f219375g) && oy0.f.a(this.f219376h, xVar.f219376h) && oy0.f.a(Integer.valueOf(this.f219377i), Integer.valueOf(xVar.f219377i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219373e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219372d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f219374f);
            String str2 = this.f219375g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f219376h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f219377i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f219372d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f219374f);
            String str5 = this.f219375g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f219376h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            return iJ + gl5.a.e(6, this.f219377i);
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
        x xVar = (x) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xVar.f219372d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    g0 g0Var = new g0();
                    if (bArr2 != null && bArr2.length > 0) {
                        g0Var.parseFrom(bArr2);
                    }
                    xVar.f219373e.add(g0Var);
                }
                return 0;
            case 3:
                xVar.f219374f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xVar.f219375g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xVar.f219376h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xVar.f219377i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219372d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "iconId", str, false);
            eVar.d(jSONObject, "iconActions", this.f219373e, false);
            eVar.d(jSONObject, "character_set_type", Integer.valueOf(this.f219374f), false);
            eVar.d(jSONObject, "cluster_id", this.f219375g, false);
            eVar.d(jSONObject, "cluster_present_type", this.f219376h, false);
            eVar.d(jSONObject, "cluster_present_version", Integer.valueOf(this.f219377i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
