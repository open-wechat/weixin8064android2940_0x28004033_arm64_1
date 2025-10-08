package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public o37 f404636d;

    /* renamed from: e, reason: collision with root package name */
    public n37 f404637e;

    /* renamed from: f, reason: collision with root package name */
    public int f404638f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m37)) {
            return false;
        }
        m37 m37Var = (m37) fVar;
        return oy0.f.a(this.f404636d, m37Var.f404636d) && oy0.f.a(this.f404637e, m37Var.f404637e) && oy0.f.a(Integer.valueOf(this.f404638f), Integer.valueOf(m37Var.f404638f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            o37 o37Var = this.f404636d;
            if (o37Var != null) {
                aVar.i(1, o37Var.computeSize());
                this.f404636d.writeFields(aVar);
            }
            n37 n37Var = this.f404637e;
            if (n37Var != null) {
                aVar.i(2, n37Var.computeSize());
                this.f404637e.writeFields(aVar);
            }
            aVar.e(3, this.f404638f);
            return 0;
        }
        if (i16 == 1) {
            o37 o37Var2 = this.f404636d;
            int i17 = o37Var2 != null ? 0 + gl5.a.i(1, o37Var2.computeSize()) : 0;
            n37 n37Var2 = this.f404637e;
            if (n37Var2 != null) {
                i17 += gl5.a.i(2, n37Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f404638f);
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
        m37 m37Var = (m37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                o37 o37Var3 = new o37();
                if (bArr != null && bArr.length > 0) {
                    o37Var3.parseFrom(bArr);
                }
                m37Var.f404636d = o37Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            m37Var.f404638f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n37 n37Var3 = new n37();
            if (bArr2 != null && bArr2.length > 0) {
                n37Var3.parseFrom(bArr2);
            }
            m37Var.f404637e = n37Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            o37 o37Var = this.f404636d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "plugin_info", o37Var, false);
            eVar.d(jSONObject, "scope_item", this.f404637e, false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f404638f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
