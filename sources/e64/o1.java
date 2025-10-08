package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219278d;

    /* renamed from: e, reason: collision with root package name */
    public int f219279e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f219280f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f219281g;

    /* renamed from: h, reason: collision with root package name */
    public long f219282h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) fVar;
        return oy0.f.a(this.f219278d, o1Var.f219278d) && oy0.f.a(Integer.valueOf(this.f219279e), Integer.valueOf(o1Var.f219279e)) && oy0.f.a(this.f219280f, o1Var.f219280f) && oy0.f.a(Integer.valueOf(this.f219281g), Integer.valueOf(o1Var.f219281g)) && oy0.f.a(Long.valueOf(this.f219282h), Long.valueOf(o1Var.f219282h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219280f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219278d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f219279e);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f219281g);
            aVar.h(5, this.f219282h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f219278d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f219279e) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f219281g) + gl5.a.h(5, this.f219282h);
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
        o1 o1Var = (o1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o1Var.f219278d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o1Var.f219279e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                o1Var.f219281g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            o1Var.f219282h = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            g0 g0Var = new g0();
            if (bArr2 != null && bArr2.length > 0) {
                g0Var.parseFrom(bArr2);
            }
            o1Var.f219280f.add(g0Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219278d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "iconId", str, false);
            eVar.d(jSONObject, "showType", Integer.valueOf(this.f219279e), false);
            eVar.d(jSONObject, "actions", this.f219280f, false);
            eVar.d(jSONObject, "characterSetType", Integer.valueOf(this.f219281g), false);
            eVar.d(jSONObject, "flag", Long.valueOf(this.f219282h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
