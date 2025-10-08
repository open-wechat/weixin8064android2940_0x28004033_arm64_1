package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class b11 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f395237d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395238e;

    /* renamed from: f, reason: collision with root package name */
    public kg1 f395239f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395240g;

    /* renamed from: h, reason: collision with root package name */
    public long f395241h;

    /* renamed from: i, reason: collision with root package name */
    public long f395242i;

    /* renamed from: m, reason: collision with root package name */
    public String f395243m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b11)) {
            return false;
        }
        b11 b11Var = (b11) fVar;
        return oy0.f.a(this.BaseRequest, b11Var.BaseRequest) && oy0.f.a(this.f395237d, b11Var.f395237d) && oy0.f.a(this.f395238e, b11Var.f395238e) && oy0.f.a(this.f395239f, b11Var.f395239f) && oy0.f.a(this.f395240g, b11Var.f395240g) && oy0.f.a(Long.valueOf(this.f395241h), Long.valueOf(b11Var.f395241h)) && oy0.f.a(Long.valueOf(this.f395242i), Long.valueOf(b11Var.f395242i)) && oy0.f.a(this.f395243m, b11Var.f395243m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f395237d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f395237d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f395238e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            kg1 kg1Var = this.f395239f;
            if (kg1Var != null) {
                aVar.i(4, kg1Var.computeSize());
                this.f395239f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395240g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            aVar.h(6, this.f395241h);
            aVar.h(7, this.f395242i);
            String str = this.f395243m;
            if (str != null) {
                aVar.j(8, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f395237d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f395238e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            kg1 kg1Var2 = this.f395239f;
            if (kg1Var2 != null) {
                i17 += gl5.a.i(4, kg1Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f395240g;
            if (gVar4 != null) {
                i17 += gl5.a.b(5, gVar4);
            }
            int iH = i17 + gl5.a.h(6, this.f395241h) + gl5.a.h(7, this.f395242i);
            String str2 = this.f395243m;
            return str2 != null ? iH + gl5.a.j(8, str2) : iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        b11 b11Var = (b11) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    b11Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    b11Var.f395237d = rq0Var3;
                }
                return 0;
            case 3:
                b11Var.f395238e = aVar3.d(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    kg1 kg1Var3 = new kg1();
                    if (bArr3 != null && bArr3.length > 0) {
                        kg1Var3.parseFrom(bArr3);
                    }
                    b11Var.f395239f = kg1Var3;
                }
                return 0;
            case 5:
                b11Var.f395240g = aVar3.d(iIntValue);
                return 0;
            case 6:
                b11Var.f395241h = aVar3.i(iIntValue);
                return 0;
            case 7:
                b11Var.f395242i = aVar3.i(iIntValue);
                return 0;
            case 8:
                b11Var.f395243m = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "finder_basereq", this.f395237d, false);
            eVar.d(jSONObject, "live_cookies", this.f395238e, false);
            eVar.d(jSONObject, "box_id", this.f395239f, false);
            eVar.d(jSONObject, "last_buffer", this.f395240g, false);
            eVar.d(jSONObject, "object_id", Long.valueOf(this.f395241h), false);
            eVar.d(jSONObject, "live_id", Long.valueOf(this.f395242i), false);
            eVar.d(jSONObject, "finder_username", this.f395243m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
