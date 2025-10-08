package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public r9 f243400d;

    /* renamed from: e, reason: collision with root package name */
    public w9 f243401e;

    /* renamed from: f, reason: collision with root package name */
    public int f243402f;

    /* renamed from: g, reason: collision with root package name */
    public int f243403g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243404h = new boolean[5];

    static {
        new pn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pn parseFrom(byte[] bArr) {
        return (pn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pn)) {
            return false;
        }
        pn pnVar = (pn) fVar;
        return oy0.f.a(this.f243400d, pnVar.f243400d) && oy0.f.a(this.f243401e, pnVar.f243401e) && oy0.f.a(Integer.valueOf(this.f243402f), Integer.valueOf(pnVar.f243402f)) && oy0.f.a(Integer.valueOf(this.f243403g), Integer.valueOf(pnVar.f243403g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243404h;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            r9 r9Var = this.f243400d;
            if (r9Var != null && zArr[1]) {
                aVar.i(1, r9Var.computeSize());
                this.f243400d.writeFields(aVar);
            }
            w9 w9Var = this.f243401e;
            if (w9Var != null && zArr[2]) {
                aVar.i(2, w9Var.computeSize());
                this.f243401e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243402f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243403g);
            }
            return 0;
        }
        if (i16 == 1) {
            r9 r9Var2 = this.f243400d;
            if (r9Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, r9Var2.computeSize());
            }
            w9 w9Var2 = this.f243401e;
            if (w9Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, w9Var2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243402f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f243403g) : iE;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                r9 r9Var3 = new r9();
                if (bArr != null && bArr.length > 0) {
                    r9Var3.parseFrom(bArr);
                }
                this.f243400d = r9Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f243402f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f243403g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            w9 w9Var3 = new w9();
            if (bArr2 != null && bArr2.length > 0) {
                w9Var3.parseFrom(bArr2);
            }
            this.f243401e = w9Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
