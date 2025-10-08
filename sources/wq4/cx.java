package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class cx extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396841d;

    /* renamed from: e, reason: collision with root package name */
    public String f396842e;

    /* renamed from: f, reason: collision with root package name */
    public long f396843f;

    /* renamed from: g, reason: collision with root package name */
    public String f396844g;

    /* renamed from: h, reason: collision with root package name */
    public String f396845h;

    /* renamed from: i, reason: collision with root package name */
    public int f396846i;

    /* renamed from: m, reason: collision with root package name */
    public String f396847m;

    /* renamed from: n, reason: collision with root package name */
    public String f396848n;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 727;
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkbigfileupload";
        lVar.f66574a = this;
        lVar.f66575b = new dx();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) fVar;
        return oy0.f.a(this.BaseRequest, cxVar.BaseRequest) && oy0.f.a(this.f396841d, cxVar.f396841d) && oy0.f.a(this.f396842e, cxVar.f396842e) && oy0.f.a(Long.valueOf(this.f396843f), Long.valueOf(cxVar.f396843f)) && oy0.f.a(this.f396844g, cxVar.f396844g) && oy0.f.a(this.f396845h, cxVar.f396845h) && oy0.f.a(Integer.valueOf(this.f396846i), Integer.valueOf(cxVar.f396846i)) && oy0.f.a(this.f396847m, cxVar.f396847m) && oy0.f.a(this.f396848n, cxVar.f396848n);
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
            String str = this.f396841d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396842e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f396843f);
            String str3 = this.f396844g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f396845h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f396846i);
            String str5 = this.f396847m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f396848n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f396841d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f396842e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            int iH = i17 + gl5.a.h(4, this.f396843f);
            String str9 = this.f396844g;
            if (str9 != null) {
                iH += gl5.a.j(5, str9);
            }
            String str10 = this.f396845h;
            if (str10 != null) {
                iH += gl5.a.j(6, str10);
            }
            int iE = iH + gl5.a.e(7, this.f396846i);
            String str11 = this.f396847m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f396848n;
            return str12 != null ? iE + gl5.a.j(9, str12) : iE;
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
        cx cxVar = (cx) objArr[1];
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
                    cxVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cxVar.f396841d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cxVar.f396842e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cxVar.f396843f = aVar3.i(iIntValue);
                return 0;
            case 5:
                cxVar.f396844g = aVar3.k(iIntValue);
                return 0;
            case 6:
                cxVar.f396845h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cxVar.f396846i = aVar3.g(iIntValue);
                return 0;
            case 8:
                cxVar.f396847m = aVar3.k(iIntValue);
                return 0;
            case 9:
                cxVar.f396848n = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "FromUserName", this.f396841d, false);
            eVar.d(jSONObject, "ToUserName", this.f396842e, false);
            eVar.d(jSONObject, "FileSize", Long.valueOf(this.f396843f), false);
            eVar.d(jSONObject, "AESKey", this.f396844g, false);
            eVar.d(jSONObject, "FileMd5", this.f396845h, false);
            eVar.d(jSONObject, "FileType", Integer.valueOf(this.f396846i), false);
            eVar.d(jSONObject, "FileExt", this.f396847m, false);
            eVar.d(jSONObject, "FileName", this.f396848n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
