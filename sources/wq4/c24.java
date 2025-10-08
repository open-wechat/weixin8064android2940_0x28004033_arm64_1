package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c24 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public a24 f396097d;

    /* renamed from: e, reason: collision with root package name */
    public hi4 f396098e;

    /* renamed from: f, reason: collision with root package name */
    public int f396099f;

    /* renamed from: g, reason: collision with root package name */
    public int f396100g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c24)) {
            return false;
        }
        c24 c24Var = (c24) fVar;
        return oy0.f.a(this.BaseResponse, c24Var.BaseResponse) && oy0.f.a(this.f396097d, c24Var.f396097d) && oy0.f.a(this.f396098e, c24Var.f396098e) && oy0.f.a(Integer.valueOf(this.f396099f), Integer.valueOf(c24Var.f396099f)) && oy0.f.a(Integer.valueOf(this.f396100g), Integer.valueOf(c24Var.f396100g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            a24 a24Var = this.f396097d;
            if (a24Var != null) {
                aVar.i(2, a24Var.computeSize());
                this.f396097d.writeFields(aVar);
            }
            hi4 hi4Var = this.f396098e;
            if (hi4Var != null) {
                aVar.i(3, hi4Var.computeSize());
                this.f396098e.writeFields(aVar);
            }
            aVar.e(4, this.f396099f);
            aVar.e(5, this.f396100g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            a24 a24Var2 = this.f396097d;
            if (a24Var2 != null) {
                i17 += gl5.a.i(2, a24Var2.computeSize());
            }
            hi4 hi4Var2 = this.f396098e;
            if (hi4Var2 != null) {
                i17 += gl5.a.i(3, hi4Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f396099f) + gl5.a.e(5, this.f396100g);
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
        c24 c24Var = (c24) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                c24Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                a24 a24Var3 = new a24();
                if (bArr2 != null && bArr2.length > 0) {
                    a24Var3.parseFrom(bArr2);
                }
                c24Var.f396097d = a24Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                c24Var.f396099f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            c24Var.f396100g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            hi4 hi4Var3 = new hi4();
            if (bArr3 != null && bArr3.length > 0) {
                hi4Var3.parseFrom(bArr3);
            }
            c24Var.f396098e = hi4Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "dict", this.f396097d, false);
            eVar.d(jSONObject, "network_dict", this.f396098e, false);
            eVar.d(jSONObject, "timeval_sec", Integer.valueOf(this.f396099f), false);
            eVar.d(jSONObject, "second_box_height", Integer.valueOf(this.f396100g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
