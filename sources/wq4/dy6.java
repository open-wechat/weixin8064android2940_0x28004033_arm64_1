package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class dy6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397771d;

    /* renamed from: e, reason: collision with root package name */
    public fy6 f397772e;

    /* renamed from: f, reason: collision with root package name */
    public long f397773f;

    /* renamed from: g, reason: collision with root package name */
    public int f397774g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dy6)) {
            return false;
        }
        dy6 dy6Var = (dy6) fVar;
        return oy0.f.a(Integer.valueOf(this.f397771d), Integer.valueOf(dy6Var.f397771d)) && oy0.f.a(this.f397772e, dy6Var.f397772e) && oy0.f.a(Long.valueOf(this.f397773f), Long.valueOf(dy6Var.f397773f)) && oy0.f.a(Integer.valueOf(this.f397774g), Integer.valueOf(dy6Var.f397774g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397771d);
            fy6 fy6Var = this.f397772e;
            if (fy6Var != null) {
                aVar.i(2, fy6Var.computeSize());
                this.f397772e.writeFields(aVar);
            }
            aVar.h(3, this.f397773f);
            aVar.e(4, this.f397774g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397771d) + 0;
            fy6 fy6Var2 = this.f397772e;
            if (fy6Var2 != null) {
                iE += gl5.a.i(2, fy6Var2.computeSize());
            }
            return iE + gl5.a.h(3, this.f397773f) + gl5.a.e(4, this.f397774g);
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
        dy6 dy6Var = (dy6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dy6Var.f397771d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                dy6Var.f397773f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            dy6Var.f397774g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fy6 fy6Var3 = new fy6();
            if (bArr != null && bArr.length > 0) {
                fy6Var3.parseFrom(bArr);
            }
            dy6Var.f397772e = fy6Var3;
        }
        return 0;
    }
}
