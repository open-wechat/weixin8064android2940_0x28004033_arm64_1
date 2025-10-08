package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class yl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public kg1 f415304d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415305e;

    /* renamed from: f, reason: collision with root package name */
    public long f415306f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f415307g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public long f415308h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yl)) {
            return false;
        }
        yl ylVar = (yl) fVar;
        return oy0.f.a(this.f415304d, ylVar.f415304d) && oy0.f.a(this.f415305e, ylVar.f415305e) && oy0.f.a(Long.valueOf(this.f415306f), Long.valueOf(ylVar.f415306f)) && oy0.f.a(this.f415307g, ylVar.f415307g) && oy0.f.a(Long.valueOf(this.f415308h), Long.valueOf(ylVar.f415308h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415307g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kg1 kg1Var = this.f415304d;
            if (kg1Var != null) {
                aVar.i(1, kg1Var.computeSize());
                this.f415304d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f415305e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f415306f);
            aVar.g(4, 8, linkedList);
            aVar.h(5, this.f415308h);
            return 0;
        }
        if (i16 == 1) {
            kg1 kg1Var2 = this.f415304d;
            int i17 = kg1Var2 != null ? 0 + gl5.a.i(1, kg1Var2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f415305e;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.h(3, this.f415306f) + gl5.a.g(4, 8, linkedList) + gl5.a.h(5, this.f415308h);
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
        yl ylVar = (yl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kg1 kg1Var3 = new kg1();
                if (bArr2 != null && bArr2.length > 0) {
                    kg1Var3.parseFrom(bArr2);
                }
                ylVar.f415304d = kg1Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ylVar.f415305e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ylVar.f415306f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            ylVar.f415308h = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            em emVar = new em();
            if (bArr3 != null && bArr3.length > 0) {
                emVar.parseFrom(bArr3);
            }
            ylVar.f415307g.add(emVar);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kg1 kg1Var = this.f415304d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "boxId", kg1Var, false);
            eVar.d(jSONObject, "last_buffer", this.f415305e, false);
            eVar.d(jSONObject, "live_id", Long.valueOf(this.f415306f), false);
            eVar.d(jSONObject, "boxMsgs", this.f415307g, false);
            eVar.d(jSONObject, "lastEnterTimeStamp", Long.valueOf(this.f415308h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
