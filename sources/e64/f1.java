package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class f1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219082d;

    /* renamed from: e, reason: collision with root package name */
    public long f219083e;

    /* renamed from: f, reason: collision with root package name */
    public long f219084f;

    /* renamed from: g, reason: collision with root package name */
    public long f219085g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f219086h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) fVar;
        return oy0.f.a(this.BaseRequest, f1Var.BaseRequest) && oy0.f.a(this.f219082d, f1Var.f219082d) && oy0.f.a(Long.valueOf(this.f219083e), Long.valueOf(f1Var.f219083e)) && oy0.f.a(Long.valueOf(this.f219084f), Long.valueOf(f1Var.f219084f)) && oy0.f.a(Long.valueOf(this.f219085g), Long.valueOf(f1Var.f219085g)) && oy0.f.a(this.f219086h, f1Var.f219086h);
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
            com.tencent.mm.protobuf.g gVar = this.f219082d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.h(3, this.f219083e);
            aVar.h(4, this.f219084f);
            aVar.h(5, this.f219085g);
            aVar.g(6, 1, this.f219086h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f219082d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.h(3, this.f219083e) + gl5.a.h(4, this.f219084f) + gl5.a.h(5, this.f219085g) + gl5.a.g(6, 1, this.f219086h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219086h.clear();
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
        f1 f1Var = (f1) objArr[1];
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
                    f1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                f1Var.f219082d = aVar3.d(iIntValue);
                return 0;
            case 3:
                f1Var.f219083e = aVar3.i(iIntValue);
                return 0;
            case 4:
                f1Var.f219084f = aVar3.i(iIntValue);
                return 0;
            case 5:
                f1Var.f219085g = aVar3.i(iIntValue);
                return 0;
            case 6:
                f1Var.f219086h.add(aVar3.k(iIntValue));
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
            eVar.d(jSONObject, "context", this.f219082d, false);
            eVar.d(jSONObject, "op", Long.valueOf(this.f219083e), false);
            eVar.d(jSONObject, "start_key", Long.valueOf(this.f219084f), false);
            eVar.d(jSONObject, "limit", Long.valueOf(this.f219085g), false);
            eVar.d(jSONObject, "statusIds", this.f219086h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
