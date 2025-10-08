package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class yk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415299d;

    /* renamed from: e, reason: collision with root package name */
    public String f415300e;

    /* renamed from: f, reason: collision with root package name */
    public mu3 f415301f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yk5)) {
            return false;
        }
        yk5 yk5Var = (yk5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415299d), Integer.valueOf(yk5Var.f415299d)) && oy0.f.a(this.f415300e, yk5Var.f415300e) && oy0.f.a(this.f415301f, yk5Var.f415301f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415299d);
            String str = this.f415300e;
            if (str != null) {
                aVar.j(2, str);
            }
            mu3 mu3Var = this.f415301f;
            if (mu3Var != null) {
                aVar.i(4, mu3Var.computeSize());
                this.f415301f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415299d) + 0;
            String str2 = this.f415300e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            mu3 mu3Var2 = this.f415301f;
            return mu3Var2 != null ? iE + gl5.a.i(4, mu3Var2.computeSize()) : iE;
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
        yk5 yk5Var = (yk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yk5Var.f415299d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yk5Var.f415300e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            mu3 mu3Var3 = new mu3();
            if (bArr != null && bArr.length > 0) {
                mu3Var3.parseFrom(bArr);
            }
            yk5Var.f415301f = mu3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415299d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "Query", this.f415300e, false);
            eVar.d(jSONObject, "kv_list", this.f415301f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
