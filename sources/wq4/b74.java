package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b74 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395347d;

    /* renamed from: e */
    public int f395348e;

    /* renamed from: f */
    public sv3 f395349f;

    /* renamed from: g */
    public int f395350g;

    /* renamed from: h */
    public String f395351h;

    /* renamed from: i */
    public long f395352i;

    /* renamed from: m */
    public String f395353m;

    /* renamed from: n */
    public String f395354n;

    /* renamed from: o */
    public m00 f395355o;

    /* renamed from: p */
    public final LinkedList f395356p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b74)) {
            return false;
        }
        b74 b74Var = (b74) fVar;
        return oy0.f.a(Integer.valueOf(this.f395347d), Integer.valueOf(b74Var.f395347d)) && oy0.f.a(Integer.valueOf(this.f395348e), Integer.valueOf(b74Var.f395348e)) && oy0.f.a(this.f395349f, b74Var.f395349f) && oy0.f.a(Integer.valueOf(this.f395350g), Integer.valueOf(b74Var.f395350g)) && oy0.f.a(this.f395351h, b74Var.f395351h) && oy0.f.a(Long.valueOf(this.f395352i), Long.valueOf(b74Var.f395352i)) && oy0.f.a(this.f395353m, b74Var.f395353m) && oy0.f.a(this.f395354n, b74Var.f395354n) && oy0.f.a(this.f395355o, b74Var.f395355o) && oy0.f.a(this.f395356p, b74Var.f395356p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395356p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395347d);
            aVar.e(2, this.f395348e);
            sv3 sv3Var = this.f395349f;
            if (sv3Var != null) {
                aVar.i(3, sv3Var.computeSize());
                this.f395349f.writeFields(aVar);
            }
            aVar.e(4, this.f395350g);
            String str = this.f395351h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.h(6, this.f395352i);
            String str2 = this.f395353m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f395354n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            m00 m00Var = this.f395355o;
            if (m00Var != null) {
                aVar.i(9, m00Var.computeSize());
                this.f395355o.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395347d) + 0 + gl5.a.e(2, this.f395348e);
            sv3 sv3Var2 = this.f395349f;
            if (sv3Var2 != null) {
                iE += gl5.a.i(3, sv3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f395350g);
            String str4 = this.f395351h;
            if (str4 != null) {
                iE2 += gl5.a.j(5, str4);
            }
            int iH = iE2 + gl5.a.h(6, this.f395352i);
            String str5 = this.f395353m;
            if (str5 != null) {
                iH += gl5.a.j(7, str5);
            }
            String str6 = this.f395354n;
            if (str6 != null) {
                iH += gl5.a.j(8, str6);
            }
            m00 m00Var2 = this.f395355o;
            if (m00Var2 != null) {
                iH += gl5.a.i(9, m00Var2.computeSize());
            }
            return iH + gl5.a.g(10, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        b74 b74Var = (b74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b74Var.f395347d = aVar3.g(iIntValue);
                return 0;
            case 2:
                b74Var.f395348e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    b74Var.f395349f = sv3Var3;
                }
                return 0;
            case 4:
                b74Var.f395350g = aVar3.g(iIntValue);
                return 0;
            case 5:
                b74Var.f395351h = aVar3.k(iIntValue);
                return 0;
            case 6:
                b74Var.f395352i = aVar3.i(iIntValue);
                return 0;
            case 7:
                b74Var.f395353m = aVar3.k(iIntValue);
                return 0;
            case 8:
                b74Var.f395354n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    m00 m00Var3 = new m00();
                    if (bArr3 != null && bArr3.length > 0) {
                        m00Var3.parseFrom(bArr3);
                    }
                    b74Var.f395355o = m00Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    t20 t20Var = new t20();
                    if (bArr4 != null && bArr4.length > 0) {
                        t20Var.parseFrom(bArr4);
                    }
                    b74Var.f395356p.add(t20Var);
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
            Integer numValueOf = Integer.valueOf(this.f395347d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f395348e), false);
            eVar.d(jSONObject, "Location", this.f395349f, false);
            eVar.d(jSONObject, "BusinessType", Integer.valueOf(this.f395350g), false);
            eVar.d(jSONObject, "Language", this.f395351h, false);
            eVar.d(jSONObject, "ConfigParam", Long.valueOf(this.f395352i), false);
            eVar.d(jSONObject, "SessionId", this.f395353m, false);
            eVar.d(jSONObject, "GuideInfo", this.f395354n, false);
            eVar.d(jSONObject, "ChildMode", this.f395355o, false);
            eVar.d(jSONObject, "ExtReqParams", this.f395356p, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
