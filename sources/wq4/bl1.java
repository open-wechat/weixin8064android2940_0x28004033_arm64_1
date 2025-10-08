package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class bl1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f395682d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395683e;

    /* renamed from: f, reason: collision with root package name */
    public long f395684f;

    /* renamed from: g, reason: collision with root package name */
    public long f395685g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f395686h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f395687i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bl1)) {
            return false;
        }
        bl1 bl1Var = (bl1) fVar;
        return oy0.f.a(this.BaseRequest, bl1Var.BaseRequest) && oy0.f.a(this.f395682d, bl1Var.f395682d) && oy0.f.a(this.f395683e, bl1Var.f395683e) && oy0.f.a(Long.valueOf(this.f395684f), Long.valueOf(bl1Var.f395684f)) && oy0.f.a(Long.valueOf(this.f395685g), Long.valueOf(bl1Var.f395685g)) && oy0.f.a(this.f395686h, bl1Var.f395686h) && oy0.f.a(this.f395687i, bl1Var.f395687i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395686h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f395682d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f395682d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f395683e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.h(4, this.f395684f);
            aVar.h(5, this.f395685g);
            aVar.g(6, 8, linkedList);
            String str = this.f395687i;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f395682d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395683e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            int iH = i17 + gl5.a.h(4, this.f395684f) + gl5.a.h(5, this.f395685g) + gl5.a.g(6, 8, linkedList);
            String str2 = this.f395687i;
            return str2 != null ? iH + gl5.a.j(7, str2) : iH;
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
        bl1 bl1Var = (bl1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    bl1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    bl1Var.f395682d = rq0Var3;
                }
                return 0;
            case 3:
                bl1Var.f395683e = aVar3.d(iIntValue);
                return 0;
            case 4:
                bl1Var.f395684f = aVar3.i(iIntValue);
                return 0;
            case 5:
                bl1Var.f395685g = aVar3.i(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    bm bmVar = new bm();
                    if (bArr4 != null && bArr4.length > 0) {
                        bmVar.parseFrom(bArr4);
                    }
                    bl1Var.f395686h.add(bmVar);
                }
                return 0;
            case 7:
                bl1Var.f395687i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "finder_basereq", this.f395682d, false);
            eVar.d(jSONObject, "live_cookies", this.f395683e, false);
            eVar.d(jSONObject, "object_id", Long.valueOf(this.f395684f), false);
            eVar.d(jSONObject, "live_id", Long.valueOf(this.f395685g), false);
            eVar.d(jSONObject, "box_list", this.f395686h, false);
            eVar.d(jSONObject, "finder_username", this.f395687i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
