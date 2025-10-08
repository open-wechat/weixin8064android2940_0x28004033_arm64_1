package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412350d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f412351e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f412352f;

    /* renamed from: g, reason: collision with root package name */
    public int f412353g;

    /* renamed from: h, reason: collision with root package name */
    public int f412354h;

    /* renamed from: i, reason: collision with root package name */
    public int f412355i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f412356m;

    /* renamed from: n, reason: collision with root package name */
    public long f412357n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v93)) {
            return false;
        }
        v93 v93Var = (v93) fVar;
        return oy0.f.a(this.BaseResponse, v93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412350d), Integer.valueOf(v93Var.f412350d)) && oy0.f.a(this.f412351e, v93Var.f412351e) && oy0.f.a(this.f412352f, v93Var.f412352f) && oy0.f.a(Integer.valueOf(this.f412353g), Integer.valueOf(v93Var.f412353g)) && oy0.f.a(Integer.valueOf(this.f412354h), Integer.valueOf(v93Var.f412354h)) && oy0.f.a(Integer.valueOf(this.f412355i), Integer.valueOf(v93Var.f412355i)) && oy0.f.a(this.f412356m, v93Var.f412356m) && oy0.f.a(Long.valueOf(this.f412357n), Long.valueOf(v93Var.f412357n));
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
            aVar.e(2, this.f412350d);
            oh5 oh5Var = this.f412351e;
            if (oh5Var != null) {
                aVar.i(3, oh5Var.computeSize());
                this.f412351e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f412352f;
            if (oh5Var2 != null) {
                aVar.i(4, oh5Var2.computeSize());
                this.f412352f.writeFields(aVar);
            }
            aVar.e(5, this.f412353g);
            aVar.e(6, this.f412354h);
            aVar.e(7, this.f412355i);
            nh5 nh5Var = this.f412356m;
            if (nh5Var != null) {
                aVar.i(8, nh5Var.computeSize());
                this.f412356m.writeFields(aVar);
            }
            aVar.h(9, this.f412357n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412350d);
            oh5 oh5Var3 = this.f412351e;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(3, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f412352f;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(4, oh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f412353g) + gl5.a.e(6, this.f412354h) + gl5.a.e(7, this.f412355i);
            nh5 nh5Var2 = this.f412356m;
            if (nh5Var2 != null) {
                iE += gl5.a.i(8, nh5Var2.computeSize());
            }
            return iE + gl5.a.h(9, this.f412357n);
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
        v93 v93Var = (v93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    v93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                v93Var.f412350d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var5 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var5.b(bArr2);
                    }
                    v93Var.f412351e = oh5Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var6 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var6.b(bArr3);
                    }
                    v93Var.f412352f = oh5Var6;
                }
                return 0;
            case 5:
                v93Var.f412353g = aVar3.g(iIntValue);
                return 0;
            case 6:
                v93Var.f412354h = aVar3.g(iIntValue);
                return 0;
            case 7:
                v93Var.f412355i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    v93Var.f412356m = nh5Var3;
                }
                return 0;
            case 9:
                v93Var.f412357n = aVar3.i(iIntValue);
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
            eVar.d(jSONObject, "MsgId", Integer.valueOf(this.f412350d), false);
            eVar.d(jSONObject, "FromUserName", this.f412351e, false);
            eVar.d(jSONObject, "ToUserName", this.f412352f, false);
            eVar.d(jSONObject, "TotalLen", Integer.valueOf(this.f412353g), false);
            eVar.d(jSONObject, "StartPos", Integer.valueOf(this.f412354h), false);
            eVar.d(jSONObject, "DataLen", Integer.valueOf(this.f412355i), false);
            eVar.d(jSONObject, "Data", this.f412356m, false);
            eVar.d(jSONObject, "NewMsgId", Long.valueOf(this.f412357n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
