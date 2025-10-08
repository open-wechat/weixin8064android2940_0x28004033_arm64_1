package gf5;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class x4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245998d;

    /* renamed from: e, reason: collision with root package name */
    public w4 f245999e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f246000f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246001g = new boolean[4];

    static {
        new x4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x4 parseFrom(byte[] bArr) {
        return (x4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) fVar;
        return oy0.f.a(Integer.valueOf(this.f245998d), Integer.valueOf(x4Var.f245998d)) && oy0.f.a(this.f245999e, x4Var.f245999e) && oy0.f.a(this.f246000f, x4Var.f246000f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246000f;
        boolean[] zArr = this.f246001g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245998d);
            }
            w4 w4Var = this.f245999e;
            if (w4Var != null && zArr[2]) {
                aVar.i(2, w4Var.computeSize());
                this.f245999e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245998d) : 0;
            w4 w4Var2 = this.f245999e;
            if (w4Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, w4Var2.computeSize());
            }
            return iE + gl5.a.g(3, 8, linkedList);
        }
        if (i16 == 2) {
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
            this.f245998d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                w4 w4Var3 = new w4();
                if (bArr != null && bArr.length > 0) {
                    w4Var3.parseFrom(bArr);
                }
                this.f245999e = w4Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            w4 w4Var4 = new w4();
            if (bArr2 != null && bArr2.length > 0) {
                w4Var4.parseFrom(bArr2);
            }
            linkedList.add(w4Var4);
        }
        zArr[3] = true;
        return 0;
    }
}
