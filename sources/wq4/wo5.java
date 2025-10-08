package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class wo5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public ks4 f413582d;

    /* renamed from: e */
    public es4 f413583e;

    /* renamed from: f */
    public ks4 f413584f;

    /* renamed from: g */
    public es4 f413585g;

    /* renamed from: h */
    public boolean f413586h = false;

    /* renamed from: i */
    public boolean f413587i = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wo5)) {
            return false;
        }
        wo5 wo5Var = (wo5) fVar;
        return oy0.f.a(this.f413582d, wo5Var.f413582d) && oy0.f.a(this.f413583e, wo5Var.f413583e) && oy0.f.a(this.f413584f, wo5Var.f413584f) && oy0.f.a(this.f413585g, wo5Var.f413585g) && oy0.f.a(Boolean.valueOf(this.f413586h), Boolean.valueOf(wo5Var.f413586h)) && oy0.f.a(Boolean.valueOf(this.f413587i), Boolean.valueOf(wo5Var.f413587i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ks4 ks4Var = this.f413582d;
            if (ks4Var != null) {
                aVar.i(1, ks4Var.computeSize());
                this.f413582d.writeFields(aVar);
            }
            es4 es4Var = this.f413583e;
            if (es4Var != null) {
                aVar.i(2, es4Var.computeSize());
                this.f413583e.writeFields(aVar);
            }
            ks4 ks4Var2 = this.f413584f;
            if (ks4Var2 != null) {
                aVar.i(3, ks4Var2.computeSize());
                this.f413584f.writeFields(aVar);
            }
            es4 es4Var2 = this.f413585g;
            if (es4Var2 != null) {
                aVar.i(4, es4Var2.computeSize());
                this.f413585g.writeFields(aVar);
            }
            aVar.a(5, this.f413586h);
            aVar.a(6, this.f413587i);
            return 0;
        }
        if (i16 == 1) {
            ks4 ks4Var3 = this.f413582d;
            int i17 = ks4Var3 != null ? 0 + gl5.a.i(1, ks4Var3.computeSize()) : 0;
            es4 es4Var3 = this.f413583e;
            if (es4Var3 != null) {
                i17 += gl5.a.i(2, es4Var3.computeSize());
            }
            ks4 ks4Var4 = this.f413584f;
            if (ks4Var4 != null) {
                i17 += gl5.a.i(3, ks4Var4.computeSize());
            }
            es4 es4Var4 = this.f413585g;
            if (es4Var4 != null) {
                i17 += gl5.a.i(4, es4Var4.computeSize());
            }
            return i17 + gl5.a.a(5, this.f413586h) + gl5.a.a(6, this.f413587i);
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
        wo5 wo5Var = (wo5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ks4 ks4Var5 = new ks4();
                    if (bArr != null && bArr.length > 0) {
                        ks4Var5.parseFrom(bArr);
                    }
                    wo5Var.f413582d = ks4Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    es4 es4Var5 = new es4();
                    if (bArr2 != null && bArr2.length > 0) {
                        es4Var5.parseFrom(bArr2);
                    }
                    wo5Var.f413583e = es4Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ks4 ks4Var6 = new ks4();
                    if (bArr3 != null && bArr3.length > 0) {
                        ks4Var6.parseFrom(bArr3);
                    }
                    wo5Var.f413584f = ks4Var6;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    es4 es4Var6 = new es4();
                    if (bArr4 != null && bArr4.length > 0) {
                        es4Var6.parseFrom(bArr4);
                    }
                    wo5Var.f413585g = es4Var6;
                }
                return 0;
            case 5:
                wo5Var.f413586h = aVar3.c(iIntValue);
                return 0;
            case 6:
                wo5Var.f413587i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
