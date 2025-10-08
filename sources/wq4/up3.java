package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class up3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411835d;

    /* renamed from: e, reason: collision with root package name */
    public String f411836e;

    /* renamed from: f, reason: collision with root package name */
    public da0 f411837f;

    /* renamed from: g, reason: collision with root package name */
    public da0 f411838g;

    /* renamed from: h, reason: collision with root package name */
    public String f411839h;

    /* renamed from: i, reason: collision with root package name */
    public String f411840i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof up3)) {
            return false;
        }
        up3 up3Var = (up3) fVar;
        return oy0.f.a(this.f411835d, up3Var.f411835d) && oy0.f.a(this.f411836e, up3Var.f411836e) && oy0.f.a(this.f411837f, up3Var.f411837f) && oy0.f.a(this.f411838g, up3Var.f411838g) && oy0.f.a(this.f411839h, up3Var.f411839h) && oy0.f.a(this.f411840i, up3Var.f411840i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411835d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411836e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            da0 da0Var = this.f411837f;
            if (da0Var != null) {
                aVar.i(3, da0Var.computeSize());
                this.f411837f.writeFields(aVar);
            }
            da0 da0Var2 = this.f411838g;
            if (da0Var2 != null) {
                aVar.i(4, da0Var2.computeSize());
                this.f411838g.writeFields(aVar);
            }
            String str3 = this.f411839h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f411840i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f411835d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f411836e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            da0 da0Var3 = this.f411837f;
            if (da0Var3 != null) {
                iJ += gl5.a.i(3, da0Var3.computeSize());
            }
            da0 da0Var4 = this.f411838g;
            if (da0Var4 != null) {
                iJ += gl5.a.i(4, da0Var4.computeSize());
            }
            String str7 = this.f411839h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f411840i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        up3 up3Var = (up3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                up3Var.f411835d = aVar3.k(iIntValue);
                return 0;
            case 2:
                up3Var.f411836e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    da0 da0Var5 = new da0();
                    if (bArr != null && bArr.length > 0) {
                        da0Var5.parseFrom(bArr);
                    }
                    up3Var.f411837f = da0Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    da0 da0Var6 = new da0();
                    if (bArr2 != null && bArr2.length > 0) {
                        da0Var6.parseFrom(bArr2);
                    }
                    up3Var.f411838g = da0Var6;
                }
                return 0;
            case 5:
                up3Var.f411839h = aVar3.k(iIntValue);
                return 0;
            case 6:
                up3Var.f411840i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
