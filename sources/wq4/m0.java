package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404554d;

    /* renamed from: e, reason: collision with root package name */
    public int f404555e;

    /* renamed from: f, reason: collision with root package name */
    public sv3 f404556f;

    /* renamed from: g, reason: collision with root package name */
    public long f404557g;

    /* renamed from: h, reason: collision with root package name */
    public String f404558h;

    /* renamed from: i, reason: collision with root package name */
    public long f404559i;

    /* renamed from: m, reason: collision with root package name */
    public String f404560m;

    /* renamed from: n, reason: collision with root package name */
    public String f404561n;

    /* renamed from: o, reason: collision with root package name */
    public m00 f404562o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f404563p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public String f404564q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) fVar;
        return oy0.f.a(Integer.valueOf(this.f404554d), Integer.valueOf(m0Var.f404554d)) && oy0.f.a(Integer.valueOf(this.f404555e), Integer.valueOf(m0Var.f404555e)) && oy0.f.a(this.f404556f, m0Var.f404556f) && oy0.f.a(Long.valueOf(this.f404557g), Long.valueOf(m0Var.f404557g)) && oy0.f.a(this.f404558h, m0Var.f404558h) && oy0.f.a(Long.valueOf(this.f404559i), Long.valueOf(m0Var.f404559i)) && oy0.f.a(this.f404560m, m0Var.f404560m) && oy0.f.a(this.f404561n, m0Var.f404561n) && oy0.f.a(this.f404562o, m0Var.f404562o) && oy0.f.a(this.f404563p, m0Var.f404563p) && oy0.f.a(this.f404564q, m0Var.f404564q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404563p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404554d);
            aVar.e(2, this.f404555e);
            sv3 sv3Var = this.f404556f;
            if (sv3Var != null) {
                aVar.i(3, sv3Var.computeSize());
                this.f404556f.writeFields(aVar);
            }
            aVar.h(4, this.f404557g);
            String str = this.f404558h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.h(6, this.f404559i);
            String str2 = this.f404560m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f404561n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            m00 m00Var = this.f404562o;
            if (m00Var != null) {
                aVar.i(9, m00Var.computeSize());
                this.f404562o.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList);
            String str4 = this.f404564q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404554d) + 0 + gl5.a.e(2, this.f404555e);
            sv3 sv3Var2 = this.f404556f;
            if (sv3Var2 != null) {
                iE += gl5.a.i(3, sv3Var2.computeSize());
            }
            int iH = iE + gl5.a.h(4, this.f404557g);
            String str5 = this.f404558h;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            int iH2 = iH + gl5.a.h(6, this.f404559i);
            String str6 = this.f404560m;
            if (str6 != null) {
                iH2 += gl5.a.j(7, str6);
            }
            String str7 = this.f404561n;
            if (str7 != null) {
                iH2 += gl5.a.j(8, str7);
            }
            m00 m00Var2 = this.f404562o;
            if (m00Var2 != null) {
                iH2 += gl5.a.i(9, m00Var2.computeSize());
            }
            int iG = iH2 + gl5.a.g(10, 8, linkedList);
            String str8 = this.f404564q;
            return str8 != null ? iG + gl5.a.j(11, str8) : iG;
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
        m0 m0Var = (m0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m0Var.f404554d = aVar3.g(iIntValue);
                return 0;
            case 2:
                m0Var.f404555e = aVar3.g(iIntValue);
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
                    m0Var.f404556f = sv3Var3;
                }
                return 0;
            case 4:
                m0Var.f404557g = aVar3.i(iIntValue);
                return 0;
            case 5:
                m0Var.f404558h = aVar3.k(iIntValue);
                return 0;
            case 6:
                m0Var.f404559i = aVar3.i(iIntValue);
                return 0;
            case 7:
                m0Var.f404560m = aVar3.k(iIntValue);
                return 0;
            case 8:
                m0Var.f404561n = aVar3.k(iIntValue);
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
                    m0Var.f404562o = m00Var3;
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
                    m0Var.f404563p.add(t20Var);
                }
                return 0;
            case 11:
                m0Var.f404564q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f404554d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f404555e), false);
            eVar.d(jSONObject, "Location", this.f404556f, false);
            eVar.d(jSONObject, "BusinessType", Long.valueOf(this.f404557g), false);
            eVar.d(jSONObject, "Language", this.f404558h, false);
            eVar.d(jSONObject, "ConfigParam", Long.valueOf(this.f404559i), false);
            eVar.d(jSONObject, "SessionId", this.f404560m, false);
            eVar.d(jSONObject, "Url", this.f404561n, false);
            eVar.d(jSONObject, "ChildMode", this.f404562o, false);
            eVar.d(jSONObject, "ExtReqParams", this.f404563p, false);
            eVar.d(jSONObject, "RequestId", this.f404564q, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
