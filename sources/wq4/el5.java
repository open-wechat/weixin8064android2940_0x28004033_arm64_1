package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class el5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398267d;

    /* renamed from: e, reason: collision with root package name */
    public String f398268e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f398269f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public sv3 f398270g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof el5)) {
            return false;
        }
        el5 el5Var = (el5) fVar;
        return oy0.f.a(this.f398267d, el5Var.f398267d) && oy0.f.a(this.f398268e, el5Var.f398268e) && oy0.f.a(this.f398269f, el5Var.f398269f) && oy0.f.a(this.f398270g, el5Var.f398270g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398269f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398267d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398268e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            sv3 sv3Var = this.f398270g;
            if (sv3Var != null) {
                aVar.i(4, sv3Var.computeSize());
                this.f398270g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398267d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f398268e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            sv3 sv3Var2 = this.f398270g;
            return sv3Var2 != null ? iG + gl5.a.i(4, sv3Var2.computeSize()) : iG;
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
        el5 el5Var = (el5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            el5Var.f398267d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            el5Var.f398268e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                t20 t20Var = new t20();
                if (bArr2 != null && bArr2.length > 0) {
                    t20Var.parseFrom(bArr2);
                }
                el5Var.f398269f.add(t20Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            sv3 sv3Var3 = new sv3();
            if (bArr3 != null && bArr3.length > 0) {
                sv3Var3.parseFrom(bArr3);
            }
            el5Var.f398270g = sv3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f398267d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "commReq", str, false);
            eVar.d(jSONObject, "requestId", this.f398268e, false);
            eVar.d(jSONObject, "ExtReqParams", this.f398269f, false);
            eVar.d(jSONObject, "Location", this.f398270g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
