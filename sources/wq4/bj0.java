package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bj0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395605d;

    /* renamed from: e, reason: collision with root package name */
    public int f395606e;

    /* renamed from: f, reason: collision with root package name */
    public long f395607f;

    /* renamed from: g, reason: collision with root package name */
    public long f395608g;

    /* renamed from: h, reason: collision with root package name */
    public long f395609h;

    /* renamed from: i, reason: collision with root package name */
    public long f395610i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bj0)) {
            return false;
        }
        bj0 bj0Var = (bj0) fVar;
        return oy0.f.a(this.BaseRequest, bj0Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395605d), Integer.valueOf(bj0Var.f395605d)) && oy0.f.a(Integer.valueOf(this.f395606e), Integer.valueOf(bj0Var.f395606e)) && oy0.f.a(Long.valueOf(this.f395607f), Long.valueOf(bj0Var.f395607f)) && oy0.f.a(Long.valueOf(this.f395608g), Long.valueOf(bj0Var.f395608g)) && oy0.f.a(Long.valueOf(this.f395609h), Long.valueOf(bj0Var.f395609h)) && oy0.f.a(Long.valueOf(this.f395610i), Long.valueOf(bj0Var.f395610i));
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
            aVar.e(2, this.f395605d);
            aVar.e(3, this.f395606e);
            aVar.h(4, this.f395607f);
            aVar.h(5, this.f395608g);
            aVar.h(6, this.f395609h);
            aVar.h(7, this.f395610i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395605d) + gl5.a.e(3, this.f395606e) + gl5.a.h(4, this.f395607f) + gl5.a.h(5, this.f395608g) + gl5.a.h(6, this.f395609h) + gl5.a.h(7, this.f395610i);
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
        bj0 bj0Var = (bj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    bj0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                bj0Var.f395605d = aVar3.g(iIntValue);
                return 0;
            case 3:
                bj0Var.f395606e = aVar3.g(iIntValue);
                return 0;
            case 4:
                bj0Var.f395607f = aVar3.i(iIntValue);
                return 0;
            case 5:
                bj0Var.f395608g = aVar3.i(iIntValue);
                return 0;
            case 6:
                bj0Var.f395609h = aVar3.i(iIntValue);
                return 0;
            case 7:
                bj0Var.f395610i = aVar3.i(iIntValue);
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
            eVar.d(jSONObject, "OpCode", Integer.valueOf(this.f395605d), false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f395606e), false);
            eVar.d(jSONObject, "WhichExtFunctionSwitch", Long.valueOf(this.f395607f), false);
            eVar.d(jSONObject, "ExtFunctionSwitchValue", Long.valueOf(this.f395608g), false);
            eVar.d(jSONObject, "WhichExtFunctionSwitch2", Long.valueOf(this.f395609h), false);
            eVar.d(jSONObject, "ExtFunctionSwitchValue2", Long.valueOf(this.f395610i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
