package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class nk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405716d;

    /* renamed from: e, reason: collision with root package name */
    public int f405717e;

    /* renamed from: f, reason: collision with root package name */
    public int f405718f;

    /* renamed from: g, reason: collision with root package name */
    public ph4 f405719g;

    /* renamed from: h, reason: collision with root package name */
    public hl2 f405720h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nk4)) {
            return false;
        }
        nk4 nk4Var = (nk4) fVar;
        return oy0.f.a(Integer.valueOf(this.f405716d), Integer.valueOf(nk4Var.f405716d)) && oy0.f.a(Integer.valueOf(this.f405717e), Integer.valueOf(nk4Var.f405717e)) && oy0.f.a(Integer.valueOf(this.f405718f), Integer.valueOf(nk4Var.f405718f)) && oy0.f.a(this.f405719g, nk4Var.f405719g) && oy0.f.a(this.f405720h, nk4Var.f405720h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405716d);
            aVar.e(2, this.f405717e);
            aVar.e(3, this.f405718f);
            ph4 ph4Var = this.f405719g;
            if (ph4Var != null) {
                aVar.i(4, ph4Var.computeSize());
                this.f405719g.writeFields(aVar);
            }
            hl2 hl2Var = this.f405720h;
            if (hl2Var != null) {
                aVar.i(5, hl2Var.computeSize());
                this.f405720h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405716d) + 0 + gl5.a.e(2, this.f405717e) + gl5.a.e(3, this.f405718f);
            ph4 ph4Var2 = this.f405719g;
            if (ph4Var2 != null) {
                iE += gl5.a.i(4, ph4Var2.computeSize());
            }
            hl2 hl2Var2 = this.f405720h;
            return hl2Var2 != null ? iE + gl5.a.i(5, hl2Var2.computeSize()) : iE;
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
        nk4 nk4Var = (nk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nk4Var.f405716d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nk4Var.f405717e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nk4Var.f405718f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ph4 ph4Var3 = new ph4();
                if (bArr != null && bArr.length > 0) {
                    ph4Var3.parseFrom(bArr);
                }
                nk4Var.f405719g = ph4Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            hl2 hl2Var3 = new hl2();
            if (bArr2 != null && bArr2.length > 0) {
                hl2Var3.parseFrom(bArr2);
            }
            nk4Var.f405720h = hl2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f405716d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Type", numValueOf, false);
            eVar.d(jSONObject, "StartTime", Integer.valueOf(this.f405717e), false);
            eVar.d(jSONObject, "EndTime", Integer.valueOf(this.f405718f), false);
            eVar.d(jSONObject, "Music", this.f405719g, false);
            eVar.d(jSONObject, "Finder", this.f405720h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
