package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class d1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f219062d;

    /* renamed from: e, reason: collision with root package name */
    public long f219063e;

    /* renamed from: f, reason: collision with root package name */
    public long f219064f;

    /* renamed from: g, reason: collision with root package name */
    public int f219065g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f219066h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) fVar;
        return oy0.f.a(this.BaseRequest, d1Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f219062d), Long.valueOf(d1Var.f219062d)) && oy0.f.a(Long.valueOf(this.f219063e), Long.valueOf(d1Var.f219063e)) && oy0.f.a(Long.valueOf(this.f219064f), Long.valueOf(d1Var.f219064f)) && oy0.f.a(Integer.valueOf(this.f219065g), Integer.valueOf(d1Var.f219065g)) && oy0.f.a(this.f219066h, d1Var.f219066h);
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
            aVar.h(2, this.f219062d);
            aVar.h(3, this.f219063e);
            aVar.h(4, this.f219064f);
            aVar.e(5, this.f219065g);
            aVar.g(6, 8, this.f219066h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f219062d) + gl5.a.h(3, this.f219063e) + gl5.a.h(4, this.f219064f) + gl5.a.e(5, this.f219065g) + gl5.a.g(6, 8, this.f219066h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219066h.clear();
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
        d1 d1Var = (d1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    d1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                d1Var.f219062d = aVar3.i(iIntValue);
                return 0;
            case 3:
                d1Var.f219063e = aVar3.i(iIntValue);
                return 0;
            case 4:
                d1Var.f219064f = aVar3.i(iIntValue);
                return 0;
            case 5:
                d1Var.f219065g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    h0 h0Var = new h0();
                    if (bArr3 != null && bArr3.length > 0) {
                        h0Var.parseFrom(bArr3);
                    }
                    d1Var.f219066h.add(h0Var);
                }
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
            eVar.d(jSONObject, "key", Long.valueOf(this.f219062d), false);
            eVar.d(jSONObject, "cover_agenda_key", Long.valueOf(this.f219063e), false);
            eVar.d(jSONObject, "keyValueConfigKey", Long.valueOf(this.f219064f), false);
            eVar.d(jSONObject, "flag", Integer.valueOf(this.f219065g), false);
            eVar.d(jSONObject, "icon_config_id_keys", this.f219066h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
