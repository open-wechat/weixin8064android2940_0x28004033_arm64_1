package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class bo extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395763d;

    /* renamed from: e */
    public tn f395764e;

    /* renamed from: f */
    public sn f395765f;

    /* renamed from: g */
    public long f395766g;

    /* renamed from: h */
    public zn f395767h;

    /* renamed from: i */
    public Cdo f395768i;

    /* renamed from: m */
    public yn f395769m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bo)) {
            return false;
        }
        bo boVar = (bo) fVar;
        return oy0.f.a(Integer.valueOf(this.f395763d), Integer.valueOf(boVar.f395763d)) && oy0.f.a(this.f395764e, boVar.f395764e) && oy0.f.a(this.f395765f, boVar.f395765f) && oy0.f.a(Long.valueOf(this.f395766g), Long.valueOf(boVar.f395766g)) && oy0.f.a(this.f395767h, boVar.f395767h) && oy0.f.a(this.f395768i, boVar.f395768i) && oy0.f.a(this.f395769m, boVar.f395769m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395763d);
            tn tnVar = this.f395764e;
            if (tnVar != null) {
                aVar.i(2, tnVar.computeSize());
                this.f395764e.writeFields(aVar);
            }
            sn snVar = this.f395765f;
            if (snVar != null) {
                aVar.i(3, snVar.computeSize());
                this.f395765f.writeFields(aVar);
            }
            aVar.h(4, this.f395766g);
            zn znVar = this.f395767h;
            if (znVar != null) {
                aVar.i(5, znVar.computeSize());
                this.f395767h.writeFields(aVar);
            }
            Cdo cdo = this.f395768i;
            if (cdo != null) {
                aVar.i(6, cdo.computeSize());
                this.f395768i.writeFields(aVar);
            }
            yn ynVar = this.f395769m;
            if (ynVar != null) {
                aVar.i(7, ynVar.computeSize());
                this.f395769m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395763d) + 0;
            tn tnVar2 = this.f395764e;
            if (tnVar2 != null) {
                iE += gl5.a.i(2, tnVar2.computeSize());
            }
            sn snVar2 = this.f395765f;
            if (snVar2 != null) {
                iE += gl5.a.i(3, snVar2.computeSize());
            }
            int iH = iE + gl5.a.h(4, this.f395766g);
            zn znVar2 = this.f395767h;
            if (znVar2 != null) {
                iH += gl5.a.i(5, znVar2.computeSize());
            }
            Cdo cdo2 = this.f395768i;
            if (cdo2 != null) {
                iH += gl5.a.i(6, cdo2.computeSize());
            }
            yn ynVar2 = this.f395769m;
            return ynVar2 != null ? iH + gl5.a.i(7, ynVar2.computeSize()) : iH;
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
        bo boVar = (bo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                boVar.f395763d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    tn tnVar3 = new tn();
                    if (bArr != null && bArr.length > 0) {
                        tnVar3.parseFrom(bArr);
                    }
                    boVar.f395764e = tnVar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sn snVar3 = new sn();
                    if (bArr2 != null && bArr2.length > 0) {
                        snVar3.parseFrom(bArr2);
                    }
                    boVar.f395765f = snVar3;
                }
                return 0;
            case 4:
                boVar.f395766g = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    zn znVar3 = new zn();
                    if (bArr3 != null && bArr3.length > 0) {
                        znVar3.parseFrom(bArr3);
                    }
                    boVar.f395767h = znVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    Cdo cdo3 = new Cdo();
                    if (bArr4 != null && bArr4.length > 0) {
                        cdo3.parseFrom(bArr4);
                    }
                    boVar.f395768i = cdo3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    yn ynVar3 = new yn();
                    if (bArr5 != null && bArr5.length > 0) {
                        ynVar3.parseFrom(bArr5);
                    }
                    boVar.f395769m = ynVar3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f395763d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Type", numValueOf, false);
            eVar.d(jSONObject, "ContactItem", this.f395764e, false);
            eVar.d(jSONObject, "CommonItem", this.f395765f, false);
            eVar.d(jSONObject, "DocID", Long.valueOf(this.f395766g), false);
            eVar.d(jSONObject, "ProductItem", this.f395767h, false);
            eVar.d(jSONObject, "SnsItem", this.f395768i, false);
            eVar.d(jSONObject, "POIItem", this.f395769m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
