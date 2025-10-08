package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ao extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f238358d;

    /* renamed from: e */
    public zn f238359e;

    /* renamed from: f */
    public final LinkedList f238360f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f238361g = new LinkedList();

    /* renamed from: h */
    public final boolean[] f238362h = new boolean[5];

    static {
        new ao();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ao parseFrom(byte[] bArr) {
        return (ao) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao)) {
            return false;
        }
        ao aoVar = (ao) fVar;
        return oy0.f.a(Long.valueOf(this.f238358d), Long.valueOf(aoVar.f238358d)) && oy0.f.a(this.f238359e, aoVar.f238359e) && oy0.f.a(this.f238360f, aoVar.f238360f) && oy0.f.a(this.f238361g, aoVar.f238361g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ao();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238361g;
        LinkedList linkedList2 = this.f238360f;
        boolean[] zArr = this.f238362h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238358d);
            }
            zn znVar = this.f238359e;
            if (znVar != null && zArr[2]) {
                aVar.i(2, znVar.computeSize());
                this.f238359e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238358d) : 0;
            zn znVar2 = this.f238359e;
            if (znVar2 != null && zArr[2]) {
                iH += gl5.a.i(2, znVar2.computeSize());
            }
            return iH + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
            this.f238358d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                zn znVar3 = new zn();
                if (bArr != null && bArr.length > 0) {
                    znVar3.parseFrom(bArr);
                }
                this.f238359e = znVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                bo boVar = new bo();
                if (bArr2 != null && bArr2.length > 0) {
                    boVar.parseFrom(bArr2);
                }
                linkedList2.add(boVar);
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            o30 o30Var = new o30();
            if (bArr3 != null && bArr3.length > 0) {
                o30Var.parseFrom(bArr3);
            }
            linkedList.add(o30Var);
        }
        zArr[4] = true;
        return 0;
    }
}
