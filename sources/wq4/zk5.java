package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zk5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416132d;

    /* renamed from: e, reason: collision with root package name */
    public String f416133e;

    /* renamed from: f, reason: collision with root package name */
    public String f416134f;

    /* renamed from: g, reason: collision with root package name */
    public int f416135g;

    /* renamed from: h, reason: collision with root package name */
    public String f416136h;

    /* renamed from: i, reason: collision with root package name */
    public String f416137i;

    /* renamed from: m, reason: collision with root package name */
    public String f416138m;

    /* renamed from: n, reason: collision with root package name */
    public String f416139n;

    /* renamed from: o, reason: collision with root package name */
    public int f416140o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f416141p;

    /* renamed from: q, reason: collision with root package name */
    public mt3 f416142q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zk5)) {
            return false;
        }
        zk5 zk5Var = (zk5) fVar;
        return oy0.f.a(this.BaseResponse, zk5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f416132d), Integer.valueOf(zk5Var.f416132d)) && oy0.f.a(this.f416133e, zk5Var.f416133e) && oy0.f.a(this.f416134f, zk5Var.f416134f) && oy0.f.a(Integer.valueOf(this.f416135g), Integer.valueOf(zk5Var.f416135g)) && oy0.f.a(this.f416136h, zk5Var.f416136h) && oy0.f.a(this.f416137i, zk5Var.f416137i) && oy0.f.a(this.f416138m, zk5Var.f416138m) && oy0.f.a(this.f416139n, zk5Var.f416139n) && oy0.f.a(Integer.valueOf(this.f416140o), Integer.valueOf(zk5Var.f416140o)) && oy0.f.a(Boolean.valueOf(this.f416141p), Boolean.valueOf(zk5Var.f416141p)) && oy0.f.a(this.f416142q, zk5Var.f416142q);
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
            aVar.e(2, this.f416132d);
            String str = this.f416133e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f416134f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f416135g);
            String str3 = this.f416136h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f416137i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f416138m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f416139n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.e(10, this.f416140o);
            aVar.a(12, this.f416141p);
            mt3 mt3Var = this.f416142q;
            if (mt3Var != null) {
                aVar.i(13, mt3Var.computeSize());
                this.f416142q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416132d);
            String str7 = this.f416133e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f416134f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iE = i17 + gl5.a.e(5, this.f416135g);
            String str9 = this.f416136h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f416137i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f416138m;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f416139n;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            int iE2 = iE + gl5.a.e(10, this.f416140o) + gl5.a.a(12, this.f416141p);
            mt3 mt3Var2 = this.f416142q;
            return mt3Var2 != null ? iE2 + gl5.a.i(13, mt3Var2.computeSize()) : iE2;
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
        zk5 zk5Var = (zk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    zk5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zk5Var.f416132d = aVar3.g(iIntValue);
                return 0;
            case 3:
                zk5Var.f416133e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zk5Var.f416134f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zk5Var.f416135g = aVar3.g(iIntValue);
                return 0;
            case 6:
                zk5Var.f416136h = aVar3.k(iIntValue);
                return 0;
            case 7:
                zk5Var.f416137i = aVar3.k(iIntValue);
                return 0;
            case 8:
                zk5Var.f416138m = aVar3.k(iIntValue);
                return 0;
            case 9:
                zk5Var.f416139n = aVar3.k(iIntValue);
                return 0;
            case 10:
                zk5Var.f416140o = aVar3.g(iIntValue);
                return 0;
            case 11:
            default:
                return -1;
            case 12:
                zk5Var.f416141p = aVar3.c(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    mt3 mt3Var3 = new mt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        mt3Var3.parseFrom(bArr2);
                    }
                    zk5Var.f416142q = mt3Var3;
                }
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "JumpType", Integer.valueOf(this.f416132d), false);
            eVar.d(jSONObject, "UserName", this.f416133e, false);
            eVar.d(jSONObject, "WeappUrl", this.f416134f, false);
            eVar.d(jSONObject, "VersionType", Integer.valueOf(this.f416135g), false);
            eVar.d(jSONObject, "Appid", this.f416136h, false);
            eVar.d(jSONObject, "NickName", this.f416137i, false);
            eVar.d(jSONObject, "JumpUrl", this.f416138m, false);
            eVar.d(jSONObject, "WebviewJson", this.f416139n, false);
            eVar.d(jSONObject, "Version", Integer.valueOf(this.f416140o), false);
            eVar.d(jSONObject, "DisablePopups", Boolean.valueOf(this.f416141p), false);
            eVar.d(jSONObject, "LiteAppInfo", this.f416142q, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
