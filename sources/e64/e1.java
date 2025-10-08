package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class e1 extends yf5 {

    /* renamed from: d */
    public p1 f219074d;

    /* renamed from: e */
    public x0 f219075e;

    /* renamed from: f */
    public k0 f219076f;

    /* renamed from: g */
    public final LinkedList f219077g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(this.BaseResponse, e1Var.BaseResponse) && oy0.f.a(this.f219074d, e1Var.f219074d) && oy0.f.a(this.f219075e, e1Var.f219075e) && oy0.f.a(this.f219076f, e1Var.f219076f) && oy0.f.a(this.f219077g, e1Var.f219077g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219077g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            p1 p1Var = this.f219074d;
            if (p1Var != null) {
                aVar.i(2, p1Var.computeSize());
                this.f219074d.writeFields(aVar);
            }
            x0 x0Var = this.f219075e;
            if (x0Var != null) {
                aVar.i(3, x0Var.computeSize());
                this.f219075e.writeFields(aVar);
            }
            k0 k0Var = this.f219076f;
            if (k0Var != null) {
                aVar.i(4, k0Var.computeSize());
                this.f219076f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            p1 p1Var2 = this.f219074d;
            if (p1Var2 != null) {
                i17 += gl5.a.i(2, p1Var2.computeSize());
            }
            x0 x0Var2 = this.f219075e;
            if (x0Var2 != null) {
                i17 += gl5.a.i(3, x0Var2.computeSize());
            }
            k0 k0Var2 = this.f219076f;
            if (k0Var2 != null) {
                i17 += gl5.a.i(4, k0Var2.computeSize());
            }
            return i17 + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        e1 e1Var = (e1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                e1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                p1 p1Var3 = new p1();
                if (bArr3 != null && bArr3.length > 0) {
                    p1Var3.parseFrom(bArr3);
                }
                e1Var.f219074d = p1Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                x0 x0Var3 = new x0();
                if (bArr4 != null && bArr4.length > 0) {
                    x0Var3.parseFrom(bArr4);
                }
                e1Var.f219075e = x0Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                k0 k0Var3 = new k0();
                if (bArr5 != null && bArr5.length > 0) {
                    k0Var3.parseFrom(bArr5);
                }
                e1Var.f219076f = k0Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
            p1 p1Var4 = new p1();
            if (bArr6 != null && bArr6.length > 0) {
                p1Var4.parseFrom(bArr6);
            }
            e1Var.f219077g.add(p1Var4);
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
            eVar.d(jSONObject, "icon_config", this.f219074d, false);
            eVar.d(jSONObject, "cover_agenda", this.f219075e, false);
            eVar.d(jSONObject, "key_value_config", this.f219076f, false);
            eVar.d(jSONObject, "icon_configs", this.f219077g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
