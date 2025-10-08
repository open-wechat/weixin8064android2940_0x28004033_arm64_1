package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class tv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411076d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f411077e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f411078f;

    /* renamed from: g, reason: collision with root package name */
    public int f411079g;

    /* renamed from: h, reason: collision with root package name */
    public int f411080h;

    /* renamed from: i, reason: collision with root package name */
    public int f411081i;

    /* renamed from: m, reason: collision with root package name */
    public String f411082m;

    /* renamed from: n, reason: collision with root package name */
    public long f411083n;

    /* renamed from: o, reason: collision with root package name */
    public int f411084o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tv2)) {
            return false;
        }
        tv2 tv2Var = (tv2) fVar;
        return oy0.f.a(Integer.valueOf(this.f411076d), Integer.valueOf(tv2Var.f411076d)) && oy0.f.a(this.f411077e, tv2Var.f411077e) && oy0.f.a(this.f411078f, tv2Var.f411078f) && oy0.f.a(Integer.valueOf(this.f411079g), Integer.valueOf(tv2Var.f411079g)) && oy0.f.a(Integer.valueOf(this.f411080h), Integer.valueOf(tv2Var.f411080h)) && oy0.f.a(Integer.valueOf(this.f411081i), Integer.valueOf(tv2Var.f411081i)) && oy0.f.a(this.f411082m, tv2Var.f411082m) && oy0.f.a(Long.valueOf(this.f411083n), Long.valueOf(tv2Var.f411083n)) && oy0.f.a(Integer.valueOf(this.f411084o), Integer.valueOf(tv2Var.f411084o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411076d);
            oh5 oh5Var = this.f411077e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f411077e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f411078f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f411078f.writeFields(aVar);
            }
            aVar.e(4, this.f411079g);
            aVar.e(5, this.f411080h);
            aVar.e(6, this.f411081i);
            String str = this.f411082m;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.h(8, this.f411083n);
            aVar.e(9, this.f411084o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411076d) + 0;
            oh5 oh5Var3 = this.f411077e;
            if (oh5Var3 != null) {
                iE += gl5.a.i(2, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f411078f;
            if (oh5Var4 != null) {
                iE += gl5.a.i(3, oh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f411079g) + gl5.a.e(5, this.f411080h) + gl5.a.e(6, this.f411081i);
            String str2 = this.f411082m;
            if (str2 != null) {
                iE2 += gl5.a.j(7, str2);
            }
            return iE2 + gl5.a.h(8, this.f411083n) + gl5.a.e(9, this.f411084o);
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
        tv2 tv2Var = (tv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tv2Var.f411076d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var5 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var5.b(bArr);
                    }
                    tv2Var.f411077e = oh5Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var6 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var6.b(bArr2);
                    }
                    tv2Var.f411078f = oh5Var6;
                }
                return 0;
            case 4:
                tv2Var.f411079g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tv2Var.f411080h = aVar3.g(iIntValue);
                return 0;
            case 6:
                tv2Var.f411081i = aVar3.g(iIntValue);
                return 0;
            case 7:
                tv2Var.f411082m = aVar3.k(iIntValue);
                return 0;
            case 8:
                tv2Var.f411083n = aVar3.i(iIntValue);
                return 0;
            case 9:
                tv2Var.f411084o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f411076d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "MsgId", numValueOf, false);
            eVar.d(jSONObject, "FromUserName", this.f411077e, false);
            eVar.d(jSONObject, "ToUserName", this.f411078f, false);
            eVar.d(jSONObject, "MsgType", Integer.valueOf(this.f411079g), false);
            eVar.d(jSONObject, "AppMsgInnerType", Integer.valueOf(this.f411080h), false);
            eVar.d(jSONObject, "CreateTime", Integer.valueOf(this.f411081i), false);
            eVar.d(jSONObject, "MsgSource", this.f411082m, false);
            eVar.d(jSONObject, "NewMsgId", Long.valueOf(this.f411083n), false);
            eVar.d(jSONObject, "MsgSeq", Integer.valueOf(this.f411084o), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
