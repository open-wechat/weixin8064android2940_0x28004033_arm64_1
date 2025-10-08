package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class u1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219354d;

    /* renamed from: e, reason: collision with root package name */
    public v1 f219355e;

    /* renamed from: f, reason: collision with root package name */
    public s1 f219356f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) fVar;
        return oy0.f.a(Integer.valueOf(this.f219354d), Integer.valueOf(u1Var.f219354d)) && oy0.f.a(this.f219355e, u1Var.f219355e) && oy0.f.a(this.f219356f, u1Var.f219356f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219354d);
            v1 v1Var = this.f219355e;
            if (v1Var != null) {
                aVar.i(2, v1Var.computeSize());
                this.f219355e.writeFields(aVar);
            }
            s1 s1Var = this.f219356f;
            if (s1Var != null) {
                aVar.i(3, s1Var.computeSize());
                this.f219356f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219354d) + 0;
            v1 v1Var2 = this.f219355e;
            if (v1Var2 != null) {
                iE += gl5.a.i(2, v1Var2.computeSize());
            }
            s1 s1Var2 = this.f219356f;
            return s1Var2 != null ? iE + gl5.a.i(3, s1Var2.computeSize()) : iE;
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
        u1 u1Var = (u1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u1Var.f219354d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                v1 v1Var3 = new v1();
                if (bArr != null && bArr.length > 0) {
                    v1Var3.parseFrom(bArr);
                }
                u1Var.f219355e = v1Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            s1 s1Var3 = new s1();
            if (bArr2 != null && bArr2.length > 0) {
                s1Var3.parseFrom(bArr2);
            }
            u1Var.f219356f = s1Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219354d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "type", numValueOf, false);
            eVar.d(jSONObject, "music", this.f219355e, false);
            eVar.d(jSONObject, "finder", this.f219356f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
