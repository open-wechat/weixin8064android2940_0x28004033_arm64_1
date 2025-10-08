package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class o extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219258d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f219259e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f219260f;

    /* renamed from: g, reason: collision with root package name */
    public long f219261g;

    /* renamed from: h, reason: collision with root package name */
    public String f219262h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.BaseRequest, oVar.BaseRequest) && oy0.f.a(this.f219258d, oVar.f219258d) && oy0.f.a(this.f219259e, oVar.f219259e) && oy0.f.a(this.f219260f, oVar.f219260f) && oy0.f.a(Long.valueOf(this.f219261g), Long.valueOf(oVar.f219261g)) && oy0.f.a(this.f219262h, oVar.f219262h);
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
            String str = this.f219258d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f219259e);
            String str2 = this.f219260f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f219261g);
            String str3 = this.f219262h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f219258d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f219259e);
            String str5 = this.f219260f;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            int iH = iG + gl5.a.h(5, this.f219261g);
            String str6 = this.f219262h;
            return str6 != null ? iH + gl5.a.j(6, str6) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219259e.clear();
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
        o oVar = (o) objArr[1];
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
                    oVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                oVar.f219258d = aVar3.k(iIntValue);
                return 0;
            case 3:
                oVar.f219259e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                oVar.f219260f = aVar3.k(iIntValue);
                return 0;
            case 5:
                oVar.f219261g = aVar3.i(iIntValue);
                return 0;
            case 6:
                oVar.f219262h = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "text_status_ext_info", this.f219258d, false);
            eVar.d(jSONObject, "blacklist_usernames", this.f219259e, false);
            eVar.d(jSONObject, "text_status_id", this.f219260f, false);
            eVar.d(jSONObject, "mod_status_option", Long.valueOf(this.f219261g), false);
            eVar.d(jSONObject, "private_info", this.f219262h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
