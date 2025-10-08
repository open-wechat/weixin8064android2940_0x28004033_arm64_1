package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class kt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public mt4 f403439d;

    /* renamed from: e, reason: collision with root package name */
    public lt4 f403440e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt4)) {
            return false;
        }
        kt4 kt4Var = (kt4) fVar;
        return oy0.f.a(this.f403439d, kt4Var.f403439d) && oy0.f.a(this.f403440e, kt4Var.f403440e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            mt4 mt4Var = this.f403439d;
            if (mt4Var != null) {
                aVar.i(1, mt4Var.computeSize());
                this.f403439d.writeFields(aVar);
            }
            lt4 lt4Var = this.f403440e;
            if (lt4Var != null) {
                aVar.i(2, lt4Var.computeSize());
                this.f403440e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            mt4 mt4Var2 = this.f403439d;
            int i17 = mt4Var2 != null ? 0 + gl5.a.i(1, mt4Var2.computeSize()) : 0;
            lt4 lt4Var2 = this.f403440e;
            return lt4Var2 != null ? i17 + gl5.a.i(2, lt4Var2.computeSize()) : i17;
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
        kt4 kt4Var = (kt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                mt4 mt4Var3 = new mt4();
                if (bArr != null && bArr.length > 0) {
                    mt4Var3.parseFrom(bArr);
                }
                kt4Var.f403439d = mt4Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            lt4 lt4Var3 = new lt4();
            if (bArr2 != null && bArr2.length > 0) {
                lt4Var3.parseFrom(bArr2);
            }
            kt4Var.f403440e = lt4Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            mt4 mt4Var = this.f403439d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ShowInfo", mt4Var, false);
            eVar.d(jSONObject, "ActionInfo", this.f403440e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
