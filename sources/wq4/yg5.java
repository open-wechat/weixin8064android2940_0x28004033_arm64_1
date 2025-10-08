package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class yg5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f415170d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f415171e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yg5)) {
            return false;
        }
        yg5 yg5Var = (yg5) fVar;
        return oy0.f.a(this.f415170d, yg5Var.f415170d) && oy0.f.a(this.f415171e, yg5Var.f415171e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f415170d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f415170d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f415171e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f415171e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f415170d;
            int i17 = oh5Var3 != null ? 0 + gl5.a.i(1, oh5Var3.computeSize()) : 0;
            oh5 oh5Var4 = this.f415171e;
            return oh5Var4 != null ? i17 + gl5.a.i(2, oh5Var4.computeSize()) : i17;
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
        yg5 yg5Var = (yg5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                oh5 oh5Var5 = new oh5();
                if (bArr != null && bArr.length > 0) {
                    oh5Var5.b(bArr);
                }
                yg5Var.f415170d = oh5Var5;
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
            oh5 oh5Var6 = new oh5();
            if (bArr2 != null && bArr2.length > 0) {
                oh5Var6.b(bArr2);
            }
            yg5Var.f415171e = oh5Var6;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oh5 oh5Var = this.f415170d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "UserName", oh5Var, false);
            eVar.d(jSONObject, "NickName", this.f415171e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
