package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kh0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public b20 f403123d;

    /* renamed from: e, reason: collision with root package name */
    public String f403124e;

    /* renamed from: f, reason: collision with root package name */
    public String f403125f;

    /* renamed from: g, reason: collision with root package name */
    public long f403126g;

    /* renamed from: h, reason: collision with root package name */
    public String f403127h;

    /* renamed from: i, reason: collision with root package name */
    public int f403128i;

    /* renamed from: m, reason: collision with root package name */
    public int f403129m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kh0)) {
            return false;
        }
        kh0 kh0Var = (kh0) fVar;
        return oy0.f.a(this.f403123d, kh0Var.f403123d) && oy0.f.a(this.f403124e, kh0Var.f403124e) && oy0.f.a(this.f403125f, kh0Var.f403125f) && oy0.f.a(Long.valueOf(this.f403126g), Long.valueOf(kh0Var.f403126g)) && oy0.f.a(this.f403127h, kh0Var.f403127h) && oy0.f.a(Integer.valueOf(this.f403128i), Integer.valueOf(kh0Var.f403128i)) && oy0.f.a(Integer.valueOf(this.f403129m), Integer.valueOf(kh0Var.f403129m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b20 b20Var = this.f403123d;
            if (b20Var != null) {
                aVar.i(1, b20Var.computeSize());
                this.f403123d.writeFields(aVar);
            }
            String str = this.f403124e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403125f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f403126g);
            String str3 = this.f403127h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f403128i);
            aVar.e(7, this.f403129m);
            return 0;
        }
        if (i16 == 1) {
            b20 b20Var2 = this.f403123d;
            int i17 = b20Var2 != null ? 0 + gl5.a.i(1, b20Var2.computeSize()) : 0;
            String str4 = this.f403124e;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f403125f;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iH = i17 + gl5.a.h(4, this.f403126g);
            String str6 = this.f403127h;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            return iH + gl5.a.e(6, this.f403128i) + gl5.a.e(7, this.f403129m);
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
        kh0 kh0Var = (kh0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    b20 b20Var3 = new b20();
                    if (bArr != null && bArr.length > 0) {
                        b20Var3.parseFrom(bArr);
                    }
                    kh0Var.f403123d = b20Var3;
                }
                return 0;
            case 2:
                kh0Var.f403124e = aVar3.k(iIntValue);
                return 0;
            case 3:
                kh0Var.f403125f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kh0Var.f403126g = aVar3.i(iIntValue);
                return 0;
            case 5:
                kh0Var.f403127h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kh0Var.f403128i = aVar3.g(iIntValue);
                return 0;
            case 7:
                kh0Var.f403129m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            b20 b20Var = this.f403123d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "cmdItem", b20Var, false);
            eVar.d(jSONObject, "clientVersion", this.f403124e, false);
            eVar.d(jSONObject, "reversion", this.f403125f, false);
            eVar.d(jSONObject, "time", Long.valueOf(this.f403126g), false);
            eVar.d(jSONObject, "errStack", this.f403127h, false);
            eVar.d(jSONObject, "callSource", Integer.valueOf(this.f403128i), false);
            eVar.d(jSONObject, "msgType", Integer.valueOf(this.f403129m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
