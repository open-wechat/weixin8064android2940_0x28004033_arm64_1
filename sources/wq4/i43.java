package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i43 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f401318d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f401319e;

    /* renamed from: f, reason: collision with root package name */
    public int f401320f;

    /* renamed from: g, reason: collision with root package name */
    public int f401321g;

    /* renamed from: h, reason: collision with root package name */
    public long f401322h;

    /* renamed from: i, reason: collision with root package name */
    public int f401323i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i43)) {
            return false;
        }
        i43 i43Var = (i43) fVar;
        return oy0.f.a(this.BaseResponse, i43Var.BaseResponse) && oy0.f.a(this.f401318d, i43Var.f401318d) && oy0.f.a(Integer.valueOf(this.f401319e), Integer.valueOf(i43Var.f401319e)) && oy0.f.a(Integer.valueOf(this.f401320f), Integer.valueOf(i43Var.f401320f)) && oy0.f.a(Integer.valueOf(this.f401321g), Integer.valueOf(i43Var.f401321g)) && oy0.f.a(Long.valueOf(this.f401322h), Long.valueOf(i43Var.f401322h)) && oy0.f.a(Integer.valueOf(this.f401323i), Integer.valueOf(i43Var.f401323i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401318d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f401319e);
            aVar.e(4, this.f401320f);
            aVar.e(5, this.f401321g);
            aVar.h(6, this.f401322h);
            aVar.e(7, this.f401323i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f401319e) + gl5.a.e(4, this.f401320f) + gl5.a.e(5, this.f401321g) + gl5.a.h(6, this.f401322h) + gl5.a.e(7, this.f401323i);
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
        i43 i43Var = (i43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    i43Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    pl plVar = new pl();
                    if (bArr3 != null && bArr3.length > 0) {
                        plVar.parseFrom(bArr3);
                    }
                    i43Var.f401318d.add(plVar);
                }
                return 0;
            case 3:
                i43Var.f401319e = aVar3.g(iIntValue);
                return 0;
            case 4:
                i43Var.f401320f = aVar3.g(iIntValue);
                return 0;
            case 5:
                i43Var.f401321g = aVar3.g(iIntValue);
                return 0;
            case 6:
                i43Var.f401322h = aVar3.i(iIntValue);
                return 0;
            case 7:
                i43Var.f401323i = aVar3.g(iIntValue);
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
            eVar.d(jSONObject, "Items", this.f401318d, false);
            eVar.d(jSONObject, "ContinueFlag", Integer.valueOf(this.f401319e), false);
            eVar.d(jSONObject, "Total", Integer.valueOf(this.f401320f), false);
            eVar.d(jSONObject, "UpdateFlag", Integer.valueOf(this.f401321g), false);
            eVar.d(jSONObject, "Version", Long.valueOf(this.f401322h), false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f401323i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
