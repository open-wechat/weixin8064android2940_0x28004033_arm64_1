package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class tn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410879d;

    /* renamed from: e, reason: collision with root package name */
    public vn f410880e;

    /* renamed from: f, reason: collision with root package name */
    public sk5 f410881f;

    /* renamed from: g, reason: collision with root package name */
    public co f410882g;

    /* renamed from: h, reason: collision with root package name */
    public String f410883h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tn)) {
            return false;
        }
        tn tnVar = (tn) fVar;
        return oy0.f.a(this.f410879d, tnVar.f410879d) && oy0.f.a(this.f410880e, tnVar.f410880e) && oy0.f.a(this.f410881f, tnVar.f410881f) && oy0.f.a(this.f410882g, tnVar.f410882g) && oy0.f.a(this.f410883h, tnVar.f410883h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410879d;
            if (str != null) {
                aVar.j(1, str);
            }
            vn vnVar = this.f410880e;
            if (vnVar != null) {
                aVar.i(2, vnVar.computeSize());
                this.f410880e.writeFields(aVar);
            }
            sk5 sk5Var = this.f410881f;
            if (sk5Var != null) {
                aVar.i(3, sk5Var.computeSize());
                this.f410881f.writeFields(aVar);
            }
            co coVar = this.f410882g;
            if (coVar != null) {
                aVar.i(4, coVar.computeSize());
                this.f410882g.writeFields(aVar);
            }
            String str2 = this.f410883h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410879d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            vn vnVar2 = this.f410880e;
            if (vnVar2 != null) {
                iJ += gl5.a.i(2, vnVar2.computeSize());
            }
            sk5 sk5Var2 = this.f410881f;
            if (sk5Var2 != null) {
                iJ += gl5.a.i(3, sk5Var2.computeSize());
            }
            co coVar2 = this.f410882g;
            if (coVar2 != null) {
                iJ += gl5.a.i(4, coVar2.computeSize());
            }
            String str4 = this.f410883h;
            return str4 != null ? iJ + gl5.a.j(5, str4) : iJ;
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
        tn tnVar = (tn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tnVar.f410879d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                vn vnVar3 = new vn();
                if (bArr != null && bArr.length > 0) {
                    vnVar3.parseFrom(bArr);
                }
                tnVar.f410880e = vnVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                sk5 sk5Var3 = new sk5();
                if (bArr2 != null && bArr2.length > 0) {
                    sk5Var3.parseFrom(bArr2);
                }
                tnVar.f410881f = sk5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            tnVar.f410883h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            co coVar3 = new co();
            if (bArr3 != null && bArr3.length > 0) {
                coVar3.parseFrom(bArr3);
            }
            tnVar.f410882g = coVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f410879d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "NickName", str, false);
            eVar.d(jSONObject, "DetailInfo", this.f410880e, false);
            eVar.d(jSONObject, "ContactItem", this.f410881f, false);
            eVar.d(jSONObject, "ServiceInfo", this.f410882g, false);
            eVar.d(jSONObject, "JumpUrl", this.f410883h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
