package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class vj5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f412576d;

    /* renamed from: e, reason: collision with root package name */
    public String f412577e;

    /* renamed from: f, reason: collision with root package name */
    public int f412578f;

    /* renamed from: g, reason: collision with root package name */
    public sv3 f412579g;

    /* renamed from: h, reason: collision with root package name */
    public int f412580h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f412581i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f412582m;

    /* renamed from: n, reason: collision with root package name */
    public String f412583n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vj5)) {
            return false;
        }
        vj5 vj5Var = (vj5) fVar;
        return oy0.f.a(Long.valueOf(this.f412576d), Long.valueOf(vj5Var.f412576d)) && oy0.f.a(this.f412577e, vj5Var.f412577e) && oy0.f.a(Integer.valueOf(this.f412578f), Integer.valueOf(vj5Var.f412578f)) && oy0.f.a(this.f412579g, vj5Var.f412579g) && oy0.f.a(Integer.valueOf(this.f412580h), Integer.valueOf(vj5Var.f412580h)) && oy0.f.a(this.f412581i, vj5Var.f412581i) && oy0.f.a(Integer.valueOf(this.f412582m), Integer.valueOf(vj5Var.f412582m)) && oy0.f.a(this.f412583n, vj5Var.f412583n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412581i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f412576d);
            String str = this.f412577e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412578f);
            sv3 sv3Var = this.f412579g;
            if (sv3Var != null) {
                aVar.i(4, sv3Var.computeSize());
                this.f412579g.writeFields(aVar);
            }
            aVar.e(5, this.f412580h);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f412582m);
            String str2 = this.f412583n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f412576d) + 0;
            String str3 = this.f412577e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            int iE = iH + gl5.a.e(3, this.f412578f);
            sv3 sv3Var2 = this.f412579g;
            if (sv3Var2 != null) {
                iE += gl5.a.i(4, sv3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f412580h) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f412582m);
            String str4 = this.f412583n;
            return str4 != null ? iE2 + gl5.a.j(8, str4) : iE2;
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
        vj5 vj5Var = (vj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vj5Var.f412576d = aVar3.i(iIntValue);
                return 0;
            case 2:
                vj5Var.f412577e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vj5Var.f412578f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    vj5Var.f412579g = sv3Var3;
                }
                return 0;
            case 5:
                vj5Var.f412580h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ej6 ej6Var = new ej6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ej6Var.parseFrom(bArr3);
                    }
                    vj5Var.f412581i.add(ej6Var);
                }
                return 0;
            case 7:
                vj5Var.f412582m = aVar3.g(iIntValue);
                return 0;
            case 8:
                vj5Var.f412583n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f412576d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BusinessType", lValueOf, false);
            eVar.d(jSONObject, "KeyWord", this.f412577e, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f412578f), false);
            eVar.d(jSONObject, "Location", this.f412579g, false);
            eVar.d(jSONObject, "RequestSrc", Integer.valueOf(this.f412580h), false);
            eVar.d(jSONObject, "MatchUserList", this.f412581i, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f412582m), false);
            eVar.d(jSONObject, "SearchID", this.f412583n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
