package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class i2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219166d;

    /* renamed from: e, reason: collision with root package name */
    public String f219167e;

    /* renamed from: f, reason: collision with root package name */
    public long f219168f;

    /* renamed from: g, reason: collision with root package name */
    public String f219169g;

    /* renamed from: h, reason: collision with root package name */
    public int f219170h;

    /* renamed from: i, reason: collision with root package name */
    public String f219171i;

    /* renamed from: m, reason: collision with root package name */
    public String f219172m;

    /* renamed from: n, reason: collision with root package name */
    public String f219173n;

    /* renamed from: o, reason: collision with root package name */
    public String f219174o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) fVar;
        return oy0.f.a(this.BaseRequest, i2Var.BaseRequest) && oy0.f.a(this.f219166d, i2Var.f219166d) && oy0.f.a(this.f219167e, i2Var.f219167e) && oy0.f.a(Long.valueOf(this.f219168f), Long.valueOf(i2Var.f219168f)) && oy0.f.a(this.f219169g, i2Var.f219169g) && oy0.f.a(Integer.valueOf(this.f219170h), Integer.valueOf(i2Var.f219170h)) && oy0.f.a(this.f219171i, i2Var.f219171i) && oy0.f.a(this.f219172m, i2Var.f219172m) && oy0.f.a(this.f219173n, i2Var.f219173n) && oy0.f.a(this.f219174o, i2Var.f219174o);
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
            String str = this.f219166d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219167e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f219168f);
            String str3 = this.f219169g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f219170h);
            String str4 = this.f219171i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f219172m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f219173n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f219174o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f219166d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f219167e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iH = i17 + gl5.a.h(4, this.f219168f);
            String str10 = this.f219169g;
            if (str10 != null) {
                iH += gl5.a.j(5, str10);
            }
            int iE = iH + gl5.a.e(6, this.f219170h);
            String str11 = this.f219171i;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f219172m;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f219173n;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f219174o;
            return str14 != null ? iE + gl5.a.j(10, str14) : iE;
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
        i2 i2Var = (i2) objArr[1];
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
                    i2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                i2Var.f219166d = aVar3.k(iIntValue);
                return 0;
            case 3:
                i2Var.f219167e = aVar3.k(iIntValue);
                return 0;
            case 4:
                i2Var.f219168f = aVar3.i(iIntValue);
                return 0;
            case 5:
                i2Var.f219169g = aVar3.k(iIntValue);
                return 0;
            case 6:
                i2Var.f219170h = aVar3.g(iIntValue);
                return 0;
            case 7:
                i2Var.f219171i = aVar3.k(iIntValue);
                return 0;
            case 8:
                i2Var.f219172m = aVar3.k(iIntValue);
                return 0;
            case 9:
                i2Var.f219173n = aVar3.k(iIntValue);
                return 0;
            case 10:
                i2Var.f219174o = aVar3.k(iIntValue);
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
            eVar.d(jSONObject, "tag", this.f219166d, false);
            eVar.d(jSONObject, "source_id", this.f219167e, false);
            eVar.d(jSONObject, "card_key", Long.valueOf(this.f219168f), false);
            eVar.d(jSONObject, "status_id", this.f219169g, false);
            eVar.d(jSONObject, "modify_count", Integer.valueOf(this.f219170h), false);
            eVar.d(jSONObject, "to_enc_username", this.f219171i, false);
            eVar.d(jSONObject, "to_hash_username", this.f219172m, false);
            eVar.d(jSONObject, "client_msg_id", this.f219173n, false);
            eVar.d(jSONObject, "session_id", this.f219174o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
