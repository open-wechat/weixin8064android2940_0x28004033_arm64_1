package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class qk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408358d;

    /* renamed from: e, reason: collision with root package name */
    public c20 f408359e;

    /* renamed from: f, reason: collision with root package name */
    public int f408360f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f408361g;

    /* renamed from: h, reason: collision with root package name */
    public int f408362h;

    /* renamed from: i, reason: collision with root package name */
    public int f408363i;

    /* renamed from: m, reason: collision with root package name */
    public int f408364m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qk4)) {
            return false;
        }
        qk4 qk4Var = (qk4) fVar;
        return oy0.f.a(Integer.valueOf(this.f408358d), Integer.valueOf(qk4Var.f408358d)) && oy0.f.a(this.f408359e, qk4Var.f408359e) && oy0.f.a(Integer.valueOf(this.f408360f), Integer.valueOf(qk4Var.f408360f)) && oy0.f.a(this.f408361g, qk4Var.f408361g) && oy0.f.a(Integer.valueOf(this.f408362h), Integer.valueOf(qk4Var.f408362h)) && oy0.f.a(Integer.valueOf(this.f408363i), Integer.valueOf(qk4Var.f408363i)) && oy0.f.a(Integer.valueOf(this.f408364m), Integer.valueOf(qk4Var.f408364m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408358d);
            c20 c20Var = this.f408359e;
            if (c20Var != null) {
                aVar.i(2, c20Var.computeSize());
                this.f408359e.writeFields(aVar);
            }
            aVar.e(3, this.f408360f);
            nh5 nh5Var = this.f408361g;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f408361g.writeFields(aVar);
            }
            aVar.e(5, this.f408362h);
            aVar.e(6, this.f408363i);
            aVar.e(7, this.f408364m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408358d) + 0;
            c20 c20Var2 = this.f408359e;
            if (c20Var2 != null) {
                iE += gl5.a.i(2, c20Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f408360f);
            nh5 nh5Var2 = this.f408361g;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(4, nh5Var2.computeSize());
            }
            return iE2 + gl5.a.e(5, this.f408362h) + gl5.a.e(6, this.f408363i) + gl5.a.e(7, this.f408364m);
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
        qk4 qk4Var = (qk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qk4Var.f408358d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c20 c20Var3 = new c20();
                    if (bArr != null && bArr.length > 0) {
                        c20Var3.parseFrom(bArr);
                    }
                    qk4Var.f408359e = c20Var3;
                }
                return 0;
            case 3:
                qk4Var.f408360f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    qk4Var.f408361g = nh5Var3;
                }
                return 0;
            case 5:
                qk4Var.f408362h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qk4Var.f408363i = aVar3.g(iIntValue);
                return 0;
            case 7:
                qk4Var.f408364m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408358d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Ret", numValueOf, false);
            eVar.d(jSONObject, "CmdList", this.f408359e, false);
            eVar.d(jSONObject, "ContinueFlag", Integer.valueOf(this.f408360f), false);
            eVar.d(jSONObject, "KeyBuf", this.f408361g, false);
            eVar.d(jSONObject, "Status", Integer.valueOf(this.f408362h), false);
            eVar.d(jSONObject, "OnlineVersion", Integer.valueOf(this.f408363i), false);
            eVar.d(jSONObject, "SvrTime", Integer.valueOf(this.f408364m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
