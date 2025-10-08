package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class z0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h f386928d;

    /* renamed from: e, reason: collision with root package name */
    public b1 f386929e;

    /* renamed from: f, reason: collision with root package name */
    public a1 f386930f;

    /* renamed from: g, reason: collision with root package name */
    public String f386931g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) fVar;
        return oy0.f.a(this.f386928d, z0Var.f386928d) && oy0.f.a(this.f386929e, z0Var.f386929e) && oy0.f.a(this.f386930f, z0Var.f386930f) && oy0.f.a(this.f386931g, z0Var.f386931g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h hVar = this.f386928d;
            if (hVar != null) {
                aVar.i(1, hVar.computeSize());
                this.f386928d.writeFields(aVar);
            }
            b1 b1Var = this.f386929e;
            if (b1Var != null) {
                aVar.i(2, b1Var.computeSize());
                this.f386929e.writeFields(aVar);
            }
            a1 a1Var = this.f386930f;
            if (a1Var != null) {
                aVar.i(3, a1Var.computeSize());
                this.f386930f.writeFields(aVar);
            }
            String str = this.f386931g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h hVar2 = this.f386928d;
            int i17 = hVar2 != null ? 0 + gl5.a.i(1, hVar2.computeSize()) : 0;
            b1 b1Var2 = this.f386929e;
            if (b1Var2 != null) {
                i17 += gl5.a.i(2, b1Var2.computeSize());
            }
            a1 a1Var2 = this.f386930f;
            if (a1Var2 != null) {
                i17 += gl5.a.i(3, a1Var2.computeSize());
            }
            String str2 = this.f386931g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        z0 z0Var = (z0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                h hVar3 = new h();
                if (bArr != null && bArr.length > 0) {
                    hVar3.parseFrom(bArr);
                }
                z0Var.f386928d = hVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                b1 b1Var3 = new b1();
                if (bArr2 != null && bArr2.length > 0) {
                    b1Var3.parseFrom(bArr2);
                }
                z0Var.f386929e = b1Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            z0Var.f386931g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            a1 a1Var3 = new a1();
            if (bArr3 != null && bArr3.length > 0) {
                a1Var3.parseFrom(bArr3);
            }
            z0Var.f386930f = a1Var3;
        }
        return 0;
    }
}
