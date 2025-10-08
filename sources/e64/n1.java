package e64;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219249d;

    /* renamed from: e */
    public String f219250e;

    /* renamed from: f */
    public String f219251f;

    /* renamed from: g */
    public int f219252g;

    /* renamed from: h */
    public int f219253h;

    /* renamed from: i */
    public int f219254i;

    /* renamed from: m */
    public long f219255m;

    /* renamed from: n */
    public int f219256n;

    /* renamed from: o */
    public String f219257o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) fVar;
        return oy0.f.a(this.f219249d, n1Var.f219249d) && oy0.f.a(this.f219250e, n1Var.f219250e) && oy0.f.a(this.f219251f, n1Var.f219251f) && oy0.f.a(Integer.valueOf(this.f219252g), Integer.valueOf(n1Var.f219252g)) && oy0.f.a(Integer.valueOf(this.f219253h), Integer.valueOf(n1Var.f219253h)) && oy0.f.a(Integer.valueOf(this.f219254i), Integer.valueOf(n1Var.f219254i)) && oy0.f.a(Long.valueOf(this.f219255m), Long.valueOf(n1Var.f219255m)) && oy0.f.a(Integer.valueOf(this.f219256n), Integer.valueOf(n1Var.f219256n)) && oy0.f.a(this.f219257o, n1Var.f219257o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219249d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219250e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219251f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f219252g);
            aVar.e(5, this.f219253h);
            aVar.e(6, this.f219254i);
            aVar.h(7, this.f219255m);
            aVar.e(8, this.f219256n);
            String str4 = this.f219257o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219249d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f219250e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f219251f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f219252g) + gl5.a.e(5, this.f219253h) + gl5.a.e(6, this.f219254i) + gl5.a.h(7, this.f219255m) + gl5.a.e(8, this.f219256n);
            String str8 = this.f219257o;
            return str8 != null ? iE + gl5.a.j(9, str8) : iE;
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
        n1 n1Var = (n1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n1Var.f219249d = aVar3.k(iIntValue);
                return 0;
            case 2:
                n1Var.f219250e = aVar3.k(iIntValue);
                return 0;
            case 3:
                n1Var.f219251f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n1Var.f219252g = aVar3.g(iIntValue);
                return 0;
            case 5:
                n1Var.f219253h = aVar3.g(iIntValue);
                return 0;
            case 6:
                n1Var.f219254i = aVar3.g(iIntValue);
                return 0;
            case 7:
                n1Var.f219255m = aVar3.i(iIntValue);
                return 0;
            case 8:
                n1Var.f219256n = aVar3.g(iIntValue);
                return 0;
            case 9:
                n1Var.f219257o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219249d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "text_status_id", str, false);
            eVar.d(jSONObject, "topic_id", this.f219250e, false);
            eVar.d(jSONObject, "ext_info", this.f219251f, false);
            eVar.d(jSONObject, "liked_count", Integer.valueOf(this.f219252g), false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f219253h), false);
            eVar.d(jSONObject, "referenced_count", Integer.valueOf(this.f219254i), false);
            eVar.d(jSONObject, "key", Long.valueOf(this.f219255m), false);
            eVar.d(jSONObject, "comment_count", Integer.valueOf(this.f219256n), false);
            eVar.d(jSONObject, "private_info", this.f219257o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
