package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ul6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f411752d;

    /* renamed from: e */
    public os f411753e;

    /* renamed from: f */
    public os f411754f;

    /* renamed from: g */
    public int f411755g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ul6)) {
            return false;
        }
        ul6 ul6Var = (ul6) fVar;
        return oy0.f.a(Integer.valueOf(this.f411752d), Integer.valueOf(ul6Var.f411752d)) && oy0.f.a(this.f411753e, ul6Var.f411753e) && oy0.f.a(this.f411754f, ul6Var.f411754f) && oy0.f.a(Integer.valueOf(this.f411755g), Integer.valueOf(ul6Var.f411755g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411752d);
            os osVar = this.f411753e;
            if (osVar != null) {
                aVar.i(4, osVar.computeSize());
                this.f411753e.writeFields(aVar);
            }
            os osVar2 = this.f411754f;
            if (osVar2 != null) {
                aVar.i(5, osVar2.computeSize());
                this.f411754f.writeFields(aVar);
            }
            aVar.e(6, this.f411755g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411752d) + 0;
            os osVar3 = this.f411753e;
            if (osVar3 != null) {
                iE += gl5.a.i(4, osVar3.computeSize());
            }
            os osVar4 = this.f411754f;
            if (osVar4 != null) {
                iE += gl5.a.i(5, osVar4.computeSize());
            }
            return iE + gl5.a.e(6, this.f411755g);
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
        ul6 ul6Var = (ul6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ul6Var.f411752d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                os osVar5 = new os();
                if (bArr != null && bArr.length > 0) {
                    osVar5.parseFrom(bArr);
                }
                ul6Var.f411753e = osVar5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 6) {
                return -1;
            }
            ul6Var.f411755g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            os osVar6 = new os();
            if (bArr2 != null && bArr2.length > 0) {
                osVar6.parseFrom(bArr2);
            }
            ul6Var.f411754f = osVar6;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f411752d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "CdnScene", numValueOf, false);
            eVar.d(jSONObject, "CtnInfo", this.f411753e, false);
            eVar.d(jSONObject, "MpInfo", this.f411754f, false);
            eVar.d(jSONObject, "CdnSourceType", Integer.valueOf(this.f411755g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
