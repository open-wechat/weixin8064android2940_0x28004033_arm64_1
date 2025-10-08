package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class uc1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f411478d;

    /* renamed from: e, reason: collision with root package name */
    public kg1 f411479e;

    /* renamed from: f, reason: collision with root package name */
    public int f411480f;

    /* renamed from: g, reason: collision with root package name */
    public int f411481g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f411482h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f411483i;

    /* renamed from: m, reason: collision with root package name */
    public String f411484m;

    /* renamed from: n, reason: collision with root package name */
    public int f411485n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uc1)) {
            return false;
        }
        uc1 uc1Var = (uc1) fVar;
        return oy0.f.a(Long.valueOf(this.f411478d), Long.valueOf(uc1Var.f411478d)) && oy0.f.a(this.f411479e, uc1Var.f411479e) && oy0.f.a(Integer.valueOf(this.f411480f), Integer.valueOf(uc1Var.f411480f)) && oy0.f.a(Integer.valueOf(this.f411481g), Integer.valueOf(uc1Var.f411481g)) && oy0.f.a(Boolean.valueOf(this.f411482h), Boolean.valueOf(uc1Var.f411482h)) && oy0.f.a(Boolean.valueOf(this.f411483i), Boolean.valueOf(uc1Var.f411483i)) && oy0.f.a(this.f411484m, uc1Var.f411484m) && oy0.f.a(Integer.valueOf(this.f411485n), Integer.valueOf(uc1Var.f411485n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f411478d);
            kg1 kg1Var = this.f411479e;
            if (kg1Var != null) {
                aVar.i(2, kg1Var.computeSize());
                this.f411479e.writeFields(aVar);
            }
            aVar.e(3, this.f411480f);
            aVar.e(4, this.f411481g);
            aVar.a(5, this.f411482h);
            aVar.a(6, this.f411483i);
            String str = this.f411484m;
            if (str != null) {
                aVar.j(10, str);
            }
            aVar.e(11, this.f411485n);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f411478d) + 0;
            kg1 kg1Var2 = this.f411479e;
            if (kg1Var2 != null) {
                iH += gl5.a.i(2, kg1Var2.computeSize());
            }
            int iE = iH + gl5.a.e(3, this.f411480f) + gl5.a.e(4, this.f411481g) + gl5.a.a(5, this.f411482h) + gl5.a.a(6, this.f411483i);
            String str2 = this.f411484m;
            if (str2 != null) {
                iE += gl5.a.j(10, str2);
            }
            return iE + gl5.a.e(11, this.f411485n);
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
        uc1 uc1Var = (uc1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 10) {
            uc1Var.f411484m = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 11) {
            uc1Var.f411485n = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                uc1Var.f411478d = aVar3.i(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kg1 kg1Var3 = new kg1();
                    if (bArr != null && bArr.length > 0) {
                        kg1Var3.parseFrom(bArr);
                    }
                    uc1Var.f411479e = kg1Var3;
                }
                return 0;
            case 3:
                uc1Var.f411480f = aVar3.g(iIntValue);
                return 0;
            case 4:
                uc1Var.f411481g = aVar3.g(iIntValue);
                return 0;
            case 5:
                uc1Var.f411482h = aVar3.c(iIntValue);
                return 0;
            case 6:
                uc1Var.f411483i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f411478d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "msg_seq", lValueOf, false);
            eVar.d(jSONObject, "box_id", this.f411479e, false);
            eVar.d(jSONObject, "op_type", Integer.valueOf(this.f411480f), false);
            eVar.d(jSONObject, "total_like_num", Integer.valueOf(this.f411481g), false);
            eVar.d(jSONObject, "is_show_like_num", Boolean.valueOf(this.f411482h), false);
            eVar.d(jSONObject, "is_self_like", Boolean.valueOf(this.f411483i), false);
            eVar.d(jSONObject, "local_cli_msg_id", this.f411484m, false);
            eVar.d(jSONObject, "original_comment_msg_type", Integer.valueOf(this.f411485n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
