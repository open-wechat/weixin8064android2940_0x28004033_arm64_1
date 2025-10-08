package wq4;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class km5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403258d;

    /* renamed from: e, reason: collision with root package name */
    public String f403259e;

    /* renamed from: f, reason: collision with root package name */
    public int f403260f;

    /* renamed from: g, reason: collision with root package name */
    public jm5 f403261g;

    /* renamed from: h, reason: collision with root package name */
    public String f403262h;

    /* renamed from: i, reason: collision with root package name */
    public int f403263i;

    /* renamed from: m, reason: collision with root package name */
    public String f403264m;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6691;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendfileuploadmsg";
        lVar.f66574a = this;
        lVar.f66575b = new lm5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof km5)) {
            return false;
        }
        km5 km5Var = (km5) fVar;
        return oy0.f.a(this.BaseRequest, km5Var.BaseRequest) && oy0.f.a(this.f403258d, km5Var.f403258d) && oy0.f.a(this.f403259e, km5Var.f403259e) && oy0.f.a(Integer.valueOf(this.f403260f), Integer.valueOf(km5Var.f403260f)) && oy0.f.a(this.f403261g, km5Var.f403261g) && oy0.f.a(this.f403262h, km5Var.f403262h) && oy0.f.a(Integer.valueOf(this.f403263i), Integer.valueOf(km5Var.f403263i)) && oy0.f.a(this.f403264m, km5Var.f403264m);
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
            String str = this.f403258d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403259e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f403260f);
            jm5 jm5Var = this.f403261g;
            if (jm5Var != null) {
                aVar.i(5, jm5Var.computeSize());
                this.f403261g.writeFields(aVar);
            }
            String str3 = this.f403262h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f403263i);
            String str4 = this.f403264m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f403258d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f403259e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f403260f);
            jm5 jm5Var2 = this.f403261g;
            if (jm5Var2 != null) {
                iE += gl5.a.i(5, jm5Var2.computeSize());
            }
            String str7 = this.f403262h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f403263i);
            String str8 = this.f403264m;
            return str8 != null ? iE2 + gl5.a.j(8, str8) : iE2;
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
        km5 km5Var = (km5) objArr[1];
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
                    km5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                km5Var.f403258d = aVar3.k(iIntValue);
                return 0;
            case 3:
                km5Var.f403259e = aVar3.k(iIntValue);
                return 0;
            case 4:
                km5Var.f403260f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    jm5 jm5Var3 = new jm5();
                    if (bArr2 != null && bArr2.length > 0) {
                        jm5Var3.parseFrom(bArr2);
                    }
                    km5Var.f403261g = jm5Var3;
                }
                return 0;
            case 6:
                km5Var.f403262h = aVar3.k(iIntValue);
                return 0;
            case 7:
                km5Var.f403263i = aVar3.g(iIntValue);
                return 0;
            case 8:
                km5Var.f403264m = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "toUserName", this.f403258d, false);
            eVar.d(jSONObject, "clientMsgID", this.f403259e, false);
            eVar.d(jSONObject, "action", Integer.valueOf(this.f403260f), false);
            eVar.d(jSONObject, "fileInfo", this.f403261g, false);
            eVar.d(jSONObject, "fileUploadToken", this.f403262h, false);
            eVar.d(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.f403263i), false);
            eVar.d(jSONObject, "lanInfo", this.f403264m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
