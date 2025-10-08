package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414483d;

    /* renamed from: e, reason: collision with root package name */
    public oh4 f414484e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f414485f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f414486g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f414487h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xm6)) {
            return false;
        }
        xm6 xm6Var = (xm6) fVar;
        return oy0.f.a(Long.valueOf(this.f414483d), Long.valueOf(xm6Var.f414483d)) && oy0.f.a(this.f414484e, xm6Var.f414484e) && oy0.f.a(this.f414485f, xm6Var.f414485f) && oy0.f.a(this.f414486g, xm6Var.f414486g) && oy0.f.a(this.f414487h, xm6Var.f414487h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414487h;
        LinkedList linkedList2 = this.f414486g;
        LinkedList linkedList3 = this.f414485f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414483d);
            oh4 oh4Var = this.f414484e;
            if (oh4Var != null) {
                aVar.i(2, oh4Var.computeSize());
                this.f414484e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f414483d) + 0;
            oh4 oh4Var2 = this.f414484e;
            if (oh4Var2 != null) {
                iH += gl5.a.i(2, oh4Var2.computeSize());
            }
            return iH + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        xm6 xm6Var = (xm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xm6Var.f414483d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                oh4 oh4Var3 = new oh4();
                if (bArr2 != null && bArr2.length > 0) {
                    oh4Var3.parseFrom(bArr2);
                }
                xm6Var.f414484e = oh4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                e86 e86Var = new e86();
                if (bArr3 != null && bArr3.length > 0) {
                    e86Var.parseFrom(bArr3);
                }
                xm6Var.f414485f.add(e86Var);
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                df0 df0Var = new df0();
                if (bArr4 != null && bArr4.length > 0) {
                    df0Var.parseFrom(bArr4);
                }
                xm6Var.f414486g.add(df0Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
            g84 g84Var = new g84();
            if (bArr5 != null && bArr5.length > 0) {
                g84Var.parseFrom(bArr5);
            }
            xm6Var.f414487h.add(g84Var);
        }
        return 0;
    }
}
