package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243593d;

    /* renamed from: e, reason: collision with root package name */
    public qs f243594e;

    /* renamed from: f, reason: collision with root package name */
    public sk f243595f;

    /* renamed from: g, reason: collision with root package name */
    public yd f243596g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243597h = new boolean[5];

    static {
        new q7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q7 parseFrom(byte[] bArr) {
        return (q7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q7)) {
            return false;
        }
        q7 q7Var = (q7) fVar;
        return oy0.f.a(Integer.valueOf(this.f243593d), Integer.valueOf(q7Var.f243593d)) && oy0.f.a(this.f243594e, q7Var.f243594e) && oy0.f.a(this.f243595f, q7Var.f243595f) && oy0.f.a(this.f243596g, q7Var.f243596g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243597h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243593d);
            }
            qs qsVar = this.f243594e;
            if (qsVar != null && zArr[2]) {
                aVar.i(2, qsVar.computeSize());
                this.f243594e.writeFields(aVar);
            }
            sk skVar = this.f243595f;
            if (skVar != null && zArr[3]) {
                aVar.i(3, skVar.computeSize());
                this.f243595f.writeFields(aVar);
            }
            yd ydVar = this.f243596g;
            if (ydVar != null && zArr[4]) {
                aVar.i(4, ydVar.computeSize());
                this.f243596g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243593d) : 0;
            qs qsVar2 = this.f243594e;
            if (qsVar2 != null && zArr[2]) {
                iE += gl5.a.i(2, qsVar2.computeSize());
            }
            sk skVar2 = this.f243595f;
            if (skVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, skVar2.computeSize());
            }
            yd ydVar2 = this.f243596g;
            return (ydVar2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, ydVar2.computeSize());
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
            this.f243593d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qs qsVar3 = new qs();
                if (bArr != null && bArr.length > 0) {
                    qsVar3.parseFrom(bArr);
                }
                this.f243594e = qsVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                sk skVar3 = new sk();
                if (bArr2 != null && bArr2.length > 0) {
                    skVar3.parseFrom(bArr2);
                }
                this.f243595f = skVar3;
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
            yd ydVar3 = new yd();
            if (bArr3 != null && bArr3.length > 0) {
                ydVar3.parseFrom(bArr3);
            }
            this.f243596g = ydVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
