package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class z46 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f415736d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415737e;

    /* renamed from: f, reason: collision with root package name */
    public String f415738f;

    /* renamed from: g, reason: collision with root package name */
    public h10 f415739g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z46)) {
            return false;
        }
        z46 z46Var = (z46) fVar;
        return oy0.f.a(this.f415736d, z46Var.f415736d) && oy0.f.a(this.f415737e, z46Var.f415737e) && oy0.f.a(this.f415738f, z46Var.f415738f) && oy0.f.a(this.f415739g, z46Var.f415739g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f415736d);
            com.tencent.mm.protobuf.g gVar = this.f415737e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f415738f;
            if (str != null) {
                aVar.j(3, str);
            }
            h10 h10Var = this.f415739g;
            if (h10Var != null) {
                aVar.i(4, h10Var.computeSize());
                this.f415739g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f415736d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f415737e;
            if (gVar2 != null) {
                iG += gl5.a.b(2, gVar2);
            }
            String str2 = this.f415738f;
            if (str2 != null) {
                iG += gl5.a.j(3, str2);
            }
            h10 h10Var2 = this.f415739g;
            return h10Var2 != null ? iG + gl5.a.i(4, h10Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415736d.clear();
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
        z46 z46Var = (z46) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                x46 x46Var = new x46();
                if (bArr2 != null && bArr2.length > 0) {
                    x46Var.parseFrom(bArr2);
                }
                z46Var.f415736d.add(x46Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            z46Var.f415737e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            z46Var.f415738f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            h10 h10Var3 = new h10();
            if (bArr3 != null && bArr3.length > 0) {
                h10Var3.parseFrom(bArr3);
            }
            z46Var.f415739g = h10Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedList linkedList = this.f415736d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Items", linkedList, false);
            eVar.d(jSONObject, "DebugInfo", this.f415737e, false);
            eVar.d(jSONObject, "ExtInfo", this.f415738f, false);
            eVar.d(jSONObject, "ClientCtrlInfo", this.f415739g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
