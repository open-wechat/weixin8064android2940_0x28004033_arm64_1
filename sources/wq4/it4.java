package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class it4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public sv3 f401863d;

    /* renamed from: e */
    public m00 f401864e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof it4)) {
            return false;
        }
        it4 it4Var = (it4) fVar;
        return oy0.f.a(this.f401863d, it4Var.f401863d) && oy0.f.a(this.f401864e, it4Var.f401864e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sv3 sv3Var = this.f401863d;
            if (sv3Var != null) {
                aVar.i(1, sv3Var.computeSize());
                this.f401863d.writeFields(aVar);
            }
            m00 m00Var = this.f401864e;
            if (m00Var != null) {
                aVar.i(2, m00Var.computeSize());
                this.f401864e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            sv3 sv3Var2 = this.f401863d;
            int i17 = sv3Var2 != null ? 0 + gl5.a.i(1, sv3Var2.computeSize()) : 0;
            m00 m00Var2 = this.f401864e;
            return m00Var2 != null ? i17 + gl5.a.i(2, m00Var2.computeSize()) : i17;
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
        it4 it4Var = (it4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                sv3 sv3Var3 = new sv3();
                if (bArr != null && bArr.length > 0) {
                    sv3Var3.parseFrom(bArr);
                }
                it4Var.f401863d = sv3Var3;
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
            m00 m00Var3 = new m00();
            if (bArr2 != null && bArr2.length > 0) {
                m00Var3.parseFrom(bArr2);
            }
            it4Var.f401864e = m00Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            sv3 sv3Var = this.f401863d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Location", sv3Var, false);
            eVar.d(jSONObject, "ChildMode", this.f401864e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
