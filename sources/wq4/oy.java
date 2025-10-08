package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oy extends df5 {

    /* renamed from: d */
    public String f406881d;

    /* renamed from: e */
    public String f406882e;

    /* renamed from: f */
    public String f406883f;

    /* renamed from: g */
    public int f406884g;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 939;
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkmd5";
        lVar.f66574a = this;
        lVar.f66575b = new py();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oy)) {
            return false;
        }
        oy oyVar = (oy) fVar;
        return oy0.f.a(this.BaseRequest, oyVar.BaseRequest) && oy0.f.a(this.f406881d, oyVar.f406881d) && oy0.f.a(this.f406882e, oyVar.f406882e) && oy0.f.a(this.f406883f, oyVar.f406883f) && oy0.f.a(Integer.valueOf(this.f406884g), Integer.valueOf(oyVar.f406884g));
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
            String str = this.f406881d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406882e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406883f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f406884g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f406881d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f406882e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f406883f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            return i17 + gl5.a.e(5, this.f406884g);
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
        oy oyVar = (oy) objArr[1];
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
                oyVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            oyVar.f406881d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oyVar.f406882e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            oyVar.f406883f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        oyVar.f406884g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "fileid", this.f406881d, false);
            eVar.d(jSONObject, "md5", this.f406882e, false);
            eVar.d(jSONObject, "newmd5", this.f406883f, false);
            eVar.d(jSONObject, "crc32", Integer.valueOf(this.f406884g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
