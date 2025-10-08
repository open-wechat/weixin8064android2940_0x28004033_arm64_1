package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wf4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f413333d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f413334e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f413335f;

    /* renamed from: g, reason: collision with root package name */
    public String f413336g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wf4)) {
            return false;
        }
        wf4 wf4Var = (wf4) fVar;
        return oy0.f.a(this.f413333d, wf4Var.f413333d) && oy0.f.a(this.f413334e, wf4Var.f413334e) && oy0.f.a(Integer.valueOf(this.f413335f), Integer.valueOf(wf4Var.f413335f)) && oy0.f.a(this.f413336g, wf4Var.f413336g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413334e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f413333d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f413333d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f413335f);
            String str = this.f413336g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var2 = this.f413333d;
            int i17 = (g86Var2 != null ? 0 + gl5.a.i(1, g86Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f413335f);
            String str2 = this.f413336g;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        wf4 wf4Var = (wf4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                g86 g86Var3 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var3.parseFrom(bArr2);
                }
                wf4Var.f413333d = g86Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                wf4Var.f413335f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            wf4Var.f413336g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ug5 ug5Var = new ug5();
            if (bArr3 != null && bArr3.length > 0) {
                ug5Var.parseFrom(bArr3);
            }
            wf4Var.f413334e.add(ug5Var);
        }
        return 0;
    }
}
