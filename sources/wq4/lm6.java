package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class lm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q50 f404242d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f404243e = true;

    /* renamed from: f, reason: collision with root package name */
    public ul6 f404244f;

    /* renamed from: g, reason: collision with root package name */
    public String f404245g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lm6)) {
            return false;
        }
        lm6 lm6Var = (lm6) fVar;
        return oy0.f.a(this.f404242d, lm6Var.f404242d) && oy0.f.a(Boolean.valueOf(this.f404243e), Boolean.valueOf(lm6Var.f404243e)) && oy0.f.a(this.f404244f, lm6Var.f404244f) && oy0.f.a(this.f404245g, lm6Var.f404245g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q50 q50Var = this.f404242d;
            if (q50Var != null) {
                aVar.i(1, q50Var.computeSize());
                this.f404242d.writeFields(aVar);
            }
            aVar.a(2, this.f404243e);
            ul6 ul6Var = this.f404244f;
            if (ul6Var != null) {
                aVar.i(3, ul6Var.computeSize());
                this.f404244f.writeFields(aVar);
            }
            String str = this.f404245g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            q50 q50Var2 = this.f404242d;
            int i17 = (q50Var2 != null ? 0 + gl5.a.i(1, q50Var2.computeSize()) : 0) + gl5.a.a(2, this.f404243e);
            ul6 ul6Var2 = this.f404244f;
            if (ul6Var2 != null) {
                i17 += gl5.a.i(3, ul6Var2.computeSize());
            }
            String str2 = this.f404245g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        lm6 lm6Var = (lm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                q50 q50Var3 = new q50();
                if (bArr != null && bArr.length > 0) {
                    q50Var3.parseFrom(bArr);
                }
                lm6Var.f404242d = q50Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            lm6Var.f404243e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            lm6Var.f404245g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ul6 ul6Var3 = new ul6();
            if (bArr2 != null && bArr2.length > 0) {
                ul6Var3.parseFrom(bArr2);
            }
            lm6Var.f404244f = ul6Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            q50 q50Var = this.f404242d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ContentId", q50Var, false);
            eVar.d(jSONObject, "Valid", Boolean.valueOf(this.f404243e), false);
            eVar.d(jSONObject, "VideoCdnInfo", this.f404244f, false);
            eVar.d(jSONObject, "VideoApi", this.f404245g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
