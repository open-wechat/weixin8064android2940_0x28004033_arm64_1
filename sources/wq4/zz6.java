package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zz6 extends yf5 {

    /* renamed from: d */
    public ij6 f416530d;

    /* renamed from: e */
    public final LinkedList f416531e = new LinkedList();

    /* renamed from: f */
    public k37 f416532f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zz6)) {
            return false;
        }
        zz6 zz6Var = (zz6) fVar;
        return oy0.f.a(this.BaseResponse, zz6Var.BaseResponse) && oy0.f.a(this.f416530d, zz6Var.f416530d) && oy0.f.a(this.f416531e, zz6Var.f416531e) && oy0.f.a(this.f416532f, zz6Var.f416532f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416531e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ij6 ij6Var = this.f416530d;
            if (ij6Var != null) {
                aVar.i(2, ij6Var.computeSize());
                this.f416530d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            k37 k37Var = this.f416532f;
            if (k37Var != null) {
                aVar.i(4, k37Var.computeSize());
                this.f416532f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ij6 ij6Var2 = this.f416530d;
            if (ij6Var2 != null) {
                i17 += gl5.a.i(2, ij6Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            k37 k37Var2 = this.f416532f;
            return k37Var2 != null ? iG + gl5.a.i(4, k37Var2.computeSize()) : iG;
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
        zz6 zz6Var = (zz6) objArr[1];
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
                zz6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ij6 ij6Var3 = new ij6();
                if (bArr3 != null && bArr3.length > 0) {
                    ij6Var3.parseFrom(bArr3);
                }
                zz6Var.f416530d = ij6Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                ya yaVar = new ya();
                if (bArr4 != null && bArr4.length > 0) {
                    yaVar.parseFrom(bArr4);
                }
                zz6Var.f416531e.add(yaVar);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
            k37 k37Var3 = new k37();
            if (bArr5 != null && bArr5.length > 0) {
                k37Var3.parseFrom(bArr5);
            }
            zz6Var.f416532f = k37Var3;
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
            eVar.d(jSONObject, "userMgrBaseResp", this.f416530d, false);
            eVar.d(jSONObject, "authItem", this.f416531e, false);
            eVar.d(jSONObject, "use_user_info", this.f416532f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
