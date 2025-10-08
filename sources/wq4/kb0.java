package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403013d;

    /* renamed from: e, reason: collision with root package name */
    public lb0 f403014e;

    /* renamed from: f, reason: collision with root package name */
    public int f403015f;

    /* renamed from: g, reason: collision with root package name */
    public lb0 f403016g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kb0)) {
            return false;
        }
        kb0 kb0Var = (kb0) fVar;
        return oy0.f.a(Integer.valueOf(this.f403013d), Integer.valueOf(kb0Var.f403013d)) && oy0.f.a(this.f403014e, kb0Var.f403014e) && oy0.f.a(Integer.valueOf(this.f403015f), Integer.valueOf(kb0Var.f403015f)) && oy0.f.a(this.f403016g, kb0Var.f403016g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403013d);
            lb0 lb0Var = this.f403014e;
            if (lb0Var != null) {
                aVar.i(2, lb0Var.computeSize());
                this.f403014e.writeFields(aVar);
            }
            aVar.e(3, this.f403015f);
            lb0 lb0Var2 = this.f403016g;
            if (lb0Var2 != null) {
                aVar.i(4, lb0Var2.computeSize());
                this.f403016g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403013d) + 0;
            lb0 lb0Var3 = this.f403014e;
            if (lb0Var3 != null) {
                iE += gl5.a.i(2, lb0Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f403015f);
            lb0 lb0Var4 = this.f403016g;
            return lb0Var4 != null ? iE2 + gl5.a.i(4, lb0Var4.computeSize()) : iE2;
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
        kb0 kb0Var = (kb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kb0Var.f403013d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                lb0 lb0Var5 = new lb0();
                if (bArr != null && bArr.length > 0) {
                    lb0Var5.parseFrom(bArr);
                }
                kb0Var.f403014e = lb0Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            kb0Var.f403015f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            lb0 lb0Var6 = new lb0();
            if (bArr2 != null && bArr2.length > 0) {
                lb0Var6.parseFrom(bArr2);
            }
            kb0Var.f403016g = lb0Var6;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f403013d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "NightSetting", numValueOf, false);
            eVar.d(jSONObject, "NightTime", this.f403014e, false);
            eVar.d(jSONObject, "AllDaySetting", Integer.valueOf(this.f403015f), false);
            eVar.d(jSONObject, "AllDayTime", this.f403016g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
