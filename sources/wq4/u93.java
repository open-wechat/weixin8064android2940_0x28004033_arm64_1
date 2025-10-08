package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class u93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411424d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f411425e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f411426f;

    /* renamed from: g, reason: collision with root package name */
    public int f411427g;

    /* renamed from: h, reason: collision with root package name */
    public int f411428h;

    /* renamed from: i, reason: collision with root package name */
    public int f411429i;

    /* renamed from: m, reason: collision with root package name */
    public int f411430m;

    /* renamed from: n, reason: collision with root package name */
    public long f411431n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u93)) {
            return false;
        }
        u93 u93Var = (u93) fVar;
        return oy0.f.a(this.BaseRequest, u93Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f411424d), Integer.valueOf(u93Var.f411424d)) && oy0.f.a(this.f411425e, u93Var.f411425e) && oy0.f.a(this.f411426f, u93Var.f411426f) && oy0.f.a(Integer.valueOf(this.f411427g), Integer.valueOf(u93Var.f411427g)) && oy0.f.a(Integer.valueOf(this.f411428h), Integer.valueOf(u93Var.f411428h)) && oy0.f.a(Integer.valueOf(this.f411429i), Integer.valueOf(u93Var.f411429i)) && oy0.f.a(Integer.valueOf(this.f411430m), Integer.valueOf(u93Var.f411430m)) && oy0.f.a(Long.valueOf(this.f411431n), Long.valueOf(u93Var.f411431n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f411424d);
            oh5 oh5Var = this.f411425e;
            if (oh5Var != null) {
                aVar.i(3, oh5Var.computeSize());
                this.f411425e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f411426f;
            if (oh5Var2 != null) {
                aVar.i(4, oh5Var2.computeSize());
                this.f411426f.writeFields(aVar);
            }
            aVar.e(5, this.f411427g);
            aVar.e(6, this.f411428h);
            aVar.e(7, this.f411429i);
            aVar.e(8, this.f411430m);
            aVar.h(9, this.f411431n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411424d);
            oh5 oh5Var3 = this.f411425e;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(3, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f411426f;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(4, oh5Var4.computeSize());
            }
            return i17 + gl5.a.e(5, this.f411427g) + gl5.a.e(6, this.f411428h) + gl5.a.e(7, this.f411429i) + gl5.a.e(8, this.f411430m) + gl5.a.h(9, this.f411431n);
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
        u93 u93Var = (u93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    u93Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                u93Var.f411424d = aVar3.g(iIntValue);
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
                    u93Var.f411425e = oh5Var5;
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
                    u93Var.f411426f = oh5Var6;
                }
                return 0;
            case 5:
                u93Var.f411427g = aVar3.g(iIntValue);
                return 0;
            case 6:
                u93Var.f411428h = aVar3.g(iIntValue);
                return 0;
            case 7:
                u93Var.f411429i = aVar3.g(iIntValue);
                return 0;
            case 8:
                u93Var.f411430m = aVar3.g(iIntValue);
                return 0;
            case 9:
                u93Var.f411431n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "MsgId", Integer.valueOf(this.f411424d), false);
            eVar.d(jSONObject, "FromUserName", this.f411425e, false);
            eVar.d(jSONObject, "ToUserName", this.f411426f, false);
            eVar.d(jSONObject, "TotalLen", Integer.valueOf(this.f411427g), false);
            eVar.d(jSONObject, "StartPos", Integer.valueOf(this.f411428h), false);
            eVar.d(jSONObject, "DataLen", Integer.valueOf(this.f411429i), false);
            eVar.d(jSONObject, "CompressType", Integer.valueOf(this.f411430m), false);
            eVar.d(jSONObject, "NewMsgId", Long.valueOf(this.f411431n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
