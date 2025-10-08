package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class b1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219035d;

    /* renamed from: e, reason: collision with root package name */
    public String f219036e;

    /* renamed from: f, reason: collision with root package name */
    public m2 f219037f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(this.BaseRequest, b1Var.BaseRequest) && oy0.f.a(this.f219035d, b1Var.f219035d) && oy0.f.a(this.f219036e, b1Var.f219036e) && oy0.f.a(this.f219037f, b1Var.f219037f);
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
            String str = this.f219035d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219036e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            m2 m2Var = this.f219037f;
            if (m2Var != null) {
                aVar.i(4, m2Var.computeSize());
                this.f219037f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f219035d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f219036e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            m2 m2Var2 = this.f219037f;
            return m2Var2 != null ? i17 + gl5.a.i(4, m2Var2.computeSize()) : i17;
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
        b1 b1Var = (b1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                b1Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            b1Var.f219035d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b1Var.f219036e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            m2 m2Var3 = new m2();
            if (bArr2 != null && bArr2.length > 0) {
                m2Var3.parseFrom(bArr2);
            }
            b1Var.f219037f = m2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "url", this.f219035d, false);
            eVar.d(jSONObject, "status_signature", this.f219036e, false);
            eVar.d(jSONObject, "status_signature_ext_info", this.f219037f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
