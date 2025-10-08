package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class gv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ag5 f400332d;

    /* renamed from: e, reason: collision with root package name */
    public String f400333e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gv6)) {
            return false;
        }
        gv6 gv6Var = (gv6) fVar;
        return oy0.f.a(this.f400332d, gv6Var.f400332d) && oy0.f.a(this.f400333e, gv6Var.f400333e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ag5 ag5Var = this.f400332d;
            if (ag5Var != null) {
                aVar.i(1, ag5Var.computeSize());
                this.f400332d.writeFields(aVar);
            }
            String str = this.f400333e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ag5 ag5Var2 = this.f400332d;
            int i17 = ag5Var2 != null ? 0 + gl5.a.i(1, ag5Var2.computeSize()) : 0;
            String str2 = this.f400333e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        gv6 gv6Var = (gv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            gv6Var.f400333e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            ag5 ag5Var3 = new ag5();
            if (bArr != null && bArr.length > 0) {
                ag5Var3.parseFrom(bArr);
            }
            gv6Var.f400332d = ag5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            ag5 ag5Var = this.f400332d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "CommContent", ag5Var, false);
            eVar.d(jSONObject, "UserName", this.f400333e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
