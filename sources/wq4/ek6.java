package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ek6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398249d;

    /* renamed from: e, reason: collision with root package name */
    public dp3 f398250e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ek6)) {
            return false;
        }
        ek6 ek6Var = (ek6) fVar;
        return oy0.f.a(this.f398249d, ek6Var.f398249d) && oy0.f.a(this.f398250e, ek6Var.f398250e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398249d;
            if (str != null) {
                aVar.j(1, str);
            }
            dp3 dp3Var = this.f398250e;
            if (dp3Var != null) {
                aVar.i(2, dp3Var.computeSize());
                this.f398250e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f398249d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            dp3 dp3Var2 = this.f398250e;
            return dp3Var2 != null ? iJ + gl5.a.i(2, dp3Var2.computeSize()) : iJ;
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
        ek6 ek6Var = (ek6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ek6Var.f398249d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            dp3 dp3Var3 = new dp3();
            if (bArr != null && bArr.length > 0) {
                dp3Var3.parseFrom(bArr);
            }
            ek6Var.f398250e = dp3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398249d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "VerifyContent", str, false);
            eVar.d(jSONObject, "ImgInfoList", this.f398250e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
