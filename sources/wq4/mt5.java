package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class mt5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405147d;

    /* renamed from: e, reason: collision with root package name */
    public int f405148e;

    /* renamed from: f, reason: collision with root package name */
    public int f405149f;

    /* renamed from: g, reason: collision with root package name */
    public String f405150g;

    /* renamed from: h, reason: collision with root package name */
    public String f405151h;

    /* renamed from: i, reason: collision with root package name */
    public int f405152i;

    /* renamed from: m, reason: collision with root package name */
    public sv3 f405153m;

    /* renamed from: n, reason: collision with root package name */
    public int f405154n;

    /* renamed from: o, reason: collision with root package name */
    public String f405155o;

    /* renamed from: p, reason: collision with root package name */
    public int f405156p;

    /* renamed from: q, reason: collision with root package name */
    public String f405157q;

    /* renamed from: r, reason: collision with root package name */
    public String f405158r;

    /* renamed from: s, reason: collision with root package name */
    public m00 f405159s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mt5)) {
            return false;
        }
        mt5 mt5Var = (mt5) fVar;
        return oy0.f.a(this.f405147d, mt5Var.f405147d) && oy0.f.a(Integer.valueOf(this.f405148e), Integer.valueOf(mt5Var.f405148e)) && oy0.f.a(Integer.valueOf(this.f405149f), Integer.valueOf(mt5Var.f405149f)) && oy0.f.a(this.f405150g, mt5Var.f405150g) && oy0.f.a(this.f405151h, mt5Var.f405151h) && oy0.f.a(Integer.valueOf(this.f405152i), Integer.valueOf(mt5Var.f405152i)) && oy0.f.a(this.f405153m, mt5Var.f405153m) && oy0.f.a(Integer.valueOf(this.f405154n), Integer.valueOf(mt5Var.f405154n)) && oy0.f.a(this.f405155o, mt5Var.f405155o) && oy0.f.a(Integer.valueOf(this.f405156p), Integer.valueOf(mt5Var.f405156p)) && oy0.f.a(this.f405157q, mt5Var.f405157q) && oy0.f.a(this.f405158r, mt5Var.f405158r) && oy0.f.a(this.f405159s, mt5Var.f405159s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405147d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f405148e);
            aVar.e(3, this.f405149f);
            String str2 = this.f405150g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f405151h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f405152i);
            sv3 sv3Var = this.f405153m;
            if (sv3Var != null) {
                aVar.i(7, sv3Var.computeSize());
                this.f405153m.writeFields(aVar);
            }
            aVar.e(8, this.f405154n);
            String str4 = this.f405155o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f405156p);
            String str5 = this.f405157q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f405158r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            m00 m00Var = this.f405159s;
            if (m00Var == null) {
                return 0;
            }
            aVar.i(13, m00Var.computeSize());
            this.f405159s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f405147d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f405148e) + gl5.a.e(3, this.f405149f);
            String str8 = this.f405150g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f405151h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            int iE = iJ + gl5.a.e(6, this.f405152i);
            sv3 sv3Var2 = this.f405153m;
            if (sv3Var2 != null) {
                iE += gl5.a.i(7, sv3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f405154n);
            String str10 = this.f405155o;
            if (str10 != null) {
                iE2 += gl5.a.j(9, str10);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f405156p);
            String str11 = this.f405157q;
            if (str11 != null) {
                iE3 += gl5.a.j(11, str11);
            }
            String str12 = this.f405158r;
            if (str12 != null) {
                iE3 += gl5.a.j(12, str12);
            }
            m00 m00Var2 = this.f405159s;
            return m00Var2 != null ? iE3 + gl5.a.i(13, m00Var2.computeSize()) : iE3;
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
        mt5 mt5Var = (mt5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mt5Var.f405147d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mt5Var.f405148e = aVar3.g(iIntValue);
                return 0;
            case 3:
                mt5Var.f405149f = aVar3.g(iIntValue);
                return 0;
            case 4:
                mt5Var.f405150g = aVar3.k(iIntValue);
                return 0;
            case 5:
                mt5Var.f405151h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mt5Var.f405152i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr != null && bArr.length > 0) {
                        sv3Var3.parseFrom(bArr);
                    }
                    mt5Var.f405153m = sv3Var3;
                }
                return 0;
            case 8:
                mt5Var.f405154n = aVar3.g(iIntValue);
                return 0;
            case 9:
                mt5Var.f405155o = aVar3.k(iIntValue);
                return 0;
            case 10:
                mt5Var.f405156p = aVar3.g(iIntValue);
                return 0;
            case 11:
                mt5Var.f405157q = aVar3.k(iIntValue);
                return 0;
            case 12:
                mt5Var.f405158r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    m00 m00Var3 = new m00();
                    if (bArr2 != null && bArr2.length > 0) {
                        m00Var3.parseFrom(bArr2);
                    }
                    mt5Var.f405159s = m00Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f405147d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Md5", str, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f405148e), false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f405149f), false);
            eVar.d(jSONObject, "SearchId", this.f405150g, false);
            eVar.d(jSONObject, "SessionId", this.f405151h, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f405152i), false);
            eVar.d(jSONObject, "Location", this.f405153m, false);
            eVar.d(jSONObject, "Tab", Integer.valueOf(this.f405154n), false);
            eVar.d(jSONObject, "RequestId", this.f405155o, false);
            eVar.d(jSONObject, "RequestType", Integer.valueOf(this.f405156p), false);
            eVar.d(jSONObject, "EmojiUrl", this.f405157q, false);
            eVar.d(jSONObject, "AesKey", this.f405158r, false);
            eVar.d(jSONObject, "ChildMode", this.f405159s, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
