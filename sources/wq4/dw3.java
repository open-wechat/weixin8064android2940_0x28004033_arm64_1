package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class dw3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f397704d;

    /* renamed from: e */
    public cw3 f397705e;

    /* renamed from: f */
    public String f397706f;

    /* renamed from: g */
    public zv4 f397707g;

    /* renamed from: h */
    public fw3 f397708h;

    static {
        new dw3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public dw3 parseFrom(byte[] bArr) {
        return (dw3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dw3)) {
            return false;
        }
        dw3 dw3Var = (dw3) fVar;
        return oy0.f.a(this.f397704d, dw3Var.f397704d) && oy0.f.a(this.f397705e, dw3Var.f397705e) && oy0.f.a(this.f397706f, dw3Var.f397706f) && oy0.f.a(this.f397707g, dw3Var.f397707g) && oy0.f.a(this.f397708h, dw3Var.f397708h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dw3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397704d;
            if (str != null) {
                aVar.j(1, str);
            }
            cw3 cw3Var = this.f397705e;
            if (cw3Var != null) {
                aVar.i(2, cw3Var.computeSize());
                this.f397705e.writeFields(aVar);
            }
            String str2 = this.f397706f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            zv4 zv4Var = this.f397707g;
            if (zv4Var != null) {
                aVar.i(4, zv4Var.computeSize());
                this.f397707g.writeFields(aVar);
            }
            fw3 fw3Var = this.f397708h;
            if (fw3Var != null) {
                aVar.i(5, fw3Var.computeSize());
                this.f397708h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f397704d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            cw3 cw3Var2 = this.f397705e;
            if (cw3Var2 != null) {
                iJ += gl5.a.i(2, cw3Var2.computeSize());
            }
            String str4 = this.f397706f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            zv4 zv4Var2 = this.f397707g;
            if (zv4Var2 != null) {
                iJ += gl5.a.i(4, zv4Var2.computeSize());
            }
            fw3 fw3Var2 = this.f397708h;
            return fw3Var2 != null ? iJ + gl5.a.i(5, fw3Var2.computeSize()) : iJ;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f397704d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                cw3 cw3Var3 = new cw3();
                if (bArr != null && bArr.length > 0) {
                    cw3Var3.parseFrom(bArr);
                }
                this.f397705e = cw3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f397706f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                zv4 zv4Var3 = new zv4();
                if (bArr2 != null && bArr2.length > 0) {
                    zv4Var3.parseFrom(bArr2);
                }
                this.f397707g = zv4Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            fw3 fw3Var3 = new fw3();
            if (bArr3 != null && bArr3.length > 0) {
                fw3Var3.parseFrom(bArr3);
            }
            this.f397708h = fw3Var3;
        }
        return 0;
    }
}
