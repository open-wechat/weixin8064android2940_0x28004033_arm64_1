package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vw extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245617d;

    /* renamed from: f, reason: collision with root package name */
    public a20 f245619f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245618e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245620g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245621h = new boolean[5];

    static {
        new vw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vw parseFrom(byte[] bArr) {
        return (vw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vw)) {
            return false;
        }
        vw vwVar = (vw) fVar;
        return oy0.f.a(this.f245617d, vwVar.f245617d) && oy0.f.a(this.f245618e, vwVar.f245618e) && oy0.f.a(this.f245619f, vwVar.f245619f) && oy0.f.a(this.f245620g, vwVar.f245620g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245620g;
        LinkedList linkedList2 = this.f245618e;
        boolean[] zArr = this.f245621h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245617d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            a20 a20Var = this.f245619f;
            if (a20Var != null && zArr[3]) {
                aVar.i(3, a20Var.computeSize());
                this.f245619f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245617d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList2);
            a20 a20Var2 = this.f245619f;
            if (a20Var2 != null && zArr[3]) {
                iG += gl5.a.i(3, a20Var2.computeSize());
            }
            return iG + gl5.a.g(4, 8, linkedList);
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
            this.f245617d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                fz fzVar = new fz();
                if (bArr != null && bArr.length > 0) {
                    fzVar.parseFrom(bArr);
                }
                linkedList2.add(fzVar);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                a20 a20Var3 = new a20();
                if (bArr2 != null && bArr2.length > 0) {
                    a20Var3.parseFrom(bArr2);
                }
                this.f245619f = a20Var3;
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
            zw zwVar = new zw();
            if (bArr3 != null && bArr3.length > 0) {
                zwVar.parseFrom(bArr3);
            }
            linkedList.add(zwVar);
        }
        zArr[4] = true;
        return 0;
    }
}
