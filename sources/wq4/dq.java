package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class dq extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397490d;

    /* renamed from: e, reason: collision with root package name */
    public String f397491e;

    /* renamed from: f, reason: collision with root package name */
    public String f397492f;

    /* renamed from: g, reason: collision with root package name */
    public int f397493g;

    /* renamed from: h, reason: collision with root package name */
    public long f397494h;

    /* renamed from: i, reason: collision with root package name */
    public String f397495i;

    /* renamed from: m, reason: collision with root package name */
    public String f397496m;

    /* renamed from: n, reason: collision with root package name */
    public String f397497n;

    /* renamed from: o, reason: collision with root package name */
    public int f397498o;

    /* renamed from: p, reason: collision with root package name */
    public int f397499p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) fVar;
        return oy0.f.a(this.BaseResponse, dqVar.BaseResponse) && oy0.f.a(this.f397490d, dqVar.f397490d) && oy0.f.a(this.f397491e, dqVar.f397491e) && oy0.f.a(this.f397492f, dqVar.f397492f) && oy0.f.a(Integer.valueOf(this.f397493g), Integer.valueOf(dqVar.f397493g)) && oy0.f.a(Long.valueOf(this.f397494h), Long.valueOf(dqVar.f397494h)) && oy0.f.a(this.f397495i, dqVar.f397495i) && oy0.f.a(this.f397496m, dqVar.f397496m) && oy0.f.a(this.f397497n, dqVar.f397497n) && oy0.f.a(Integer.valueOf(this.f397498o), Integer.valueOf(dqVar.f397498o)) && oy0.f.a(Integer.valueOf(this.f397499p), Integer.valueOf(dqVar.f397499p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f397490d;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f397491e;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397492f;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(9, this.f397493g);
            aVar.h(10, this.f397494h);
            String str4 = this.f397495i;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f397496m;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f397497n;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            aVar.e(14, this.f397498o);
            aVar.e(15, this.f397499p);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str7 = this.f397490d;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f397491e;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f397492f;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            int iE = i17 + gl5.a.e(9, this.f397493g) + gl5.a.h(10, this.f397494h);
            String str10 = this.f397495i;
            if (str10 != null) {
                iE += gl5.a.j(11, str10);
            }
            String str11 = this.f397496m;
            if (str11 != null) {
                iE += gl5.a.j(12, str11);
            }
            String str12 = this.f397497n;
            if (str12 != null) {
                iE += gl5.a.j(13, str12);
            }
            return iE + gl5.a.e(14, this.f397498o) + gl5.a.e(15, this.f397499p);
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
        dq dqVar = (dq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                dqVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            dqVar.f397490d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            dqVar.f397491e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            dqVar.f397492f = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 9:
                dqVar.f397493g = aVar3.g(iIntValue);
                return 0;
            case 10:
                dqVar.f397494h = aVar3.i(iIntValue);
                return 0;
            case 11:
                dqVar.f397495i = aVar3.k(iIntValue);
                return 0;
            case 12:
                dqVar.f397496m = aVar3.k(iIntValue);
                return 0;
            case 13:
                dqVar.f397497n = aVar3.k(iIntValue);
                return 0;
            case 14:
                dqVar.f397498o = aVar3.g(iIntValue);
                return 0;
            case 15:
                dqVar.f397499p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "ClientImgId", this.f397490d, false);
            eVar.d(jSONObject, "FromUserName", this.f397491e, false);
            eVar.d(jSONObject, "ToUserName", this.f397492f, false);
            eVar.d(jSONObject, "CreateTime", Integer.valueOf(this.f397493g), false);
            eVar.d(jSONObject, "NewMsgId", Long.valueOf(this.f397494h), false);
            eVar.d(jSONObject, "AESKey", this.f397495i, false);
            eVar.d(jSONObject, "FileId", this.f397496m, false);
            eVar.d(jSONObject, "MsgSource", this.f397497n, false);
            eVar.d(jSONObject, "ActionFlag", Integer.valueOf(this.f397498o), false);
            eVar.d(jSONObject, "NoCommit", Integer.valueOf(this.f397499p), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
