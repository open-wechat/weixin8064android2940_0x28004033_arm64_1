package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c11 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396066d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396067e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f396068f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f396069g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f396070h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c11)) {
            return false;
        }
        c11 c11Var = (c11) fVar;
        return oy0.f.a(this.BaseResponse, c11Var.BaseResponse) && oy0.f.a(this.f396066d, c11Var.f396066d) && oy0.f.a(this.f396067e, c11Var.f396067e) && oy0.f.a(Integer.valueOf(this.f396068f), Integer.valueOf(c11Var.f396068f)) && oy0.f.a(Boolean.valueOf(this.f396069g), Boolean.valueOf(c11Var.f396069g)) && oy0.f.a(Boolean.valueOf(this.f396070h), Boolean.valueOf(c11Var.f396070h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396067e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f396066d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f396068f);
            aVar.a(5, this.f396069g);
            aVar.a(6, this.f396070h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f396066d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f396068f) + gl5.a.a(5, this.f396069g) + gl5.a.a(6, this.f396070h);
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
        c11 c11Var = (c11) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    c11Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                c11Var.f396066d = aVar3.d(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    xa1 xa1Var = new xa1();
                    if (bArr3 != null && bArr3.length > 0) {
                        xa1Var.parseFrom(bArr3);
                    }
                    c11Var.f396067e.add(xa1Var);
                }
                return 0;
            case 4:
                c11Var.f396068f = aVar3.g(iIntValue);
                return 0;
            case 5:
                c11Var.f396069g = aVar3.c(iIntValue);
                return 0;
            case 6:
                c11Var.f396070h = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "last_buffer", this.f396066d, false);
            eVar.d(jSONObject, "app_msg_list", this.f396067e, false);
            eVar.d(jSONObject, "next_interval_ms", Integer.valueOf(this.f396068f), false);
            eVar.d(jSONObject, "has_new_msg", Boolean.valueOf(this.f396069g), false);
            eVar.d(jSONObject, "need_clear_msg", Boolean.valueOf(this.f396070h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
