package e64;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219000d;

    /* renamed from: e, reason: collision with root package name */
    public String f219001e;

    /* renamed from: f, reason: collision with root package name */
    public String f219002f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f219003g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f219004h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) fVar;
        return oy0.f.a(this.f219000d, a0Var.f219000d) && oy0.f.a(this.f219001e, a0Var.f219001e) && oy0.f.a(this.f219002f, a0Var.f219002f) && oy0.f.a(Boolean.valueOf(this.f219003g), Boolean.valueOf(a0Var.f219003g)) && oy0.f.a(Boolean.valueOf(this.f219004h), Boolean.valueOf(a0Var.f219004h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219000d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219001e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219002f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f219003g);
            aVar.a(5, this.f219004h);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f219000d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f219001e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f219002f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.a(4, this.f219003g) + gl5.a.a(5, this.f219004h);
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
        a0 a0Var = (a0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a0Var.f219000d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a0Var.f219001e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a0Var.f219002f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a0Var.f219003g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        a0Var.f219004h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219000d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "emojiMd5", str, false);
            eVar.d(jSONObject, "cdnUrl", this.f219001e, false);
            eVar.d(jSONObject, "emojiPath", this.f219002f, false);
            eVar.d(jSONObject, "isLoadedEmoji", Boolean.valueOf(this.f219003g), false);
            eVar.d(jSONObject, "isNeedEmoji", Boolean.valueOf(this.f219004h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
