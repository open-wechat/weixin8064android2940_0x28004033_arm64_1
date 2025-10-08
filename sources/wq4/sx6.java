package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class sx6 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f410271e;

    /* renamed from: f, reason: collision with root package name */
    public String f410272f;

    /* renamed from: g, reason: collision with root package name */
    public int f410273g;

    /* renamed from: h, reason: collision with root package name */
    public long f410274h;

    /* renamed from: i, reason: collision with root package name */
    public String f410275i;

    /* renamed from: m, reason: collision with root package name */
    public sv3 f410276m;

    /* renamed from: o, reason: collision with root package name */
    public m00 f410278o;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f410270d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f410277n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sx6)) {
            return false;
        }
        sx6 sx6Var = (sx6) fVar;
        return oy0.f.a(this.f410270d, sx6Var.f410270d) && oy0.f.a(Integer.valueOf(this.f410271e), Integer.valueOf(sx6Var.f410271e)) && oy0.f.a(this.f410272f, sx6Var.f410272f) && oy0.f.a(Integer.valueOf(this.f410273g), Integer.valueOf(sx6Var.f410273g)) && oy0.f.a(Long.valueOf(this.f410274h), Long.valueOf(sx6Var.f410274h)) && oy0.f.a(this.f410275i, sx6Var.f410275i) && oy0.f.a(this.f410276m, sx6Var.f410276m) && oy0.f.a(this.f410277n, sx6Var.f410277n) && oy0.f.a(this.f410278o, sx6Var.f410278o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410277n;
        LinkedList linkedList2 = this.f410270d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            aVar.e(2, this.f410271e);
            String str = this.f410272f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410273g);
            aVar.h(5, this.f410274h);
            String str2 = this.f410275i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            sv3 sv3Var = this.f410276m;
            if (sv3Var != null) {
                aVar.i(7, sv3Var.computeSize());
                this.f410276m.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            m00 m00Var = this.f410278o;
            if (m00Var != null) {
                aVar.i(9, m00Var.computeSize());
                this.f410278o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList2) + 0 + gl5.a.e(2, this.f410271e);
            String str3 = this.f410272f;
            if (str3 != null) {
                iG += gl5.a.j(3, str3);
            }
            int iE = iG + gl5.a.e(4, this.f410273g) + gl5.a.h(5, this.f410274h);
            String str4 = this.f410275i;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            sv3 sv3Var2 = this.f410276m;
            if (sv3Var2 != null) {
                iE += gl5.a.i(7, sv3Var2.computeSize());
            }
            int iG2 = iE + gl5.a.g(8, 8, linkedList);
            m00 m00Var2 = this.f410278o;
            return m00Var2 != null ? iG2 + gl5.a.i(9, m00Var2.computeSize()) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        sx6 sx6Var = (sx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sx6Var.f410270d.add(aVar3.k(iIntValue));
                return 0;
            case 2:
                sx6Var.f410271e = aVar3.g(iIntValue);
                return 0;
            case 3:
                sx6Var.f410272f = aVar3.k(iIntValue);
                return 0;
            case 4:
                sx6Var.f410273g = aVar3.g(iIntValue);
                return 0;
            case 5:
                sx6Var.f410274h = aVar3.i(iIntValue);
                return 0;
            case 6:
                sx6Var.f410275i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    sx6Var.f410276m = sv3Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    t20 t20Var = new t20();
                    if (bArr3 != null && bArr3.length > 0) {
                        t20Var.parseFrom(bArr3);
                    }
                    sx6Var.f410277n.add(t20Var);
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    m00 m00Var3 = new m00();
                    if (bArr4 != null && bArr4.length > 0) {
                        m00Var3.parseFrom(bArr4);
                    }
                    sx6Var.f410278o = m00Var3;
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
            LinkedList linkedList = this.f410270d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ConfigKeys", linkedList, false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f410271e), false);
            eVar.d(jSONObject, "Language", this.f410272f, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f410273g), false);
            eVar.d(jSONObject, "BusinessType", Long.valueOf(this.f410274h), false);
            eVar.d(jSONObject, "NetType", this.f410275i, false);
            eVar.d(jSONObject, "Location", this.f410276m, false);
            eVar.d(jSONObject, "ExtParams", this.f410277n, false);
            eVar.d(jSONObject, "ChildMode", this.f410278o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
